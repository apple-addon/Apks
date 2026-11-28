package com.apple.android.music.collection.mediaapi.fragment;

import ai.C8531h;
import ai.C8535l;
import ai.C8537n;
import ai.C8541r;
import ai.C8543t;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.annotation.SuppressLint;
import android.content.res.Configuration;
import android.graphics.Shader;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import androidx.work.impl.utils.C9570n;
import bb.C9907a;
import bi.C10056H;
import com.apple.android.medialibrary.playlist.events.C10508b;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel;
import com.apple.android.music.collection.mediaapi.viewmodel.C11166t;
import com.apple.android.music.collection.mediaapi.viewmodel.EnumC11156j;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import com.apple.android.music.common.EnumC12179z;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.FcKind;
import com.apple.android.music.navigation.deeplink.C13394b;
import com.apple.android.music.p586ui.modal.C15375H;
import com.apple.android.music.p586ui.modal.C15383L;
import com.apple.android.music.p586ui.modal.C15390O0;
import com.apple.android.music.p586ui.modal.C15406X;
import com.apple.android.music.p586ui.modal.C15409Y0;
import com.apple.android.music.p586ui.modal.C15410Z;
import com.apple.android.music.p586ui.modal.C15414a1;
import com.apple.android.music.p586ui.modal.C15417b1;
import com.apple.android.music.p586ui.modal.C15419c0;
import com.apple.android.music.p586ui.modal.C15425e0;
import com.apple.android.music.p586ui.modal.C15434h0;
import com.apple.android.music.p586ui.modal.C15443k0;
import com.apple.android.music.p586ui.modal.C15446l0;
import com.apple.android.music.p586ui.modal.C15449m0;
import com.apple.android.music.p586ui.modal.C15452n0;
import com.apple.android.music.p586ui.modal.C15455o0;
import com.apple.android.music.p586ui.modal.C15458p0;
import com.apple.android.music.p586ui.modal.C15477y0;
import com.apple.android.music.p586ui.modal.C15478z;
import com.apple.android.music.p586ui.modal.EnumC15469u0;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.EnumC15594w0;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver;
import com.apple.android.music.viewmodel.InterfaceC15614a;
import com.apple.android.music.viewmodel.InterfaceC15617d;
import com.google.android.exoplayer2.C16311C;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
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
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p064Ck.C0729z0;
import p067D1.C0752g;
import p087E.C0911a;
import p089E1.C0953M;
import p112F3.C1255m;
import p116F7.C1327j;
import p116F7.C1328k;
import p116F7.C1329l;
import p116F7.C1330m;
import p150H.C1771S;
import p151H0.C1852h;
import p151H0.C1853i;
import p170I.C2042A0;
import p170I.C2044B0;
import p170I.C2047D;
import p170I.C2052F0;
import p170I.C2075R0;
import p170I.C2128m;
import p195J3.C2448C;
import p201J9.InterfaceC2854a;
import p212K.C2962K0;
import p212K.C2971P;
import p212K.C2993a0;
import p212K.C3058w;
import p219K6.C3241b;
import p219K6.EnumC3240a;
import p222K9.EnumC3244a;
import p228Kf.C3300f;
import p234L0.C3411d;
import p262M9.C3671p;
import p279N5.C3861P;
import p292Nj.C4060K;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4292f;
import p295O1.InterfaceC4289c;
import p296O2.C4315j;
import p298O4.C4386s;
import p298O4.C4390w;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4879n0;
import p355Qj.InterfaceC4899x0;
import p368Rb.C5068n;
import p377S.C5533H;
import p377S.C5540J0;
import p377S.C5550O0;
import p377S.C5589f1;
import p377S.C5591g0;
import p377S.C5605l;
import p377S.C5640w1;
import p377S.C5646y1;
import p388Sa.C5769F;
import p389Sb.C5850E;
import p389Sb.C5852E1;
import p389Sb.C5863F5;
import p389Sb.C6173x1;
import p398T0.InterfaceC6251o;
import p408Ta.AbstractC6424n0;
import p408Ta.C6390T;
import p408Ta.C6398a0;
import p408Ta.C6415j;
import p408Ta.C6419l;
import p408Ta.C6421m;
import p408Ta.C6422m0;
import p408Ta.C6423n;
import p408Ta.C6426p;
import p408Ta.C6427q;
import p408Ta.C6428r;
import p408Ta.C6429s;
import p429Ua.C6698X;
import p438V0.C6981a0;
import p438V0.C6999j0;
import p438V0.C7006n;
import p438V0.C7017y;
import p466W8.C7428e;
import p466W8.EnumC7424a;
import p477X.C7544g;
import p508Yb.AbstractC7972f;
import p539a0.C8365h;
import p558b0.C9649X;
import p566b8.C9848c;
import p567b9.C9878c;
import p567b9.C9888i;
import p567b9.C9889j;
import p568bc.C9916a;
import p568bc.C9922g;
import p568bc.C9927l;
import p709j7.EnumC19326a;
import p757m1.InterfaceC20508a0;
import p757m1.InterfaceC20527k;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p808p1.C21471o0;
import p808p1.InterfaceC21430a1;
import p808p1.InterfaceC21481r1;
import p824q3.C21844b;
import p828q7.C21866j;
import p828q7.C21867k;
import p828q7.EnumC21868l;
import p865s3.AbstractC23015a;
import p869s7.C23092J;
import p876t3.C23264a;
import p876t3.C23265b;
import p888u1.C23396a;
import p902ui.C23530a;
import p927w7.C24323C;
import p958xh.C25151Q;
import p958xh.C25156W;
import p984z0.C25506A0;
import p984z0.C25519E1;
import p984z0.C25520F;
import p984z0.C25528H1;
import p984z0.C25545P0;
import p984z0.C25549S;
import p984z0.C25550S0;
import p984z0.C25551T;
import p984z0.C25555V;
import p984z0.C25575d0;
import p984z0.C25597k1;
import p984z0.C25613q;
import p984z0.C25625u;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25546Q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25617r0;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006%²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\f\u0010\u0007\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\b\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\u000e\u0010\t\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u000b\u001a\u0004\u0018\u00010\n8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\f\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u000e\u001a\u00020\r8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010\u0010\u001a\u00020\u000f8\nX\u008a\u0084\u0002²\u0006\f\u0010\u0012\u001a\u00020\u00118\nX\u008a\u0084\u0002²\u0006\f\u0010\u0014\u001a\u00020\u00138\nX\u008a\u0084\u0002²\u0006\f\u0010\u0015\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\u0017\u001a\u00020\u00168\nX\u008a\u0084\u0002²\u0006\f\u0010\u0018\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\f\u0010\u0019\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u001a\u001a\u00020\u00168\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001b\u001a\u0004\u0018\u00010\u00068\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u001c\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u001a\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u001d8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001b\u001a\u0004\u0018\u00010\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\u0012\u001a\u00020\u00118\nX\u008a\u0084\u0002²\u0006\f\u0010\u001f\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\u000e\u0010!\u001a\u0004\u0018\u00010 8\nX\u008a\u0084\u0002²\u0006\f\u0010\"\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\f\u0010#\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\f\u0010$\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, m26487d2 = {"Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;", "LYb/f;", "<init>", "()V", "", "isKeyboardOpen", "", "title", "dataLoaded", "showSavingLoader", "Lcom/apple/android/medialibrary/playlist/events/b;", "errorEvent", "selectMode", "Lq7/l;", "tracksMultiSelectMode", "LTa/n0;", "shaderState", "Lcom/apple/android/music/collection/mediaapi/viewmodel/j;", "editPlaylistState", "LV0/y;", "firstTrackColor", "refreshPlaylist", "", "numOfItemsInSession", "hideUndoRedoButtons", "hideAllToolbarButtons", "showLongPressMenuForPosition", "rationale", "backPressed", "Lkotlin/Pair;", "trackMovementIndexes", "isMotionEnabled", "LK6/b;", "safetyMessage", "hasRationale", "hasSafetyMessage", "hasHeader", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PlaylistEditFragment extends AbstractC7972f {

    /* JADX INFO: renamed from: e */
    public static final HashMap<String, String> f40032e = C10056H.m14323r(new Pair(Event.PAGE_TYPE, "Picker"), new Pair(Event.PAGE_DISPLAY_TYPE, "cardView"));

    /* JADX INFO: renamed from: f */
    public static final HashMap<String, String> f40033f = C10056H.m14323r(new Pair(Event.PAGE_TYPE, "ContentEditor"));

    /* JADX INFO: renamed from: a */
    public final C9163d0 f40034a;

    /* JADX INFO: renamed from: b */
    public final C9163d0 f40035b;

    /* JADX INFO: renamed from: c */
    public Integer f40036c;

    /* JADX INFO: renamed from: d */
    public final C10883k f40037d;

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$PlaylistEditView$1$1", m24904f = "PlaylistEditFragment.kt", m24905l = {C13449BR.totalTimeFormatted}, m24906m = "invokeSuspend")
    public static final class C10874b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f40038a;

        /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ PlaylistEditFragment f40040a;

            public a(PlaylistEditFragment playlistEditFragment) {
                this.f40040a = playlistEditFragment;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                C11166t c11166t = (C11166t) obj;
                if (c11166t != null) {
                    HashMap<String, String> map = PlaylistEditFragment.f40032e;
                    PlaylistEditFragment playlistEditFragment = this.f40040a;
                    playlistEditFragment.getClass();
                    int i10 = C10882j.f40076b[c11166t.f40822b.ordinal()];
                    if (i10 != 1) {
                        HashMap<String, String> map2 = PlaylistEditFragment.f40032e;
                        if (i10 == 2) {
                            PlaylistEditFragment.m15514C1(playlistEditFragment, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.ADD, null, "add10Songs", null, map2, C13449BR.isLive);
                        } else if (i10 == 3) {
                            PlaylistEditFragment.m15514C1(playlistEditFragment, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.REFRESH, null, "refreshAllSongs", null, map2, C13449BR.isLive);
                        } else if (i10 == 4) {
                            PlaylistEditFragment.m15514C1(playlistEditFragment, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SELECT, null, "smartReorder", null, map2, C13449BR.isLive);
                        } else if (i10 == 5) {
                            PlaylistEditFragment.m15514C1(playlistEditFragment, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SELECT, null, "generateTitle", null, map2, C13449BR.isLive);
                        }
                    } else {
                        Integer num = c11166t.f40823c;
                        if (num != null) {
                            PlaylistEditFragment.m15514C1(playlistEditFragment, ClickEvent.ClickTargetType.suggestion, ClickEvent.ClickActionType.SELECT, "", num.toString(), null, null, FcKind.MULTIPLY_RADIO_LIST);
                        } else {
                            PlaylistEditFragment.m15514C1(playlistEditFragment, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SUBMIT, "searchSheet", "go", null, null, FcKind.MULTIPLY_RADIO_LIST);
                        }
                    }
                }
                return Unit.f64582a;
            }
        }

        public C10874b(Continuation<? super C10874b> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlaylistEditFragment.this.new C10874b(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C10874b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f40038a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                HashMap<String, String> map = PlaylistEditFragment.f40032e;
                PlaylistEditFragment playlistEditFragment = PlaylistEditFragment.this;
                InterfaceC4899x0<C11166t> queryEventForMetrics = playlistEditFragment.m15517A1().getQueryEventForMetrics();
                a aVar = new a(playlistEditFragment);
                this.f40038a = 1;
                if (queryEventForMetrics.collect(aVar, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$PlaylistEditView$2$1", m24904f = "PlaylistEditFragment.kt", m24905l = {C13449BR.useKnockout}, m24906m = "invokeSuspend")
    public static final class C10875c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f40041a;

        /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ PlaylistEditFragment f40043a;

            public a(PlaylistEditFragment playlistEditFragment) {
                this.f40043a = playlistEditFragment;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                MediaEntity mediaEntity = (MediaEntity) obj;
                if (mediaEntity == null) {
                    ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.REFRESH;
                    PlaylistEditFragment.m15514C1(this.f40043a, ClickEvent.ClickTargetType.button, clickActionType, null, "refreshSuggestedSongs", null, null, 492);
                } else {
                    ClickEvent.ClickActionType clickActionType2 = ClickEvent.ClickActionType.ADD;
                    String id2 = mediaEntity.getId();
                    ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.shelfItem;
                    HashMap<String, String> map = PlaylistEditFragment.f40032e;
                    this.f40043a.getClass();
                    PlaylistEditFragment.m15514C1(this.f40043a, clickTargetType, clickActionType2, null, id2, PlaylistEditFragment.m15516z1(mediaEntity, clickTargetType, "SuggestedSongs"), null, C13449BR.rtlMirror);
                }
                return Unit.f64582a;
            }
        }

        public C10875c(Continuation<? super C10875c> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlaylistEditFragment.this.new C10875c(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C10875c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f40041a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                HashMap<String, String> map = PlaylistEditFragment.f40032e;
                PlaylistEditFragment playlistEditFragment = PlaylistEditFragment.this;
                InterfaceC4879n0<MediaEntity> suggestedSongsMetrics = playlistEditFragment.m15517A1().getSuggestedSongsMetrics();
                a aVar = new a(playlistEditFragment);
                this.f40041a = 1;
                if (suggestedSongsMetrics.collect(aVar, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10876d implements InterfaceC21222a<C7017y> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC25623t0 f40044a;

        public C10876d(InterfaceC25623t0 interfaceC25623t0) {
            this.f40044a = interfaceC25623t0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p803oi.InterfaceC21222a
        public final C7017y invoke() {
            HashMap<String, String> map = PlaylistEditFragment.f40032e;
            return new C7017y(((C7017y) this.f40044a.getValue()).f23614a);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10877e implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: H */
        public final /* synthetic */ InterfaceC25623t0<EnumC21868l> f40045H;

        /* JADX INFO: renamed from: L */
        public final /* synthetic */ int f40046L;

        /* JADX INFO: renamed from: M */
        public final /* synthetic */ InterfaceC25617r0 f40047M;

        /* JADX INFO: renamed from: Q */
        public final /* synthetic */ InterfaceC4052G f40048Q;

        /* JADX INFO: renamed from: T */
        public final /* synthetic */ InterfaceC25623t0<Boolean> f40049T;

        /* JADX INFO: renamed from: U */
        public final /* synthetic */ InterfaceC25623t0<Boolean> f40050U;

        /* JADX INFO: renamed from: V */
        public final /* synthetic */ InterfaceC25623t0 f40051V;

        /* JADX INFO: renamed from: W */
        public final /* synthetic */ InterfaceC25623t0<Boolean> f40052W;

        /* JADX INFO: renamed from: X */
        public final /* synthetic */ int f40053X;

        /* JADX INFO: renamed from: Y */
        public final /* synthetic */ int f40054Y;

        /* JADX INFO: renamed from: Z */
        public final /* synthetic */ float f40055Z;

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f40056a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ PlaylistEditFragment f40057b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C15409Y0 f40058c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC25617r0 f40059d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C6427q f40060e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ C6428r f40061f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ C6423n f40062g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ C6421m f40063h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ float f40064j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ InterfaceC21430a1 f40065k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ InterfaceC6251o f40066l;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ boolean f40067x;

        /* JADX INFO: renamed from: y */
        public final /* synthetic */ InterfaceC25623t0<Boolean> f40068y;

        public C10877e(Object obj, PlaylistEditFragment playlistEditFragment, C15409Y0 c15409y0, InterfaceC25617r0 interfaceC25617r0, C6427q c6427q, C6428r c6428r, C6423n c6423n, C6421m c6421m, float f10, InterfaceC21430a1 interfaceC21430a1, InterfaceC6251o interfaceC6251o, boolean z10, InterfaceC25623t0 interfaceC25623t0, InterfaceC25623t0 interfaceC25623t1, int i10, InterfaceC25617r0 interfaceC25617r1, InterfaceC4052G interfaceC4052G, InterfaceC25623t0 interfaceC25623t2, InterfaceC25623t0 interfaceC25623t3, InterfaceC25623t0 interfaceC25623t4, InterfaceC25623t0 interfaceC25623t5, int i11, int i12, float f11) {
            this.f40056a = obj;
            this.f40057b = playlistEditFragment;
            this.f40058c = c15409y0;
            this.f40059d = interfaceC25617r0;
            this.f40060e = c6427q;
            this.f40061f = c6428r;
            this.f40062g = c6423n;
            this.f40063h = c6421m;
            this.f40064j = f10;
            this.f40065k = interfaceC21430a1;
            this.f40066l = interfaceC6251o;
            this.f40067x = z10;
            this.f40068y = interfaceC25623t0;
            this.f40045H = interfaceC25623t1;
            this.f40046L = i10;
            this.f40047M = interfaceC25617r1;
            this.f40048Q = interfaceC4052G;
            this.f40049T = interfaceC25623t2;
            this.f40050U = interfaceC25623t3;
            this.f40051V = interfaceC25623t4;
            this.f40052W = interfaceC25623t5;
            this.f40053X = i11;
            this.f40054Y = i12;
            this.f40055Z = f11;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C25545P0 c25545p0Mo31680b = C6390T.f21501a.mo31680b(new C6422m0());
                C25551T c25551t = C23264a.f77607a;
                C25520F.m31682b(new C25545P0[]{c25545p0Mo31680b, C23264a.f77607a.mo31680b((InterfaceC9169g0) this.f40056a)}, C1853i.m3073c(1583811006, true, new C10989i1(this.f40057b, this.f40058c, this.f40059d, this.f40060e, this.f40061f, this.f40062g, this.f40063h, this.f40064j, this.f40065k, this.f40066l, this.f40067x, this.f40068y, this.f40045H, this.f40046L, this.f40047M, this.f40048Q, this.f40049T, this.f40050U, this.f40051V, this.f40052W, this.f40053X, this.f40054Y, this.f40055Z), interfaceC25604n2), interfaceC25604n2, 56);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10880h implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC25516D1<Boolean> f40069a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC25623t0 f40070b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC25516D1<Boolean> f40071c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC25623t0 f40072d;

        public C10880h(InterfaceC25516D1 interfaceC25516D1, InterfaceC25623t0 interfaceC25623t0, InterfaceC25516D1 interfaceC25516D2, InterfaceC25623t0 interfaceC25623t1) {
            this.f40069a = interfaceC25516D1;
            this.f40070b = interfaceC25623t0;
            this.f40071c = interfaceC25516D2;
            this.f40072d = interfaceC25623t1;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                HashMap<String, String> map = PlaylistEditFragment.f40032e;
                C1771S.m2999d(this.f40069a.getValue().booleanValue(), null, C6415j.f21574a, C6415j.f21575b, null, C1853i.m3073c(267478802, true, new C10997k1(this.f40070b, this.f40072d, this.f40071c), interfaceC25604n2), interfaceC25604n2, 200064, 18);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10881i implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC25623t0 f40073a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC25516D1<Boolean> f40074b;

        public C10881i(InterfaceC25623t0 interfaceC25623t0, InterfaceC25516D1 interfaceC25516D1) {
            this.f40073a = interfaceC25623t0;
            this.f40074b = interfaceC25516D1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                HashMap<String, String> map = PlaylistEditFragment.f40032e;
                C3241b c3241b = (C3241b) this.f40073a.getValue();
                if (c3241b != null) {
                    InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                    float f10 = C15383L.f52095j;
                    C23092J.m29396a(C5550O0.m8152j(aVar, f10, this.f40074b.getValue().booleanValue() ? 0 : C15383L.f52090e, f10, 0.0f, 8), c3241b, interfaceC25604n2, 0);
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$j */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C10882j {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f40075a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f40076b;

        static {
            int[] iArr = new int[EnumC3240a.values().length];
            try {
                iArr[EnumC3240a.SESSION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC3240a.ANTHEM_INIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC3240a.ANTHEM_QUICK_ACTION_ADD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC3240a.ANTHEM_QUICK_ACTION_REFRESH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC3240a.ANTHEM_QUICK_ACTION_REORDER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC3240a.ANTHEM_QUICK_ACTION_TITLE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC3240a.ANTHEM_QUERY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumC3240a.ANTHEM_NETWORK.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f40075a = iArr;
            int[] iArr2 = new int[EnumC3244a.values().length];
            try {
                iArr2[EnumC3244a.QUERY.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[EnumC3244a.ADD.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[EnumC3244a.REFRESH.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[EnumC3244a.REORDER.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[EnumC3244a.TITLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            f40076b = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10883k implements C9848c.a {
        public C10883k() {
        }

        @Override // p566b8.C9848c.a
        /* JADX INFO: renamed from: a */
        public final void mo14168a(float f10) {
            HashMap<String, String> map = PlaylistEditFragment.f40032e;
            PlaylistEditFragment.this.m15525y1().updatePreviewPlayProgress(f10);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$l */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10884l implements InterfaceC21222a<C4386s> {
        public C10884l() {
        }

        @Override // p803oi.InterfaceC21222a
        public final C4386s invoke() {
            return C0953M.m1666g(PlaylistEditFragment.this).f14923b.m7306e(R.id.action_new_playlist);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$m */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10885m implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C8543t f40079a;

        public C10885m(C8543t c8543t) {
            this.f40079a = c8543t;
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((C4386s) this.f40079a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$n */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10886n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C8543t f40080a;

        public C10886n(C8543t c8543t) {
            this.f40080a = c8543t;
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return ((C4386s) this.f40080a.getValue()).getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$o */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10887o implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C8543t f40081a;

        public C10887o(C8543t c8543t) {
            this.f40081a = c8543t;
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            return ((C4386s) this.f40081a.getValue()).f14915h.f17073l;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$p */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10889p extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C10889p() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return PlaylistEditFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$q */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10890q extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C10889p f40083a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10890q(C10889p c10889p) {
            super(0);
            this.f40083a = c10889p;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f40083a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$r */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10891r extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f40084a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10891r(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f40084a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f40084a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$s */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10892s extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f40085a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10892s(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f40085a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f40085a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$t */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10893t extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f40087b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10893t(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f40087b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f40087b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = PlaylistEditFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public PlaylistEditFragment() {
        C8543t c8543tM11031b = C8535l.m11031b(new C10884l());
        C10885m c10885m = new C10885m(c8543tM11031b);
        C19966H c19966h = C19965G.f64588a;
        this.f40034a = C9009a0.m12306a(this, c19966h.mo26494b(PlaylistEditViewModel.class), c10885m, new C10886n(c8543tM11031b), new C10887o(c8543tM11031b));
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C10890q(new C10889p()));
        this.f40035b = C9009a0.m12306a(this, c19966h.mo26494b(AudioPreviewViewModel.class), new C10891r(interfaceC8534kM11030a), new C10892s(interfaceC8534kM11030a), new C10893t(interfaceC8534kM11030a));
        this.f40037d = new C10883k();
    }

    /* JADX INFO: renamed from: B1 */
    public static InterfaceC25623t0 m15513B1(InterfaceC25604n interfaceC25604n) {
        interfaceC25604n.mo31810P(1975474882);
        WeakHashMap<View, C5640w1> weakHashMap = C5640w1.f19107x;
        C5640w1 c5640w1M8242c = C5640w1.a.m8242c(interfaceC25604n);
        InterfaceC25623t0 interfaceC25623t0M1095j = C0558f.m1095j(Boolean.valueOf(c5640w1M8242c.f19110c.m8174e().f67329d > 0), interfaceC25604n);
        interfaceC25604n.mo31804J();
        return interfaceC25623t0M1095j;
    }

    /* JADX INFO: renamed from: C1 */
    public static void m15514C1(PlaylistEditFragment playlistEditFragment, ClickEvent.ClickTargetType clickTargetType, ClickEvent.ClickActionType clickActionType, String str, String str2, ArrayList arrayList, HashMap map, int i10) {
        String str3 = (i10 & 4) != 0 ? null : str;
        ArrayList arrayList2 = (i10 & 128) != 0 ? null : arrayList;
        HashMap map2 = (i10 & 256) != 0 ? null : map;
        playlistEditFragment.getClass();
        Objects.toString(clickActionType);
        Objects.toString(clickTargetType);
        C13332c.m16936g(playlistEditFragment, clickTargetType, clickActionType, str2, null, arrayList2, null, null, str3, map2);
    }

    /* JADX INFO: renamed from: x1 */
    public static final C21866j m15515x1(PlaylistEditFragment playlistEditFragment, AudioPreviewViewModel audioPreviewViewModel, InterfaceC25604n interfaceC25604n) {
        playlistEditFragment.getClass();
        interfaceC25604n.mo31810P(956297704);
        InterfaceC6251o interfaceC6251o = (InterfaceC6251o) interfaceC25604n.mo31835y(C21471o0.f69652i);
        interfaceC25604n.mo31810P(118915813);
        Object objMo31795A = interfaceC25604n.mo31795A();
        InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
        if (objMo31795A == c26305a) {
            objMo31795A = new C10863O0(interfaceC6251o, audioPreviewViewModel, playlistEditFragment, 0);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        InterfaceC21233l interfaceC21233l = (InterfaceC21233l) objMo31795A;
        interfaceC25604n.mo31804J();
        MediaEntity value = audioPreviewViewModel.getItemPreviewed().getValue();
        interfaceC25604n.mo31810P(118944373);
        boolean zMo31809O = interfaceC25604n.mo31809O(value);
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (zMo31809O || objMo31795A2 == c26305a) {
            objMo31795A2 = new C21866j(interfaceC21233l, audioPreviewViewModel.getPreviewProgressStateFlow(), audioPreviewViewModel.getItemPreviewed().getValue());
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        C21866j c21866j = (C21866j) objMo31795A2;
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31804J();
        return c21866j;
    }

    /* JADX INFO: renamed from: z1 */
    public static ArrayList m15516z1(MediaEntity mediaEntity, ClickEvent.ClickTargetType clickTargetType, String str) {
        String id2;
        ArrayList arrayList = new ArrayList();
        if (mediaEntity == null || (id2 = mediaEntity.getId()) == null) {
            id2 = "";
        }
        arrayList.add(C10056H.m14324s(new Pair("locationType", clickTargetType.getTargetName()), new Pair("id", id2)));
        LinkedHashMap linkedHashMapM14325t = C10056H.m14325t(new Pair("locationType", "Shelf"));
        if (str != null) {
        }
        arrayList.add(linkedHashMapM14325t);
        return arrayList;
    }

    /* JADX INFO: renamed from: A1 */
    public final PlaylistEditViewModel m15517A1() {
        return (PlaylistEditViewModel) this.f40034a.getValue();
    }

    /* JADX INFO: renamed from: D1 */
    public final void m15518D1() {
        AbstractC7972f.dismissModalBottomSheet$default(this, null, 1, null);
        m15525y1().resetPreviewState();
    }

    /* JADX INFO: renamed from: E1 */
    public final void m15519E1(long j10) {
        if (m15517A1().getLaunchMode() == EnumC15594w0.NEW_PLAYLIST || m15517A1().getLaunchMode() == EnumC15594w0.NEW_PLAYLIST_WITH_TRACKS) {
            Bundle bundle = new Bundle();
            bundle.putInt("launchMode", 1);
            bundle.putLong("medialibrary_pid", j10);
            C3671p.f12515f.mo6950e(new C13394b(R.id.action_playlist, bundle, EnumC12179z.LIBRARY, null, false, 24));
            C0953M.m1666g(this).m6720e(R.id.action_pop_to_music_content, null, null, null);
        }
    }

    @Override // p508Yb.AbstractC7972f
    public final void PageContent(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(789042951);
        Unit unit = Unit.f64582a;
        interfaceC25604n.mo31810P(-1915452592);
        boolean zMo31797C = interfaceC25604n.mo31797C(this);
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
            objMo31795A = new C5863F5(this, 6);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        interfaceC25604n.mo31804J();
        C25555V.m31750c(unit, (InterfaceC21233l) objMo31795A, interfaceC25604n);
        InterfaceC4280i interfaceC4280iM4886b = C3058w.m4886b(C5589f1.m8193d(InterfaceC4280i.a.f14547a, 1.0f), C7017y.f23605b, C6981a0.f23513a);
        WeakHashMap<View, C5640w1> weakHashMap = C5640w1.f19107x;
        InterfaceC4280i interfaceC4280iM8249c = C5646y1.m8249c(interfaceC4280iM4886b, new C5533H(C5640w1.a.m8242c(interfaceC25604n).f19110c, C5640w1.a.m8242c(interfaceC25604n).f19112e));
        InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
        int iHashCode = Long.hashCode(interfaceC25604n.mo31823m());
        InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n.mo31827q();
        InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8249c, interfaceC25604n);
        InterfaceC21000g.f68439I.getClass();
        C20956E.a aVar = InterfaceC21000g.a.f68441b;
        if (interfaceC25604n.mo31821k() == null) {
            C4060K.m6155g();
            throw null;
        }
        interfaceC25604n.mo31801G();
        if (interfaceC25604n.mo31817g()) {
            interfaceC25604n.mo31802H(aVar);
        } else {
            interfaceC25604n.mo31828r();
        }
        C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, interfaceC25604n);
        C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n);
        C25528H1.m31690a(interfaceC25604n, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
        C25528H1.m31691b(interfaceC25604n, InterfaceC21000g.a.f68447h);
        C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n);
        m15522u1(interfaceC25604n, i10 & 14);
        interfaceC25604n.mo31831u();
        interfaceC25604n.mo31804J();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageId() {
        return m15517A1().getMetricsPageId();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageType() {
        return "ContentEditor";
    }

    @Override // p508Yb.AbstractC7972f
    public final boolean isDarkTheme(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(-486577316);
        interfaceC25604n.mo31804J();
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final boolean isMetricImpressionEnabled() {
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void observeChangesForNavigationFragment() {
        super.observeChangesForNavigationFragment();
        InterfaceC15617d interfaceC15617d = this.observeChangesFromActivity;
        if (interfaceC15617d != null) {
            interfaceC15617d.observeEvent(88, new BasePropertiesChangeViewModelObserver<InterfaceC2854a>(getViewLifecycleOwner()) { // from class: com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.observeChangesForNavigationFragment.1
                @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                public void onUpdate(InterfaceC2854a payload) {
                    PlaylistEditFragment playlistEditFragment = PlaylistEditFragment.this;
                    HashMap<String, String> map = PlaylistEditFragment.f40032e;
                    playlistEditFragment.m15517A1().endSession();
                    PlaylistEditFragment.this.m15517A1().setEndSessionTriggeredExternally(true);
                    PlaylistEditFragment.this.onBackPressed();
                }
            });
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a
    public final boolean onBackPressed() {
        if (!super.onBackPressed()) {
            if (getF50253h0()) {
                EnumC13331b.m16895B(getContext(), this.impressionLogger);
            }
            int integer = getResources().getInteger(R.integer.slide_animation_duration);
            C6429s.f21652a.getClass();
            C6429s.m8670g(C0911a.m1575g(this), integer);
            m15517A1().endSession();
            Bundle arguments = getArguments();
            if (arguments == null || !DialogHostFragmentKt.m15260c(arguments)) {
                if (!m15517A1().getEndTriggeredExternally() && m15517A1().getEditState().getValue() == EnumC11156j.GENERATING) {
                    AbstractC6424n0 value = m15517A1().getShaderState().getValue();
                    value.getClass();
                    if (value instanceof AbstractC6424n0.b) {
                        C4101g.m6221c(C0911a.m1575g(this), null, null, new C10810D1(this, null), 3);
                        return true;
                    }
                }
                finish();
            }
        }
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroyView() {
        Window window;
        super.onDestroyView();
        ActivityC9033t activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            Integer num = this.f40036c;
            window.setSoftInputMode(num != null ? num.intValue() : 32);
        }
        m15525y1().resetPreviewState();
        C9848c previewPlayer = m15525y1().getPreviewPlayer();
        if (previewPlayer != null) {
            previewPlayer.m14166b();
        }
        m15525y1().setPreviewPlayer(null);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onPause() {
        super.onPause();
        m15525y1().resetPreviewState();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        Window window;
        Window window2;
        WindowManager.LayoutParams attributes;
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        getFloatingElementsViewModel().setContainerGradientsBaseColor(C1255m.m2187L(C7017y.f23611h));
        getFloatingElementsViewModel().setContainerBottomGradientOverlayColor(C1255m.m2187L(m15517A1().getInitialBackgroundColor()));
        m15517A1().getStartEditSessionLiveData().observe(getViewLifecycleOwner(), new PlaylistEditFragment$sam$androidx_lifecycle_Observer$0(new C2971P(this, 5)));
        m15517A1().getEndEditSessionLiveData().observe(getViewLifecycleOwner(), new PlaylistEditFragment$sam$androidx_lifecycle_Observer$0(new C9907a(this, 1)));
        InterfaceC15614a activityLevelAttributesReaderInterface = getActivityLevelAttributesReaderInterface();
        Integer numValueOf = null;
        InterfaceC2854a interfaceC2854a = activityLevelAttributesReaderInterface != null ? (InterfaceC2854a) activityLevelAttributesReaderInterface.getAttributeValue(32, InterfaceC2854a.class) : null;
        if (interfaceC2854a != null && interfaceC2854a.mo3700y() != InterfaceC2854a.c.IDLE) {
            InterfaceC2854a playlistEditSession = m15517A1().getPlaylistEditSession();
            long jPlaylistPersistentID = playlistEditSession != null ? playlistEditSession.playlistPersistentID() : 0L;
            m15517A1().endSession();
            onBackPressed();
            m15519E1(jPlaylistPersistentID);
            return;
        }
        ActivityC9033t activity = getActivity();
        if (activity != null && (window2 = activity.getWindow()) != null && (attributes = window2.getAttributes()) != null) {
            numValueOf = Integer.valueOf(attributes.softInputMode);
        }
        this.f40036c = numValueOf;
        ActivityC9033t activity2 = getActivity();
        if (activity2 != null && (window = activity2.getWindow()) != null) {
            window.setSoftInputMode(48);
        }
        AudioPreviewViewModel audioPreviewViewModelM15525y1 = m15525y1();
        ActivityC9033t activityC9033tRequireActivity = requireActivity();
        C19981l.m26524f(activityC9033tRequireActivity, "requireActivity(...)");
        audioPreviewViewModelM15525y1.setPreviewPlayer(new C9848c(activityC9033tRequireActivity, this.f40037d));
    }

    /* JADX INFO: renamed from: s1 */
    public final void m15520s1(final C10508b c10508b, final InterfaceC21222a<Unit> interfaceC21222a, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        String string;
        String string2;
        String string3;
        String str;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-621056610);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31797C(c10508b) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(this) ? 256 : 128;
        }
        if ((i11 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            EnumC3240a enumC3240a = c10508b.f38406c;
            Objects.toString(enumC3240a);
            String string4 = getString(R.string.anthemerror_generic_title);
            C19981l.m26524f(string4, "getString(...)");
            String string5 = getString(R.string.ok);
            C19981l.m26524f(string5, "getString(...)");
            int i12 = C10882j.f40075a[enumC3240a.ordinal()];
            String str2 = c10508b.f38405b;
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
                    if (C19981l.m26521c(str2, PlaylistEditViewModel.CLIENT_REFRESH_ALL_NO_MIN_COUNT)) {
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
                    if (m15517A1().isNewPlaylist()) {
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
                    if (C19981l.m26521c(str2, PlaylistEditViewModel.CLIENT_NETWORKISSUE_IDENTIFIED)) {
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
                    throw new C8537n();
            }
            C15478z.m19266a(string2, str, string5, false, false, interfaceC21222a, interfaceC21222a, null, c25613qMo31819i, ((i11 << 15) & 3670016) | 24576 | ((i11 << 18) & 29360128), C13449BR.monthTextColor);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.android.music.collection.mediaapi.fragment.I0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    HashMap<String, String> map = PlaylistEditFragment.f40032e;
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    this.f39914a.m15520s1(c10508b, interfaceC21222a, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: t1 */
    public final void m15521t1(C21867k c21867k, int i10, final InterfaceC21222a<Unit> interfaceC21222a, InterfaceC25604n interfaceC25604n, int i11) {
        Object obj;
        final InterfaceC21222a<Unit> interfaceC21222a2;
        C15417b1 c15417b1;
        final PlaylistEditFragment playlistEditFragment = this;
        final C21867k c21867k2 = c21867k;
        final int i12 = i10;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1464723208);
        int i13 = i11 | (c25613qMo31819i.mo31797C(c21867k2) ? 4 : 2) | (c25613qMo31819i.mo31815e(i12) ? 32 : 16) | (c25613qMo31819i.mo31797C(playlistEditFragment) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if ((i13 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            interfaceC21222a2 = interfaceC21222a;
        } else {
            InterfaceC2854a playlistEditSession = playlistEditFragment.m15517A1().getPlaylistEditSession();
            final MediaEntity mediaEntityMo3686k = playlistEditSession != null ? playlistEditSession.mo3686k(i12) : null;
            float f10 = C15375H.f52059g;
            C25519E1 c25519e1 = C5068n.f17225d;
            C15406X c15406x = new C15406X(Integer.valueOf(R.drawable.actionsheet_checkmarkcircle), null, null, null, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36216z, f10, 0.0f, null, null, false, null, null, null, 1048526);
            C15419c0 c15419c0M19255a = C15414a1.m19255a(R.string.select, c25613qMo31819i, 6);
            c25613qMo31819i.mo31810P(1608878194);
            int i14 = i13 & 112;
            boolean zMo31797C = (i14 == 32) | c25613qMo31819i.mo31797C(c21867k2) | c25613qMo31819i.mo31797C(playlistEditFragment) | c25613qMo31819i.mo31797C(mediaEntityMo3686k);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31797C || objMo31795A == c26305a) {
                obj = new InterfaceC21222a() { // from class: com.apple.android.music.collection.mediaapi.fragment.L0
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        HashMap<String, String> map = PlaylistEditFragment.f40032e;
                        c21867k2.f71220c.invoke(Integer.valueOf(i12), Boolean.TRUE);
                        PlaylistEditFragment playlistEditFragment2 = playlistEditFragment;
                        playlistEditFragment2.m15518D1();
                        interfaceC21222a.invoke();
                        ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.button;
                        ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.SELECT;
                        MediaEntity mediaEntity = mediaEntityMo3686k;
                        PlaylistEditFragment.m15514C1(playlistEditFragment2, clickTargetType, clickActionType, EnumC13331b.ACTION_CONTEXT_CONTEXTUAL_ACTION, mediaEntity != null ? mediaEntity.getId() : null, null, null, FcKind.MULTIPLY_RADIO_LIST);
                        return Unit.f64582a;
                    }
                };
                c21867k2 = c21867k2;
                playlistEditFragment = playlistEditFragment;
                i12 = i12;
                c25613qMo31819i.mo31830t(obj);
            } else {
                obj = objMo31795A;
            }
            c25613qMo31819i.m31917Y(false);
            C15410Z c15410z = new C15410Z("select", c15406x, c15419c0M19255a, (InterfaceC21222a) obj, 0);
            C15406X c15406x2 = new C15406X(Integer.valueOf(R.drawable.actionsheet_remove_playlist), null, null, null, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36216z, f10, 0.0f, null, null, false, null, null, null, 1048526);
            C15419c0 c15419c0M19255a2 = C15414a1.m19255a(R.string.remove_from_playlist, c25613qMo31819i, 6);
            c25613qMo31819i.mo31810P(1608906642);
            boolean zMo31797C2 = c25613qMo31819i.mo31797C(c21867k2) | (i14 == 32) | c25613qMo31819i.mo31797C(playlistEditFragment);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31797C2 || objMo31795A2 == c26305a) {
                interfaceC21222a2 = interfaceC21222a;
                objMo31795A2 = new InterfaceC21222a() { // from class: com.apple.android.music.collection.mediaapi.fragment.M0
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        HashMap<String, String> map = PlaylistEditFragment.f40032e;
                        C21867k c21867k3 = c21867k2;
                        c21867k3.f71221d.invoke(Integer.valueOf(i12));
                        PlaylistEditFragment playlistEditFragment2 = playlistEditFragment;
                        playlistEditFragment2.m15518D1();
                        interfaceC21222a2.invoke();
                        PlaylistEditFragment.m15514C1(playlistEditFragment2, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.DELETE, EnumC13331b.ACTION_CONTEXT_CONTEXTUAL_ACTION, playlistEditFragment2.getMetricPageId(), null, null, FcKind.MULTIPLY_RADIO_LIST);
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A2);
            } else {
                interfaceC21222a2 = interfaceC21222a;
            }
            c25613qMo31819i.m31917Y(false);
            C15410Z c15410z2 = new C15410Z("remove", c15406x2, c15419c0M19255a2, (InterfaceC21222a) objMo31795A2, 0);
            ArrayList arrayList = new ArrayList();
            arrayList.add(c15410z);
            arrayList.add(c15410z2);
            if (mediaEntityMo3686k == null) {
                c15417b1 = null;
            } else {
                c25613qMo31819i.mo31810P(1208552154);
                float f11 = 80;
                C15406X c15406x3 = new C15406X(null, null, null, C3300f.m5179f(C5540J0.m8136a(C5589f1.m8195f(InterfaceC4280i.a.f14547a, f11), mediaEntityMo3686k.getImageAspectRatio(), false), C8365h.m10884a(1)), 0L, 0.0f, f11, mediaEntityMo3686k.getContentType() == 2 ? EnumC19326a.BOUNDED_BOX.m25649a() : EnumC19326a.SPECIFIC_RECTANGLE.m25649a(), null, false, null, mediaEntityMo3686k.getContentType() == 2 ? InterfaceC20527k.a.f66630a : InterfaceC20527k.a.f66631b, mediaEntityMo3686k, 229175);
                String subtitle = mediaEntityMo3686k.getSubtitle();
                C25519E1 c25519e2 = C5068n.f17226e;
                C15417b1 c15417b2 = new C15417b1(c15406x3, new C15419c0(null, mediaEntityMo3686k.getTitle(), ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36216z, ((C9922g) c25613qMo31819i.mo31835y(c25519e2)).f36259m.m24823d(c25613qMo31819i), 2, 81), null, new C15419c0(null, subtitle, C23396a.m29690a(c25613qMo31819i, R.color.system_gray), ((C9922g) c25613qMo31819i.mo31835y(c25519e2)).f36266t.m24823d(c25613qMo31819i), 1, 81), null, 20);
                c25613qMo31819i.m31917Y(false);
                c15417b1 = c15417b2;
            }
            playlistEditFragment.showModalBottomSheet(new C15390O0(arrayList, (C15477y0) null, (InterfaceC4280i) null, c15417b1, 22));
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C10847N0(playlistEditFragment, c21867k2, i12, interfaceC21222a2, i11);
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
    /* JADX INFO: renamed from: u1 */
    public final void m15522u1(InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        boolean z10;
        C6428r c6428r;
        float f10;
        boolean z11;
        float f11;
        C6423n c6423n;
        AbstractC6424n0 abstractC6424n0;
        AbstractC6424n0.b bVar;
        String str;
        boolean z12;
        C6427q c6427q;
        boolean z13;
        C6421m c6421m;
        C10508b c10508b;
        ?? r10;
        boolean zMo31797C;
        Object objMo31795A;
        boolean z14;
        ?? r11;
        ?? r12;
        ?? r13;
        int i12;
        int i13;
        boolean zMo31797C2;
        Object objMo31795A2;
        boolean zMo31797C3;
        Object objMo31795A3;
        Object objMo31795A4;
        InterfaceC25617r0 toolbarHeightInPx;
        Object objM3855d;
        InterfaceC25617r0 interfaceC25617r0;
        InterfaceC6251o focusManager;
        InterfaceC2854a playlistEditSession;
        Boolean boolValueOf;
        InterfaceC2854a playlistEditSession2;
        Boolean boolValueOf2;
        boolean zMo31815e;
        Object objMo31795A5;
        boolean zMo31809O;
        Object objMo31795A6;
        C4390w c4390wM1666g;
        boolean zMo31809O2;
        ?? M7306e;
        ?? r14;
        InterfaceC9169g0 viewModelStoreOwner;
        boolean zBooleanValue;
        Object objMo31795A7;
        final InterfaceC21222a interfaceC21222a;
        final InterfaceC4289c interfaceC4289c;
        AbstractC23015a defaultViewModelCreationExtras;
        boolean zIsEmptyState;
        boolean zIsAnthemEnabled;
        InterfaceC25623t0 interfaceC25623t0M1089c;
        InterfaceC25623t0 interfaceC25623t0M28510c;
        boolean zMo31813c;
        Object objMo31795A8;
        Object objMo31795A9;
        final float f12;
        final int i14;
        Object objMo31795A10;
        InterfaceC25623t0 interfaceC25623t0;
        EnumC15469u0 enumC15469u0;
        boolean zMo31809O3;
        Object objMo31795A11;
        boolean zMo31809O4;
        Object objMo31795A12;
        boolean zMo31813c2;
        Object objMo31795A13;
        boolean zMo31809O5;
        Object objMo31795A14;
        final float f13;
        final float f14;
        InterfaceC25623t0 interfaceC25623t0M1095j;
        InterfaceC25623t0 interfaceC25623t0M1095j2;
        Object objMo31795A15;
        InterfaceC25623t0 interfaceC25623t1;
        C4292f c4292f;
        C4292f c4292f2;
        C25597k1 c25597k1;
        int i15;
        Object objM31781p;
        Object objM31958d;
        boolean zMo31814d;
        Object objMo31795A16;
        boolean zMo31809O6;
        Object objMo31795A17;
        int i16;
        C25151Q c25151qM6556k;
        boolean zMo31809O7;
        Object objMo31795A18;
        boolean zMo31809O8;
        Object objMo31795A19;
        InterfaceC25623t0 interfaceC25623t0M1095j3;
        Object objMo31795A20;
        InterfaceC25623t0 interfaceC25623t2;
        boolean zMo31813c3;
        Object objMo31795A21;
        boolean z15;
        InterfaceC25623t0 interfaceC25623t3;
        boolean zMo31813c4;
        Object objMo31795A22;
        boolean zMo31797C4;
        Object objMo31795A23;
        boolean zMo31809O9;
        Object objMo31795A24;
        float f15;
        float fMo6312A1;
        int i17;
        int i18;
        int i19;
        float fMo6312A2;
        float f16;
        ?? r15;
        ?? r16;
        PlaylistEditFragment playlistEditFragment = this;
        ?? Mo31819i = interfaceC25604n.mo31819i(980029108);
        int i20 = (i10 & 6) == 0 ? i10 | (Mo31819i.mo31797C(playlistEditFragment) ? 4 : 2) : i10;
        if ((i20 & 3) == 2 && Mo31819i.mo31820j()) {
            Mo31819i.mo31803I();
            i13 = 0;
            r15 = Mo31819i;
            r16 = playlistEditFragment;
        } else {
            Object objMo31795A25 = Mo31819i.mo31795A();
            Object obj = InterfaceC25604n.a.f87992a;
            if (objMo31795A25 == obj) {
                C25549S c25549s = C25555V.f87862a;
                objMo31795A25 = C2044B0.m3392f(Mo31819i.mo31826p(), Mo31819i);
            }
            InterfaceC4052G interfaceC4052G = (InterfaceC4052G) objMo31795A25;
            InterfaceC25623t0 interfaceC25623t0M1089c2 = C0558f.m1089c(playlistEditFragment.m15517A1().getData(), Mo31819i);
            Mo31819i.mo31810P(619949496);
            Object objMo31795A26 = Mo31819i.mo31795A();
            if (objMo31795A26 == obj) {
                objMo31795A26 = C0558f.m1093h(Boolean.FALSE);
                Mo31819i.mo31830t(objMo31795A26);
            }
            InterfaceC25623t0 interfaceC25623t4 = (InterfaceC25623t0) objMo31795A26;
            Mo31819i.m31917Y(false);
            InterfaceC25623t0 interfaceC25623t0M1089c3 = C0558f.m1089c(playlistEditFragment.m15517A1().getErrorEventFlow(), Mo31819i);
            Mo31819i.mo31810P(619953624);
            Object objMo31795A27 = Mo31819i.mo31795A();
            if (objMo31795A27 == obj) {
                objMo31795A27 = C0558f.m1093h(Boolean.FALSE);
                Mo31819i.mo31830t(objMo31795A27);
            }
            InterfaceC25623t0 interfaceC25623t5 = (InterfaceC25623t0) objMo31795A27;
            Object objM3855d2 = C2448C.m3855d(619955949, Mo31819i, false);
            if (objM3855d2 == obj) {
                objM3855d2 = C0558f.m1093h(EnumC21868l.NONE);
                Mo31819i.mo31830t(objM3855d2);
            }
            InterfaceC25623t0 interfaceC25623t6 = (InterfaceC25623t0) objM3855d2;
            Mo31819i.m31917Y(false);
            Unit unit = Unit.f64582a;
            Mo31819i.mo31810P(619958846);
            boolean zMo31797C5 = Mo31819i.mo31797C(playlistEditFragment);
            Object objMo31795A28 = Mo31819i.mo31795A();
            if (zMo31797C5 || objMo31795A28 == obj) {
                objMo31795A28 = playlistEditFragment.new C10874b(null);
                Mo31819i.mo31830t(objMo31795A28);
            }
            Mo31819i.m31917Y(false);
            C25555V.m31754g(unit, (InterfaceC21237p) objMo31795A28, Mo31819i);
            Mo31819i.mo31810P(619966808);
            boolean zMo31797C6 = Mo31819i.mo31797C(playlistEditFragment);
            Object objMo31795A29 = Mo31819i.mo31795A();
            if (zMo31797C6 || objMo31795A29 == obj) {
                objMo31795A29 = playlistEditFragment.new C10875c(null);
                Mo31819i.mo31830t(objMo31795A29);
            }
            Mo31819i.m31917Y(false);
            C25555V.m31754g(unit, (InterfaceC21237p) objMo31795A29, Mo31819i);
            InterfaceC25623t0 interfaceC25623t0M1089c4 = C0558f.m1089c(playlistEditFragment.m15517A1().getShaderState(), Mo31819i);
            InterfaceC25623t0 interfaceC25623t0M1089c5 = C0558f.m1089c(playlistEditFragment.m15517A1().getEditState(), Mo31819i);
            InterfaceC25623t0 interfaceC25623t0M1089c6 = C0558f.m1089c(playlistEditFragment.m15517A1().getFirstTrackColor(), Mo31819i);
            InterfaceC4289c density = (InterfaceC4289c) Mo31819i.mo31835y(C21471o0.f69651h);
            int iMo28150a = (int) (((InterfaceC21481r1) Mo31819i.mo31835y(C21471o0.f69663t)).mo28150a() & 4294967295L);
            C25551T c25551t = AndroidCompositionLocals_androidKt.f30408a;
            int i21 = ((Configuration) Mo31819i.mo31835y(c25551t)).screenHeightDp;
            int i22 = ((Configuration) Mo31819i.mo31835y(c25551t)).screenWidthDp;
            Pair pair = new Pair(Float.valueOf(ExtensionsKt.m19294B(i22, Mo31819i)), Float.valueOf(ExtensionsKt.m19294B(i21, Mo31819i)));
            C7428e.f25154a.getClass();
            EnumC7424a enumC7424aM9873a = C7428e.m9873a(Mo31819i);
            C25519E1 c25519e1 = C6390T.f21501a;
            C19981l.m26525g(enumC7424aM9873a, "<this>");
            switch (C6390T.a.f21502a[enumC7424aM9873a.ordinal()]) {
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
                    throw new C8537n();
            }
            Mo31819i.mo31810P(620015810);
            AbstractC6424n0 abstractC6424n1 = (AbstractC6424n0) interfaceC25623t0M1089c4.getValue();
            AbstractC6424n0.b bVar2 = AbstractC6424n0.b.f21628a;
            String str2 = "density";
            if (!C19981l.m26521c(abstractC6424n1, bVar2) || Build.VERSION.SDK_INT < 31) {
                i20 = i20;
                z10 = false;
                c6428r = null;
            } else {
                Mo31819i.mo31810P(620019138);
                boolean zMo31809O10 = Mo31819i.mo31809O(pair) | Mo31819i.mo31809O(density) | Mo31819i.mo31815e(i11);
                Object objMo31795A30 = Mo31819i.mo31795A();
                if (zMo31809O10 || objMo31795A30 == obj) {
                    float f17 = C6428r.f21641j;
                    C19981l.m26525g(density, "density");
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
                    objMo31795A30 = new C6428r(fFloatValue, fFloatValue2, new Pair(Float.valueOf(f19), Float.valueOf(f16)), f20, f21, f22, (i11 == 1 || !(i11 == 3 || i11 == 5)) ? 0.45f : 0.25f, C6398a0.m8656c(density.mo6312A1(C6428r.f21641j), Shader.TileMode.CLAMP), C6398a0.m8656c(density.mo6312A1(C6428r.f21642k), Shader.TileMode.MIRROR));
                    Mo31819i.mo31830t(objMo31795A30);
                }
                c6428r = (C6428r) objMo31795A30;
                z10 = false;
                Mo31819i.m31917Y(false);
            }
            Mo31819i.m31917Y(z10);
            boolean zIsNaN = Float.isNaN(((C9927l) Mo31819i.mo31835y(C5068n.f17224c)).f36386r);
            boolean zIsAnthemEnabled2 = playlistEditFragment.m15517A1().isAnthemEnabled();
            C6428r c6428r2 = c6428r;
            Mo31819i.mo31810P(620035597);
            boolean zMo31813c5 = Mo31819i.mo31813c(zIsNaN) | Mo31819i.mo31813c(zIsAnthemEnabled2) | Mo31819i.mo31809O(density);
            Object objMo31795A31 = Mo31819i.mo31795A();
            if (zMo31813c5 || objMo31795A31 == obj) {
                objMo31795A31 = Float.valueOf((playlistEditFragment.m15517A1().isAnthemEnabled() && zIsNaN) ? density.mo6312A1(C15458p0.f52371b) : 0.0f);
                Mo31819i.mo31830t(objMo31795A31);
            }
            float fFloatValue3 = ((Number) objMo31795A31).floatValue();
            Mo31819i.m31917Y(false);
            C6422m0 colors = (C6422m0) Mo31819i.mo31835y(C6390T.f21501a);
            Mo31819i.mo31810P(620047719);
            if (C19981l.m26521c((AbstractC6424n0) interfaceC25623t0M1089c4.getValue(), bVar2)) {
                f10 = 1.0f;
                if (Build.VERSION.SDK_INT >= 31) {
                    Mo31819i.mo31810P(620051047);
                    boolean zMo31809O11 = Mo31819i.mo31809O(pair) | Mo31819i.mo31809O(density) | Mo31819i.mo31815e(i11) | Mo31819i.mo31814d(fFloatValue3);
                    Object objMo31795A32 = Mo31819i.mo31795A();
                    if (zMo31809O11 || objMo31795A32 == obj) {
                        float f23 = C6423n.f21616g;
                        C19981l.m26525g(density, "density");
                        C19981l.m26525g(colors, "colors");
                        float fFloatValue4 = ((Number) pair.getFirst()).floatValue();
                        float fFloatValue5 = ((Number) pair.getSecond()).floatValue();
                        float fMin = Math.min(fFloatValue4, fFloatValue5) * 0.95f;
                        float fMax = Math.max(fFloatValue4, fFloatValue5) * 0.5f;
                        float f24 = fMin > fMax ? fMax : fMin;
                        float f25 = -(fFloatValue3 / 2.0f);
                        C7006n c7006nM8656c = (i11 == 1 || i11 == 3 || i11 != 5) ? C6398a0.m8656c(density.mo6312A1(C6423n.f21616g), Shader.TileMode.CLAMP) : C6398a0.m8656c(density.mo6312A1(C6423n.f21616g * 1.65f), Shader.TileMode.CLAMP);
                        C7006n c7006n = c7006nM8656c;
                        Float fValueOf = Float.valueOf(0.0f);
                        long j10 = colors.f21601a;
                        Pair pair2 = new Pair(fValueOf, new C7017y(j10));
                        Float fValueOf2 = Float.valueOf(0.15f);
                        long j11 = colors.f21605e;
                        Pair pair3 = new Pair(fValueOf2, new C7017y(C7017y.m9469b(j11, 0.35f)));
                        Pair pair4 = new Pair(Float.valueOf(0.35f), new C7017y(C7017y.m9469b(colors.f21613m, 0.2f)));
                        Pair pair5 = new Pair(Float.valueOf(0.5f), new C7017y(C7017y.m9469b(j11, 0.35f)));
                        Pair pair6 = new Pair(Float.valueOf(0.65f), new C7017y(j10));
                        Float fValueOf3 = Float.valueOf(0.85f);
                        long j12 = colors.f21612l;
                        f11 = 0.25f;
                        Pair[] pairArr = {pair2, pair3, pair4, pair5, pair6, new Pair(fValueOf3, new C7017y(C7017y.m9469b(j12, 0.25f))), new Pair(Float.valueOf(0.9f), new C7017y(C7017y.m9469b(colors.f21614n, 0.375f))), new Pair(Float.valueOf(0.95f), new C7017y(C7017y.m9469b(j12, 0.25f))), new Pair(Float.valueOf(1.0f), new C7017y(j10))};
                        ArrayList arrayList = new ArrayList(9);
                        for (int i23 = 0; i23 < 9; i23++) {
                            arrayList.add(new C7017y(((C7017y) pairArr[i23].getSecond()).f23614a));
                        }
                        ArrayList arrayList2 = new ArrayList(9);
                        for (int i24 = 0; i24 < 9; i24++) {
                            arrayList2.add(Float.valueOf(((Number) pairArr[i24].getFirst()).floatValue()));
                        }
                        objMo31795A32 = new C6423n(fFloatValue4, fFloatValue5, f24, f25, c7006n, new C6999j0(arrayList, arrayList2));
                        Mo31819i.mo31830t(objMo31795A32);
                    } else {
                        f11 = 0.25f;
                    }
                    z11 = false;
                    Mo31819i.m31917Y(false);
                    c6423n = (C6423n) objMo31795A32;
                }
                Mo31819i.m31917Y(z11);
                Mo31819i.mo31810P(620065622);
                abstractC6424n0 = (AbstractC6424n0) interfaceC25623t0M1089c4.getValue();
                bVar = AbstractC6424n0.b.f21628a;
                if (C19981l.m26521c(abstractC6424n0, bVar) || Build.VERSION.SDK_INT < 31) {
                    str = str2;
                    z12 = false;
                    c6427q = null;
                } else {
                    Mo31819i.mo31810P(620068950);
                    boolean zMo31809O12 = Mo31819i.mo31809O(density) | Mo31819i.mo31815e(i11);
                    Object objMo31795A33 = Mo31819i.mo31795A();
                    if (zMo31809O12 || objMo31795A33 == obj) {
                        str = str2;
                        C19981l.m26525g(density, str);
                        C23530a c23530a = i11 != 1 ? (i11 == 3 || i11 == 5) ? new C23530a(0.0f, 130.0f) : new C23530a(0.0f, 180.0f) : new C23530a(0.0f, 180.0f);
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
                            fMo6312A2 = density.mo6312A1(C6426p.f21632a);
                        } else if (i11 != i18) {
                            fMo6312A2 = i11 != i17 ? density.mo6312A1(C6426p.f21632a) : density.mo6312A1(C6426p.f21634c);
                        } else {
                            fMo6312A2 = density.mo6312A1(C6426p.f21633b);
                        }
                        objMo31795A33 = new C6427q(c23530a, i19, f26, f27, f28, C6398a0.m8656c(fMo6312A2, Shader.TileMode.CLAMP));
                        Mo31819i.mo31830t(objMo31795A33);
                    } else {
                        str = str2;
                    }
                    c6427q = (C6427q) objMo31795A33;
                    z12 = false;
                    Mo31819i.m31917Y(false);
                }
                Mo31819i.m31917Y(z12);
                Mo31819i.mo31810P(620077244);
                if (C19981l.m26521c((AbstractC6424n0) interfaceC25623t0M1089c4.getValue(), bVar) || Build.VERSION.SDK_INT < 31) {
                    z13 = false;
                    c6421m = null;
                } else {
                    Mo31819i.mo31810P(620080572);
                    boolean zMo31809O13 = Mo31819i.mo31809O(density) | Mo31819i.mo31815e(i11);
                    Object objMo31795A34 = Mo31819i.mo31795A();
                    if (zMo31809O13 || objMo31795A34 == obj) {
                        C19981l.m26525g(density, str);
                        if (i11 == 1) {
                            fMo6312A1 = density.mo6312A1(C6419l.f21593a);
                        } else if (i11 != 3) {
                            fMo6312A1 = i11 != 5 ? density.mo6312A1(C6419l.f21593a) : density.mo6312A1(C6419l.f21595c);
                        } else {
                            fMo6312A1 = density.mo6312A1(C6419l.f21594b);
                        }
                        objMo31795A34 = new C6421m(C6398a0.m8656c(fMo6312A1, Shader.TileMode.CLAMP));
                        Mo31819i.mo31830t(objMo31795A34);
                    }
                    c6421m = (C6421m) objMo31795A34;
                    z13 = false;
                    Mo31819i.m31917Y(false);
                }
                Mo31819i.m31917Y(z13);
                c10508b = (C10508b) interfaceC25623t0M1089c3.getValue();
                Mo31819i.mo31810P(620088213);
                if (c10508b == null) {
                    r11 = this;
                    z14 = false;
                } else {
                    Mo31819i.mo31810P(-84830601);
                    r10 = this;
                    zMo31797C = Mo31819i.mo31797C(r10);
                    objMo31795A = Mo31819i.mo31795A();
                    if (zMo31797C || objMo31795A == obj) {
                        objMo31795A = new C1327j(r10, 3);
                        Mo31819i.mo31830t(objMo31795A);
                    }
                    z14 = false;
                    Mo31819i.m31917Y(false);
                    r10.m15520s1(c10508b, (InterfaceC21222a) objMo31795A, Mo31819i, (i20 << 6) & 896);
                    Unit unit2 = Unit.f64582a;
                    r11 = r10;
                }
                Mo31819i.m31917Y(z14);
                Mo31819i.mo31810P(620117086);
                if (((Boolean) interfaceC25623t0M1089c2.getValue()).booleanValue()) {
                    Long lValueOf = Long.valueOf(r11.m15517A1().getPid());
                    Mo31819i.mo31810P(620099407);
                    zMo31797C2 = Mo31819i.mo31797C(r11);
                    objMo31795A2 = Mo31819i.mo31795A();
                    if (zMo31797C2 || objMo31795A2 == obj) {
                        objMo31795A2 = new C0752g(r11, 5);
                        Mo31819i.mo31830t(objMo31795A2);
                    }
                    Mo31819i.m31917Y(false);
                    C25555V.m31750c(lValueOf, (InterfaceC21233l) objMo31795A2, Mo31819i);
                    if (r11.m15517A1().getPlaylistEditSession() == null) {
                        r12 = r11;
                        r13 = Mo31819i;
                        i12 = 1;
                    } else {
                        String str3 = (String) C21844b.m28510c(r11.m15517A1().getAnthemUpdate(), Mo31819i).getValue();
                        Mo31819i.mo31810P(-84811896);
                        zMo31797C3 = Mo31819i.mo31797C(r11);
                        objMo31795A3 = Mo31819i.mo31795A();
                        if (zMo31797C3 || objMo31795A3 == obj) {
                            objMo31795A3 = new C5591g0(r11, 1);
                            Mo31819i.mo31830t(objMo31795A3);
                        }
                        Mo31819i.m31917Y(false);
                        C25555V.m31750c(str3, (InterfaceC21233l) objMo31795A3, Mo31819i);
                        Mo31819i.mo31810P(-84806950);
                        objMo31795A4 = Mo31819i.mo31795A();
                        if (objMo31795A4 == obj) {
                            objMo31795A4 = new C25506A0(0);
                            Mo31819i.mo31830t(objMo31795A4);
                        }
                        toolbarHeightInPx = (InterfaceC25617r0) objMo31795A4;
                        objM3855d = C2448C.m3855d(-84796838, Mo31819i, false);
                        if (objM3855d == obj) {
                            objM3855d = new C25506A0(0);
                            Mo31819i.mo31830t(objM3855d);
                        }
                        interfaceC25617r0 = (InterfaceC25617r0) objM3855d;
                        Mo31819i.m31917Y(false);
                        InterfaceC25623t0 interfaceC25623t0M1089c7 = C0558f.m1089c(r11.m15517A1().getNumOfItemsInSession(), Mo31819i);
                        C25519E1 c25519e2 = C5068n.f17224c;
                        float f29 = ((C9927l) Mo31819i.mo31835y(c25519e2)).f36387s;
                        float f30 = ((C9927l) Mo31819i.mo31835y(c25519e2)).f36391w;
                        InterfaceC21430a1 interfaceC21430a1 = (InterfaceC21430a1) Mo31819i.mo31835y(C21471o0.f69659p);
                        focusManager = (InterfaceC6251o) Mo31819i.mo31835y(C21471o0.f69652i);
                        int iIntValue = ((Number) interfaceC25623t0M1089c7.getValue()).intValue();
                        playlistEditSession = r11.m15517A1().getPlaylistEditSession();
                        if (playlistEditSession != null) {
                            boolValueOf = Boolean.valueOf(playlistEditSession.mo3664B());
                        } else {
                            boolValueOf = null;
                        }
                        playlistEditSession2 = r11.m15517A1().getPlaylistEditSession();
                        if (playlistEditSession2 != null) {
                            boolValueOf2 = Boolean.valueOf(playlistEditSession2.mo3691p());
                        } else {
                            boolValueOf2 = null;
                        }
                        C6423n c6423n2 = c6423n;
                        Mo31819i.mo31810P(-84770960);
                        zMo31815e = Mo31819i.mo31815e(iIntValue) | Mo31819i.mo31809O(boolValueOf) | Mo31819i.mo31809O(boolValueOf2);
                        objMo31795A5 = Mo31819i.mo31795A();
                        if (zMo31815e || objMo31795A5 == obj) {
                            objMo31795A5 = C0558f.m1093h(Boolean.valueOf(r11.m15517A1().hideUndoRedoButtons()));
                            Mo31819i.mo31830t(objMo31795A5);
                        }
                        InterfaceC25623t0 interfaceC25623t7 = (InterfaceC25623t0) objMo31795A5;
                        Mo31819i.m31917Y(false);
                        EnumC11156j enumC11156j = (EnumC11156j) interfaceC25623t0M1089c5.getValue();
                        Mo31819i.mo31810P(-84762583);
                        zMo31809O = Mo31819i.mo31809O(enumC11156j);
                        objMo31795A6 = Mo31819i.mo31795A();
                        if (zMo31809O || objMo31795A6 == obj) {
                            objMo31795A6 = C0558f.m1093h(Boolean.valueOf(C6398a0.m8657d((EnumC11156j) interfaceC25623t0M1089c5.getValue())));
                            Mo31819i.mo31830t(objMo31795A6);
                        }
                        InterfaceC25623t0 interfaceC25623t8 = (InterfaceC25623t0) objMo31795A6;
                        Mo31819i.m31917Y(false);
                        InterfaceC25623t0 interfaceC25623t0M15513B1 = m15513B1(Mo31819i);
                        c4390wM1666g = C0953M.m1666g(r11);
                        C4386s c4386sM14349u = c4390wM1666g.f14923b.f17108f.m14349u();
                        Mo31819i.mo31810P(-84751809);
                        zMo31809O2 = Mo31819i.mo31809O(c4386sM14349u);
                        Object objMo31795A35 = Mo31819i.mo31795A();
                        r14 = objMo31795A35;
                        if (zMo31809O2 || objMo31795A35 == obj) {
                            try {
                                M7306e = c4390wM1666g.f14923b.m7306e(R.id.action_new_playlist);
                            } catch (Exception unused) {
                                M7306e = r11;
                            }
                            Mo31819i.mo31830t(M7306e);
                            r14 = M7306e;
                        }
                        ?? r17 = r14;
                        Mo31819i.m31917Y(false);
                        viewModelStoreOwner = (InterfaceC9169g0) r17;
                        Boolean bool = (Boolean) interfaceC25623t0M15513B1.getValue();
                        zBooleanValue = bool.booleanValue();
                        Mo31819i.mo31810P(-84725093);
                        objMo31795A7 = Mo31819i.mo31795A();
                        if (objMo31795A7 == obj) {
                            objMo31795A7 = new C1329l(interfaceC25617r0, 5);
                            Mo31819i.mo31830t(objMo31795A7);
                        }
                        interfaceC21222a = (InterfaceC21222a) objMo31795A7;
                        Mo31819i.m31917Y(false);
                        float f31 = C15458p0.f52370a;
                        C19981l.m26525g(viewModelStoreOwner, "viewModelStoreOwner");
                        C19981l.m26525g(toolbarHeightInPx, "toolbarHeightInPx");
                        C19981l.m26525g(focusManager, "focusManager");
                        Mo31819i.mo31810P(-1693707757);
                        interfaceC4289c = (InterfaceC4289c) Mo31819i.mo31835y(C21471o0.f69651h);
                        if (viewModelStoreOwner instanceof InterfaceC9183q) {
                            defaultViewModelCreationExtras = ((InterfaceC9183q) viewModelStoreOwner).getDefaultViewModelCreationExtras();
                        } else {
                            defaultViewModelCreationExtras = AbstractC23015a.a.f76903b;
                        }
                        ?? r18 = (PlaylistEditViewModel) C23265b.m29556a(C19965G.f64588a.mo26494b(PlaylistEditViewModel.class), viewModelStoreOwner, defaultViewModelCreationExtras, Mo31819i);
                        zIsEmptyState = r18.isEmptyState(Mo31819i, 0);
                        zIsAnthemEnabled = r18.isAnthemEnabled();
                        interfaceC25623t0M1089c = C0558f.m1089c(r18.getEditState(), Mo31819i);
                        interfaceC25623t0M28510c = C21844b.m28510c(r18.getAnthemUpdate(), Mo31819i);
                        Unit unit3 = Unit.f64582a;
                        Mo31819i.mo31810P(-1864985151);
                        zMo31813c = Mo31819i.mo31813c(zBooleanValue) | Mo31819i.mo31797C(focusManager);
                        objMo31795A8 = Mo31819i.mo31795A();
                        if (zMo31813c || objMo31795A8 == obj) {
                            objMo31795A8 = new C15446l0(zBooleanValue, focusManager, null);
                            Mo31819i.mo31830t(objMo31795A8);
                        }
                        Mo31819i.mo31804J();
                        C25555V.m31754g(unit3, (InterfaceC21237p) objMo31795A8, Mo31819i);
                        Mo31819i.mo31810P(-1864976784);
                        objMo31795A9 = Mo31819i.mo31795A();
                        if (objMo31795A9 == obj) {
                            if (zIsAnthemEnabled || !zIsNaN) {
                                f15 = 0;
                            } else {
                                f15 = C15458p0.f52371b;
                            }
                            C4292f c4292f3 = new C4292f(f15);
                            Mo31819i.mo31830t(c4292f3);
                            objMo31795A9 = c4292f3;
                        }
                        f12 = ((C4292f) objMo31795A9).f14580a;
                        Mo31819i.mo31804J();
                        WeakHashMap<View, C5640w1> weakHashMap = C5640w1.f19107x;
                        i14 = C5640w1.a.m8242c(Mo31819i).f19112e.m8174e().f67329d;
                        Object[] objArr = new Object[0];
                        Mo31819i.mo31810P(-1864964207);
                        objMo31795A10 = Mo31819i.mo31795A();
                        if (objMo31795A10 == obj) {
                            objMo31795A10 = new C5769F(3);
                            Mo31819i.mo31830t(objMo31795A10);
                        }
                        Mo31819i.mo31804J();
                        interfaceC25623t0 = (InterfaceC25623t0) C3411d.m5323d(objArr, (InterfaceC21222a) objMo31795A10, Mo31819i, 48);
                        enumC15469u0 = EnumC15469u0.COLLAPSED;
                        Mo31819i.mo31810P(-1864959383);
                        zMo31809O3 = Mo31819i.mo31809O(interfaceC4289c) | Mo31819i.mo31815e(i14);
                        objMo31795A11 = Mo31819i.mo31795A();
                        if (zMo31809O3 || objMo31795A11 == obj) {
                            objMo31795A11 = new InterfaceC21222a() { // from class: com.apple.android.music.ui.modal.d0
                                @Override // p803oi.InterfaceC21222a
                                public final Object invoke() {
                                    float fMo6322q1 = 0;
                                    float f32 = f12;
                                    int iM6471a = C4292f.m6471a(f32, fMo6322q1);
                                    InterfaceC4289c interfaceC4289c2 = interfaceC4289c;
                                    if (iM6471a > 0) {
                                        fMo6322q1 = interfaceC4289c2.mo6322q1(((Number) interfaceC21222a.invoke()).intValue());
                                    }
                                    return new C4292f(interfaceC4289c2.mo6322q1(i14) + f32 + fMo6322q1);
                                }
                            };
                            Mo31819i.mo31830t(objMo31795A11);
                        }
                        InterfaceC21222a interfaceC21222a2 = (InterfaceC21222a) objMo31795A11;
                        Mo31819i.mo31804J();
                        Mo31819i.mo31810P(-1864944484);
                        zMo31809O4 = Mo31819i.mo31809O(interfaceC4289c);
                        objMo31795A12 = Mo31819i.mo31795A();
                        if (zMo31809O4 || objMo31795A12 == obj) {
                            objMo31795A12 = new C9888i(interfaceC4289c, 3, toolbarHeightInPx);
                            Mo31819i.mo31830t(objMo31795A12);
                        }
                        InterfaceC21222a expandedHeight = (InterfaceC21222a) objMo31795A12;
                        Mo31819i.mo31804J();
                        Mo31819i.mo31810P(-1864940342);
                        zMo31813c2 = Mo31819i.mo31813c(zBooleanValue);
                        objMo31795A13 = Mo31819i.mo31795A();
                        if (zMo31813c2 || objMo31795A13 == obj) {
                            objMo31795A13 = new C15425e0(zBooleanValue);
                            Mo31819i.mo31830t(objMo31795A13);
                        }
                        InterfaceC21222a interfaceC21222a3 = (InterfaceC21222a) objMo31795A13;
                        Mo31819i.mo31804J();
                        Mo31819i.mo31810P(-1864938732);
                        zMo31809O5 = Mo31819i.mo31809O(interfaceC25623t0) | Mo31819i.mo31809O(interfaceC25623t0M1089c);
                        objMo31795A14 = Mo31819i.mo31795A();
                        if (zMo31809O5 || objMo31795A14 == obj) {
                            objMo31795A14 = new C9889j(interfaceC25623t0, interfaceC25623t0M1089c);
                            Mo31819i.mo31830t(objMo31795A14);
                        }
                        Mo31819i.mo31804J();
                        C19981l.m26525g(expandedHeight, "expandedHeight");
                        Mo31819i.mo31810P(940054238);
                        f13 = ((C4292f) interfaceC21222a2.invoke()).f14580a;
                        f14 = ((C4292f) expandedHeight.invoke()).f14580a;
                        interfaceC25623t0M1095j = C0558f.m1095j(((InterfaceC21222a) objMo31795A14).invoke(), Mo31819i);
                        interfaceC25623t0M1095j2 = C0558f.m1095j(interfaceC21222a3.invoke(), Mo31819i);
                        Mo31819i.mo31810P(-406972586);
                        objMo31795A15 = Mo31819i.mo31795A();
                        if (objMo31795A15 == obj) {
                            objMo31795A15 = C0558f.m1093h(enumC15469u0);
                            Mo31819i.mo31830t(objMo31795A15);
                        }
                        interfaceC25623t1 = (InterfaceC25623t0) objMo31795A15;
                        Mo31819i.mo31804J();
                        c4292f = new C4292f(f13);
                        c4292f2 = new C4292f(f14);
                        c25597k1 = Mo31819i.f88040G;
                        i15 = c25597k1.f87964g;
                        if (i15 < c25597k1.f87965h) {
                            objM31781p = c25597k1.m31781p(i15, c25597k1.f87959b);
                        } else {
                            objM31781p = null;
                        }
                        objM31958d = C25625u.m31958d(objM31781p, c4292f, c4292f2);
                        if (objM31958d == null) {
                            objM31958d = new C25575d0(c4292f, c4292f2);
                        }
                        Mo31819i.mo31800F(-406969900, objM31958d);
                        EnumC15469u0 enumC15469u1 = (EnumC15469u0) interfaceC25623t1.getValue();
                        C2075R0 c2075r0M3509f = C2128m.m3509f(C13449BR.isSeeAllInvisible, 0, C2047D.f6662d, 2);
                        Mo31819i.mo31810P(-406965257);
                        zMo31814d = Mo31819i.mo31814d(f13) | Mo31819i.mo31814d(f14);
                        objMo31795A16 = Mo31819i.mo31795A();
                        if (zMo31814d || objMo31795A16 == obj) {
                            objMo31795A16 = new InterfaceC21233l() { // from class: com.apple.android.music.ui.modal.g0
                                @Override // p803oi.InterfaceC21233l
                                public final Object invoke(Object obj2) {
                                    C25156W rememberBottomSheetState = (C25156W) obj2;
                                    C19981l.m26525g(rememberBottomSheetState, "$this$rememberBottomSheetState");
                                    EnumC15469u0 enumC15469u2 = EnumC15469u0.COLLAPSED;
                                    int i25 = rememberBottomSheetState.f85844a;
                                    InterfaceC4289c interfaceC4289c2 = rememberBottomSheetState.f85845b;
                                    rememberBottomSheetState.m31289a(enumC15469u2, i25 - interfaceC4289c2.mo6312A1(f13));
                                    rememberBottomSheetState.m31289a(EnumC15469u0.HALF_EXPANDED, i25 - interfaceC4289c2.mo6312A1(C15458p0.f52370a));
                                    rememberBottomSheetState.m31289a(EnumC15469u0.EXPANDED, interfaceC4289c2.mo6312A1(f14));
                                    return Unit.f64582a;
                                }
                            };
                            Mo31819i.mo31830t(objMo31795A16);
                        }
                        InterfaceC21233l interfaceC21233l = (InterfaceC21233l) objMo31795A16;
                        Mo31819i.mo31804J();
                        Mo31819i.mo31810P(-406956587);
                        zMo31809O6 = Mo31819i.mo31809O(interfaceC25623t0M1095j) | Mo31819i.mo31809O(interfaceC25623t0M1095j2);
                        objMo31795A17 = Mo31819i.mo31795A();
                        if (zMo31809O6 || objMo31795A17 == obj) {
                            objMo31795A17 = new C15434h0(interfaceC25623t0M1095j, 0, interfaceC25623t0M1095j2);
                            Mo31819i.mo31830t(objMo31795A17);
                        }
                        Mo31819i.mo31804J();
                        i16 = 5;
                        c25151qM6556k = C4315j.m6556k(enumC15469u1, interfaceC21233l, c2075r0M3509f, (InterfaceC21237p) objMo31795A17, Mo31819i, 12);
                        Mo31819i.mo31810P(-406943669);
                        zMo31809O7 = Mo31819i.mo31809O(c25151qM6556k);
                        objMo31795A18 = Mo31819i.mo31795A();
                        if (zMo31809O7 || objMo31795A18 == obj) {
                            objMo31795A18 = new C15443k0(c25151qM6556k, interfaceC25623t1, null);
                            Mo31819i.mo31830t(objMo31795A18);
                        }
                        Mo31819i.mo31804J();
                        C25555V.m31754g(c25151qM6556k, (InterfaceC21237p) objMo31795A18, Mo31819i);
                        Mo31819i.mo31807M();
                        Mo31819i.mo31804J();
                        EnumC11156j enumC11156j2 = (EnumC11156j) interfaceC25623t0M1089c.getValue();
                        Mo31819i.mo31810P(-1864927956);
                        zMo31809O8 = Mo31819i.mo31809O(interfaceC25623t0M1089c) | Mo31819i.mo31809O(c25151qM6556k) | Mo31819i.mo31809O(interfaceC25623t0);
                        objMo31795A19 = Mo31819i.mo31795A();
                        if (zMo31809O8 || objMo31795A19 == obj) {
                            objMo31795A19 = new C15449m0(c25151qM6556k, interfaceC25623t0, interfaceC25623t0M1089c, null);
                            Mo31819i.mo31830t(objMo31795A19);
                        }
                        Mo31819i.mo31804J();
                        C25555V.m31754g(enumC11156j2, (InterfaceC21237p) objMo31795A19, Mo31819i);
                        interfaceC25623t0M1095j3 = C0558f.m1095j(c25151qM6556k, Mo31819i);
                        Object[] objArr2 = new Object[0];
                        Mo31819i.mo31810P(-1864905423);
                        objMo31795A20 = Mo31819i.mo31795A();
                        if (objMo31795A20 == obj) {
                            objMo31795A20 = new C1328k(i16);
                            Mo31819i.mo31830t(objMo31795A20);
                        }
                        Mo31819i.mo31804J();
                        interfaceC25623t2 = (InterfaceC25623t0) C3411d.m5323d(objArr2, (InterfaceC21222a) objMo31795A20, Mo31819i, 48);
                        Boolean boolValueOf3 = Boolean.valueOf(zIsEmptyState);
                        String str4 = (String) interfaceC25623t0M28510c.getValue();
                        Boolean boolValueOf4 = Boolean.valueOf(zIsNaN);
                        Mo31819i.mo31810P(-1864901621);
                        zMo31813c3 = Mo31819i.mo31813c(zIsEmptyState) | Mo31819i.mo31809O(interfaceC25623t0M28510c) | Mo31819i.mo31813c(zIsNaN) | Mo31819i.mo31809O(interfaceC25623t2) | Mo31819i.mo31809O(interfaceC25623t0M1095j3);
                        objMo31795A21 = Mo31819i.mo31795A();
                        if (!zMo31813c3 || objMo31795A21 == obj) {
                            z15 = zIsNaN;
                            objMo31795A21 = new C15452n0(zIsEmptyState, z15, interfaceC25623t2, interfaceC25623t0M28510c, interfaceC25623t0M1095j3, null);
                            interfaceC25623t3 = interfaceC25623t0M1095j3;
                            Mo31819i.mo31830t(objMo31795A21);
                        } else {
                            z15 = zIsNaN;
                            interfaceC25623t3 = interfaceC25623t0M1095j3;
                        }
                        Mo31819i.mo31804J();
                        C25555V.m31752e(boolValueOf3, str4, boolValueOf4, (InterfaceC21237p) objMo31795A21, Mo31819i);
                        Mo31819i.mo31810P(-1864885181);
                        zMo31813c4 = Mo31819i.mo31813c(zBooleanValue) | Mo31819i.mo31809O(interfaceC25623t3);
                        objMo31795A22 = Mo31819i.mo31795A();
                        if (zMo31813c4 || objMo31795A22 == obj) {
                            objMo31795A22 = new C15455o0(zBooleanValue, interfaceC25623t3, null);
                            Mo31819i.mo31830t(objMo31795A22);
                        }
                        Mo31819i.mo31804J();
                        C25555V.m31754g(bool, (InterfaceC21237p) objMo31795A22, Mo31819i);
                        C15409Y0 c15409y0 = new C15409Y0(c25151qM6556k, interfaceC25623t0);
                        Mo31819i.mo31804J();
                        Mo31819i.mo31810P(-84720870);
                        zMo31797C4 = Mo31819i.mo31797C(r11);
                        objMo31795A23 = Mo31819i.mo31795A();
                        if (zMo31797C4 || objMo31795A23 == obj) {
                            objMo31795A23 = new C1330m(r11, 4);
                            Mo31819i.mo31830t(objMo31795A23);
                        }
                        InterfaceC21222a interfaceC21222a4 = (InterfaceC21222a) objMo31795A23;
                        Mo31819i.m31917Y(false);
                        Mo31819i.mo31810P(-84718584);
                        zMo31809O9 = Mo31819i.mo31809O(interfaceC25623t0M1089c6);
                        objMo31795A24 = Mo31819i.mo31795A();
                        if (zMo31809O9 || objMo31795A24 == obj) {
                            objMo31795A24 = new C10876d(interfaceC25623t0M1089c6);
                            Mo31819i.mo31830t(objMo31795A24);
                        }
                        Mo31819i.m31917Y(false);
                        ?? r19 = r11;
                        C10877e c10877e = new C10877e(r17, r19, c15409y0, toolbarHeightInPx, c6427q, c6428r2, c6423n2, c6421m, f29, interfaceC21430a1, focusManager, z15, interfaceC25623t5, interfaceC25623t6, iMo28150a, interfaceC25617r0, interfaceC4052G, interfaceC25623t7, interfaceC25623t8, interfaceC25623t0M1089c7, interfaceC25623t4, i22, i21, f30);
                        ?? r20 = Mo31819i;
                        i12 = 1;
                        C6698X.m9047b(interfaceC21222a4, (InterfaceC21222a) objMo31795A24, C1853i.m3073c(104789630, true, c10877e, r20), r20, C13449BR.showDescription);
                        r12 = r19;
                        r13 = r20;
                    }
                } else {
                    r12 = r11;
                    r13 = Mo31819i;
                    i12 = 1;
                }
                i13 = 0;
                r13.m31917Y(false);
                r16 = r12;
                r15 = r13;
                if (((Boolean) interfaceC25623t4.getValue()).booleanValue()) {
                    C5852E1.m8325a(null, r13, 0, i12);
                    r16 = r12;
                    r15 = r13;
                }
            } else {
                f10 = 1.0f;
            }
            str2 = "density";
            interfaceC25623t0M1089c3 = interfaceC25623t0M1089c3;
            interfaceC25623t0M1089c5 = interfaceC25623t0M1089c5;
            z11 = false;
            f11 = 0.25f;
            c6423n = null;
            Mo31819i.m31917Y(z11);
            Mo31819i.mo31810P(620065622);
            abstractC6424n0 = (AbstractC6424n0) interfaceC25623t0M1089c4.getValue();
            bVar = AbstractC6424n0.b.f21628a;
            if (C19981l.m26521c(abstractC6424n0, bVar)) {
                str = str2;
                z12 = false;
                c6427q = null;
            } else {
                str = str2;
                z12 = false;
                c6427q = null;
            }
            Mo31819i.m31917Y(z12);
            Mo31819i.mo31810P(620077244);
            if (C19981l.m26521c((AbstractC6424n0) interfaceC25623t0M1089c4.getValue(), bVar)) {
                z13 = false;
                c6421m = null;
            } else {
                z13 = false;
                c6421m = null;
            }
            Mo31819i.m31917Y(z13);
            c10508b = (C10508b) interfaceC25623t0M1089c3.getValue();
            Mo31819i.mo31810P(620088213);
            if (c10508b == null) {
                r11 = this;
                z14 = false;
            } else {
                Mo31819i.mo31810P(-84830601);
                r10 = this;
                zMo31797C = Mo31819i.mo31797C(r10);
                objMo31795A = Mo31819i.mo31795A();
                if (zMo31797C) {
                    objMo31795A = new C1327j(r10, 3);
                    Mo31819i.mo31830t(objMo31795A);
                } else {
                    objMo31795A = new C1327j(r10, 3);
                    Mo31819i.mo31830t(objMo31795A);
                }
                z14 = false;
                Mo31819i.m31917Y(false);
                r10.m15520s1(c10508b, (InterfaceC21222a) objMo31795A, Mo31819i, (i20 << 6) & 896);
                Unit unit4 = Unit.f64582a;
                r11 = r10;
            }
            Mo31819i.m31917Y(z14);
            Mo31819i.mo31810P(620117086);
            if (((Boolean) interfaceC25623t0M1089c2.getValue()).booleanValue()) {
                Long lValueOf2 = Long.valueOf(r11.m15517A1().getPid());
                Mo31819i.mo31810P(620099407);
                zMo31797C2 = Mo31819i.mo31797C(r11);
                objMo31795A2 = Mo31819i.mo31795A();
                if (zMo31797C2) {
                    objMo31795A2 = new C0752g(r11, 5);
                    Mo31819i.mo31830t(objMo31795A2);
                } else {
                    objMo31795A2 = new C0752g(r11, 5);
                    Mo31819i.mo31830t(objMo31795A2);
                }
                Mo31819i.m31917Y(false);
                C25555V.m31750c(lValueOf2, (InterfaceC21233l) objMo31795A2, Mo31819i);
                if (r11.m15517A1().getPlaylistEditSession() == null) {
                    r12 = r11;
                    r13 = Mo31819i;
                    i12 = 1;
                } else {
                    String str5 = (String) C21844b.m28510c(r11.m15517A1().getAnthemUpdate(), Mo31819i).getValue();
                    Mo31819i.mo31810P(-84811896);
                    zMo31797C3 = Mo31819i.mo31797C(r11);
                    objMo31795A3 = Mo31819i.mo31795A();
                    if (zMo31797C3) {
                        objMo31795A3 = new C5591g0(r11, 1);
                        Mo31819i.mo31830t(objMo31795A3);
                    } else {
                        objMo31795A3 = new C5591g0(r11, 1);
                        Mo31819i.mo31830t(objMo31795A3);
                    }
                    Mo31819i.m31917Y(false);
                    C25555V.m31750c(str5, (InterfaceC21233l) objMo31795A3, Mo31819i);
                    Mo31819i.mo31810P(-84806950);
                    objMo31795A4 = Mo31819i.mo31795A();
                    if (objMo31795A4 == obj) {
                        objMo31795A4 = new C25506A0(0);
                        Mo31819i.mo31830t(objMo31795A4);
                    }
                    toolbarHeightInPx = (InterfaceC25617r0) objMo31795A4;
                    objM3855d = C2448C.m3855d(-84796838, Mo31819i, false);
                    if (objM3855d == obj) {
                        objM3855d = new C25506A0(0);
                        Mo31819i.mo31830t(objM3855d);
                    }
                    interfaceC25617r0 = (InterfaceC25617r0) objM3855d;
                    Mo31819i.m31917Y(false);
                    InterfaceC25623t0 interfaceC25623t0M1089c8 = C0558f.m1089c(r11.m15517A1().getNumOfItemsInSession(), Mo31819i);
                    C25519E1 c25519e3 = C5068n.f17224c;
                    float f210 = ((C9927l) Mo31819i.mo31835y(c25519e3)).f36387s;
                    float f32 = ((C9927l) Mo31819i.mo31835y(c25519e3)).f36391w;
                    InterfaceC21430a1 interfaceC21430a2 = (InterfaceC21430a1) Mo31819i.mo31835y(C21471o0.f69659p);
                    focusManager = (InterfaceC6251o) Mo31819i.mo31835y(C21471o0.f69652i);
                    int iIntValue2 = ((Number) interfaceC25623t0M1089c8.getValue()).intValue();
                    playlistEditSession = r11.m15517A1().getPlaylistEditSession();
                    if (playlistEditSession != null) {
                        boolValueOf = Boolean.valueOf(playlistEditSession.mo3664B());
                    } else {
                        boolValueOf = null;
                    }
                    playlistEditSession2 = r11.m15517A1().getPlaylistEditSession();
                    if (playlistEditSession2 != null) {
                        boolValueOf2 = Boolean.valueOf(playlistEditSession2.mo3691p());
                    } else {
                        boolValueOf2 = null;
                    }
                    C6423n c6423n3 = c6423n;
                    Mo31819i.mo31810P(-84770960);
                    zMo31815e = Mo31819i.mo31815e(iIntValue2) | Mo31819i.mo31809O(boolValueOf) | Mo31819i.mo31809O(boolValueOf2);
                    objMo31795A5 = Mo31819i.mo31795A();
                    if (zMo31815e) {
                        objMo31795A5 = C0558f.m1093h(Boolean.valueOf(r11.m15517A1().hideUndoRedoButtons()));
                        Mo31819i.mo31830t(objMo31795A5);
                    } else {
                        objMo31795A5 = C0558f.m1093h(Boolean.valueOf(r11.m15517A1().hideUndoRedoButtons()));
                        Mo31819i.mo31830t(objMo31795A5);
                    }
                    InterfaceC25623t0 interfaceC25623t9 = (InterfaceC25623t0) objMo31795A5;
                    Mo31819i.m31917Y(false);
                    EnumC11156j enumC11156j3 = (EnumC11156j) interfaceC25623t0M1089c5.getValue();
                    Mo31819i.mo31810P(-84762583);
                    zMo31809O = Mo31819i.mo31809O(enumC11156j3);
                    objMo31795A6 = Mo31819i.mo31795A();
                    if (zMo31809O) {
                        objMo31795A6 = C0558f.m1093h(Boolean.valueOf(C6398a0.m8657d((EnumC11156j) interfaceC25623t0M1089c5.getValue())));
                        Mo31819i.mo31830t(objMo31795A6);
                    } else {
                        objMo31795A6 = C0558f.m1093h(Boolean.valueOf(C6398a0.m8657d((EnumC11156j) interfaceC25623t0M1089c5.getValue())));
                        Mo31819i.mo31830t(objMo31795A6);
                    }
                    InterfaceC25623t0 interfaceC25623t10 = (InterfaceC25623t0) objMo31795A6;
                    Mo31819i.m31917Y(false);
                    InterfaceC25623t0 interfaceC25623t0M15513B2 = m15513B1(Mo31819i);
                    c4390wM1666g = C0953M.m1666g(r11);
                    C4386s c4386sM14349u2 = c4390wM1666g.f14923b.f17108f.m14349u();
                    Mo31819i.mo31810P(-84751809);
                    zMo31809O2 = Mo31819i.mo31809O(c4386sM14349u2);
                    Object objMo31795A36 = Mo31819i.mo31795A();
                    r14 = objMo31795A36;
                    if (zMo31809O2) {
                        M7306e = c4390wM1666g.f14923b.m7306e(R.id.action_new_playlist);
                        Mo31819i.mo31830t(M7306e);
                        r14 = M7306e;
                    } else {
                        M7306e = c4390wM1666g.f14923b.m7306e(R.id.action_new_playlist);
                        Mo31819i.mo31830t(M7306e);
                        r14 = M7306e;
                    }
                    ?? r110 = r14;
                    Mo31819i.m31917Y(false);
                    viewModelStoreOwner = (InterfaceC9169g0) r110;
                    Boolean bool2 = (Boolean) interfaceC25623t0M15513B2.getValue();
                    zBooleanValue = bool2.booleanValue();
                    Mo31819i.mo31810P(-84725093);
                    objMo31795A7 = Mo31819i.mo31795A();
                    if (objMo31795A7 == obj) {
                        objMo31795A7 = new C1329l(interfaceC25617r0, 5);
                        Mo31819i.mo31830t(objMo31795A7);
                    }
                    interfaceC21222a = (InterfaceC21222a) objMo31795A7;
                    Mo31819i.m31917Y(false);
                    float f33 = C15458p0.f52370a;
                    C19981l.m26525g(viewModelStoreOwner, "viewModelStoreOwner");
                    C19981l.m26525g(toolbarHeightInPx, "toolbarHeightInPx");
                    C19981l.m26525g(focusManager, "focusManager");
                    Mo31819i.mo31810P(-1693707757);
                    interfaceC4289c = (InterfaceC4289c) Mo31819i.mo31835y(C21471o0.f69651h);
                    if (viewModelStoreOwner instanceof InterfaceC9183q) {
                        defaultViewModelCreationExtras = ((InterfaceC9183q) viewModelStoreOwner).getDefaultViewModelCreationExtras();
                    } else {
                        defaultViewModelCreationExtras = AbstractC23015a.a.f76903b;
                    }
                    ?? r111 = (PlaylistEditViewModel) C23265b.m29556a(C19965G.f64588a.mo26494b(PlaylistEditViewModel.class), viewModelStoreOwner, defaultViewModelCreationExtras, Mo31819i);
                    zIsEmptyState = r111.isEmptyState(Mo31819i, 0);
                    zIsAnthemEnabled = r111.isAnthemEnabled();
                    interfaceC25623t0M1089c = C0558f.m1089c(r111.getEditState(), Mo31819i);
                    interfaceC25623t0M28510c = C21844b.m28510c(r111.getAnthemUpdate(), Mo31819i);
                    Unit unit5 = Unit.f64582a;
                    Mo31819i.mo31810P(-1864985151);
                    zMo31813c = Mo31819i.mo31813c(zBooleanValue) | Mo31819i.mo31797C(focusManager);
                    objMo31795A8 = Mo31819i.mo31795A();
                    if (zMo31813c) {
                        objMo31795A8 = new C15446l0(zBooleanValue, focusManager, null);
                        Mo31819i.mo31830t(objMo31795A8);
                    } else {
                        objMo31795A8 = new C15446l0(zBooleanValue, focusManager, null);
                        Mo31819i.mo31830t(objMo31795A8);
                    }
                    Mo31819i.mo31804J();
                    C25555V.m31754g(unit5, (InterfaceC21237p) objMo31795A8, Mo31819i);
                    Mo31819i.mo31810P(-1864976784);
                    objMo31795A9 = Mo31819i.mo31795A();
                    if (objMo31795A9 == obj) {
                        if (zIsAnthemEnabled) {
                            f15 = 0;
                        } else {
                            f15 = 0;
                        }
                        C4292f c4292f4 = new C4292f(f15);
                        Mo31819i.mo31830t(c4292f4);
                        objMo31795A9 = c4292f4;
                    }
                    f12 = ((C4292f) objMo31795A9).f14580a;
                    Mo31819i.mo31804J();
                    WeakHashMap<View, C5640w1> weakHashMap2 = C5640w1.f19107x;
                    i14 = C5640w1.a.m8242c(Mo31819i).f19112e.m8174e().f67329d;
                    Object[] objArr3 = new Object[0];
                    Mo31819i.mo31810P(-1864964207);
                    objMo31795A10 = Mo31819i.mo31795A();
                    if (objMo31795A10 == obj) {
                        objMo31795A10 = new C5769F(3);
                        Mo31819i.mo31830t(objMo31795A10);
                    }
                    Mo31819i.mo31804J();
                    interfaceC25623t0 = (InterfaceC25623t0) C3411d.m5323d(objArr3, (InterfaceC21222a) objMo31795A10, Mo31819i, 48);
                    enumC15469u0 = EnumC15469u0.COLLAPSED;
                    Mo31819i.mo31810P(-1864959383);
                    zMo31809O3 = Mo31819i.mo31809O(interfaceC4289c) | Mo31819i.mo31815e(i14);
                    objMo31795A11 = Mo31819i.mo31795A();
                    if (zMo31809O3) {
                        objMo31795A11 = new InterfaceC21222a() { // from class: com.apple.android.music.ui.modal.d0
                            @Override // p803oi.InterfaceC21222a
                            public final Object invoke() {
                                float fMo6322q1 = 0;
                                float f34 = f12;
                                int iM6471a = C4292f.m6471a(f34, fMo6322q1);
                                InterfaceC4289c interfaceC4289c2 = interfaceC4289c;
                                if (iM6471a > 0) {
                                    fMo6322q1 = interfaceC4289c2.mo6322q1(((Number) interfaceC21222a.invoke()).intValue());
                                }
                                return new C4292f(interfaceC4289c2.mo6322q1(i14) + f34 + fMo6322q1);
                            }
                        };
                        Mo31819i.mo31830t(objMo31795A11);
                    } else {
                        objMo31795A11 = new InterfaceC21222a() { // from class: com.apple.android.music.ui.modal.d0
                            @Override // p803oi.InterfaceC21222a
                            public final Object invoke() {
                                float fMo6322q1 = 0;
                                float f34 = f12;
                                int iM6471a = C4292f.m6471a(f34, fMo6322q1);
                                InterfaceC4289c interfaceC4289c2 = interfaceC4289c;
                                if (iM6471a > 0) {
                                    fMo6322q1 = interfaceC4289c2.mo6322q1(((Number) interfaceC21222a.invoke()).intValue());
                                }
                                return new C4292f(interfaceC4289c2.mo6322q1(i14) + f34 + fMo6322q1);
                            }
                        };
                        Mo31819i.mo31830t(objMo31795A11);
                    }
                    InterfaceC21222a interfaceC21222a5 = (InterfaceC21222a) objMo31795A11;
                    Mo31819i.mo31804J();
                    Mo31819i.mo31810P(-1864944484);
                    zMo31809O4 = Mo31819i.mo31809O(interfaceC4289c);
                    objMo31795A12 = Mo31819i.mo31795A();
                    if (zMo31809O4) {
                        objMo31795A12 = new C9888i(interfaceC4289c, 3, toolbarHeightInPx);
                        Mo31819i.mo31830t(objMo31795A12);
                    } else {
                        objMo31795A12 = new C9888i(interfaceC4289c, 3, toolbarHeightInPx);
                        Mo31819i.mo31830t(objMo31795A12);
                    }
                    InterfaceC21222a expandedHeight2 = (InterfaceC21222a) objMo31795A12;
                    Mo31819i.mo31804J();
                    Mo31819i.mo31810P(-1864940342);
                    zMo31813c2 = Mo31819i.mo31813c(zBooleanValue);
                    objMo31795A13 = Mo31819i.mo31795A();
                    if (zMo31813c2) {
                        objMo31795A13 = new C15425e0(zBooleanValue);
                        Mo31819i.mo31830t(objMo31795A13);
                    } else {
                        objMo31795A13 = new C15425e0(zBooleanValue);
                        Mo31819i.mo31830t(objMo31795A13);
                    }
                    InterfaceC21222a interfaceC21222a6 = (InterfaceC21222a) objMo31795A13;
                    Mo31819i.mo31804J();
                    Mo31819i.mo31810P(-1864938732);
                    zMo31809O5 = Mo31819i.mo31809O(interfaceC25623t0) | Mo31819i.mo31809O(interfaceC25623t0M1089c);
                    objMo31795A14 = Mo31819i.mo31795A();
                    if (zMo31809O5) {
                        objMo31795A14 = new C9889j(interfaceC25623t0, interfaceC25623t0M1089c);
                        Mo31819i.mo31830t(objMo31795A14);
                    } else {
                        objMo31795A14 = new C9889j(interfaceC25623t0, interfaceC25623t0M1089c);
                        Mo31819i.mo31830t(objMo31795A14);
                    }
                    Mo31819i.mo31804J();
                    C19981l.m26525g(expandedHeight2, "expandedHeight");
                    Mo31819i.mo31810P(940054238);
                    f13 = ((C4292f) interfaceC21222a5.invoke()).f14580a;
                    f14 = ((C4292f) expandedHeight2.invoke()).f14580a;
                    interfaceC25623t0M1095j = C0558f.m1095j(((InterfaceC21222a) objMo31795A14).invoke(), Mo31819i);
                    interfaceC25623t0M1095j2 = C0558f.m1095j(interfaceC21222a6.invoke(), Mo31819i);
                    Mo31819i.mo31810P(-406972586);
                    objMo31795A15 = Mo31819i.mo31795A();
                    if (objMo31795A15 == obj) {
                        objMo31795A15 = C0558f.m1093h(enumC15469u0);
                        Mo31819i.mo31830t(objMo31795A15);
                    }
                    interfaceC25623t1 = (InterfaceC25623t0) objMo31795A15;
                    Mo31819i.mo31804J();
                    c4292f = new C4292f(f13);
                    c4292f2 = new C4292f(f14);
                    c25597k1 = Mo31819i.f88040G;
                    i15 = c25597k1.f87964g;
                    if (i15 < c25597k1.f87965h) {
                        objM31781p = c25597k1.m31781p(i15, c25597k1.f87959b);
                    } else {
                        objM31781p = null;
                    }
                    objM31958d = C25625u.m31958d(objM31781p, c4292f, c4292f2);
                    if (objM31958d == null) {
                        objM31958d = new C25575d0(c4292f, c4292f2);
                    }
                    Mo31819i.mo31800F(-406969900, objM31958d);
                    EnumC15469u0 enumC15469u2 = (EnumC15469u0) interfaceC25623t1.getValue();
                    C2075R0 c2075r0M3509f2 = C2128m.m3509f(C13449BR.isSeeAllInvisible, 0, C2047D.f6662d, 2);
                    Mo31819i.mo31810P(-406965257);
                    zMo31814d = Mo31819i.mo31814d(f13) | Mo31819i.mo31814d(f14);
                    objMo31795A16 = Mo31819i.mo31795A();
                    if (zMo31814d) {
                        objMo31795A16 = new InterfaceC21233l() { // from class: com.apple.android.music.ui.modal.g0
                            @Override // p803oi.InterfaceC21233l
                            public final Object invoke(Object obj2) {
                                C25156W rememberBottomSheetState = (C25156W) obj2;
                                C19981l.m26525g(rememberBottomSheetState, "$this$rememberBottomSheetState");
                                EnumC15469u0 enumC15469u3 = EnumC15469u0.COLLAPSED;
                                int i25 = rememberBottomSheetState.f85844a;
                                InterfaceC4289c interfaceC4289c2 = rememberBottomSheetState.f85845b;
                                rememberBottomSheetState.m31289a(enumC15469u3, i25 - interfaceC4289c2.mo6312A1(f13));
                                rememberBottomSheetState.m31289a(EnumC15469u0.HALF_EXPANDED, i25 - interfaceC4289c2.mo6312A1(C15458p0.f52370a));
                                rememberBottomSheetState.m31289a(EnumC15469u0.EXPANDED, interfaceC4289c2.mo6312A1(f14));
                                return Unit.f64582a;
                            }
                        };
                        Mo31819i.mo31830t(objMo31795A16);
                    } else {
                        objMo31795A16 = new InterfaceC21233l() { // from class: com.apple.android.music.ui.modal.g0
                            @Override // p803oi.InterfaceC21233l
                            public final Object invoke(Object obj2) {
                                C25156W rememberBottomSheetState = (C25156W) obj2;
                                C19981l.m26525g(rememberBottomSheetState, "$this$rememberBottomSheetState");
                                EnumC15469u0 enumC15469u3 = EnumC15469u0.COLLAPSED;
                                int i25 = rememberBottomSheetState.f85844a;
                                InterfaceC4289c interfaceC4289c2 = rememberBottomSheetState.f85845b;
                                rememberBottomSheetState.m31289a(enumC15469u3, i25 - interfaceC4289c2.mo6312A1(f13));
                                rememberBottomSheetState.m31289a(EnumC15469u0.HALF_EXPANDED, i25 - interfaceC4289c2.mo6312A1(C15458p0.f52370a));
                                rememberBottomSheetState.m31289a(EnumC15469u0.EXPANDED, interfaceC4289c2.mo6312A1(f14));
                                return Unit.f64582a;
                            }
                        };
                        Mo31819i.mo31830t(objMo31795A16);
                    }
                    InterfaceC21233l interfaceC21233l2 = (InterfaceC21233l) objMo31795A16;
                    Mo31819i.mo31804J();
                    Mo31819i.mo31810P(-406956587);
                    zMo31809O6 = Mo31819i.mo31809O(interfaceC25623t0M1095j) | Mo31819i.mo31809O(interfaceC25623t0M1095j2);
                    objMo31795A17 = Mo31819i.mo31795A();
                    if (zMo31809O6) {
                        objMo31795A17 = new C15434h0(interfaceC25623t0M1095j, 0, interfaceC25623t0M1095j2);
                        Mo31819i.mo31830t(objMo31795A17);
                    } else {
                        objMo31795A17 = new C15434h0(interfaceC25623t0M1095j, 0, interfaceC25623t0M1095j2);
                        Mo31819i.mo31830t(objMo31795A17);
                    }
                    Mo31819i.mo31804J();
                    i16 = 5;
                    c25151qM6556k = C4315j.m6556k(enumC15469u2, interfaceC21233l2, c2075r0M3509f2, (InterfaceC21237p) objMo31795A17, Mo31819i, 12);
                    Mo31819i.mo31810P(-406943669);
                    zMo31809O7 = Mo31819i.mo31809O(c25151qM6556k);
                    objMo31795A18 = Mo31819i.mo31795A();
                    if (zMo31809O7) {
                        objMo31795A18 = new C15443k0(c25151qM6556k, interfaceC25623t1, null);
                        Mo31819i.mo31830t(objMo31795A18);
                    } else {
                        objMo31795A18 = new C15443k0(c25151qM6556k, interfaceC25623t1, null);
                        Mo31819i.mo31830t(objMo31795A18);
                    }
                    Mo31819i.mo31804J();
                    C25555V.m31754g(c25151qM6556k, (InterfaceC21237p) objMo31795A18, Mo31819i);
                    Mo31819i.mo31807M();
                    Mo31819i.mo31804J();
                    EnumC11156j enumC11156j4 = (EnumC11156j) interfaceC25623t0M1089c.getValue();
                    Mo31819i.mo31810P(-1864927956);
                    zMo31809O8 = Mo31819i.mo31809O(interfaceC25623t0M1089c) | Mo31819i.mo31809O(c25151qM6556k) | Mo31819i.mo31809O(interfaceC25623t0);
                    objMo31795A19 = Mo31819i.mo31795A();
                    if (zMo31809O8) {
                        objMo31795A19 = new C15449m0(c25151qM6556k, interfaceC25623t0, interfaceC25623t0M1089c, null);
                        Mo31819i.mo31830t(objMo31795A19);
                    } else {
                        objMo31795A19 = new C15449m0(c25151qM6556k, interfaceC25623t0, interfaceC25623t0M1089c, null);
                        Mo31819i.mo31830t(objMo31795A19);
                    }
                    Mo31819i.mo31804J();
                    C25555V.m31754g(enumC11156j4, (InterfaceC21237p) objMo31795A19, Mo31819i);
                    interfaceC25623t0M1095j3 = C0558f.m1095j(c25151qM6556k, Mo31819i);
                    Object[] objArr4 = new Object[0];
                    Mo31819i.mo31810P(-1864905423);
                    objMo31795A20 = Mo31819i.mo31795A();
                    if (objMo31795A20 == obj) {
                        objMo31795A20 = new C1328k(i16);
                        Mo31819i.mo31830t(objMo31795A20);
                    }
                    Mo31819i.mo31804J();
                    interfaceC25623t2 = (InterfaceC25623t0) C3411d.m5323d(objArr4, (InterfaceC21222a) objMo31795A20, Mo31819i, 48);
                    Boolean boolValueOf5 = Boolean.valueOf(zIsEmptyState);
                    String str6 = (String) interfaceC25623t0M28510c.getValue();
                    Boolean boolValueOf6 = Boolean.valueOf(zIsNaN);
                    Mo31819i.mo31810P(-1864901621);
                    zMo31813c3 = Mo31819i.mo31813c(zIsEmptyState) | Mo31819i.mo31809O(interfaceC25623t0M28510c) | Mo31819i.mo31813c(zIsNaN) | Mo31819i.mo31809O(interfaceC25623t2) | Mo31819i.mo31809O(interfaceC25623t0M1095j3);
                    objMo31795A21 = Mo31819i.mo31795A();
                    if (zMo31813c3) {
                        z15 = zIsNaN;
                        objMo31795A21 = new C15452n0(zIsEmptyState, z15, interfaceC25623t2, interfaceC25623t0M28510c, interfaceC25623t0M1095j3, null);
                        interfaceC25623t3 = interfaceC25623t0M1095j3;
                        Mo31819i.mo31830t(objMo31795A21);
                    } else {
                        z15 = zIsNaN;
                        objMo31795A21 = new C15452n0(zIsEmptyState, z15, interfaceC25623t2, interfaceC25623t0M28510c, interfaceC25623t0M1095j3, null);
                        interfaceC25623t3 = interfaceC25623t0M1095j3;
                        Mo31819i.mo31830t(objMo31795A21);
                    }
                    Mo31819i.mo31804J();
                    C25555V.m31752e(boolValueOf5, str6, boolValueOf6, (InterfaceC21237p) objMo31795A21, Mo31819i);
                    Mo31819i.mo31810P(-1864885181);
                    zMo31813c4 = Mo31819i.mo31813c(zBooleanValue) | Mo31819i.mo31809O(interfaceC25623t3);
                    objMo31795A22 = Mo31819i.mo31795A();
                    if (zMo31813c4) {
                        objMo31795A22 = new C15455o0(zBooleanValue, interfaceC25623t3, null);
                        Mo31819i.mo31830t(objMo31795A22);
                    } else {
                        objMo31795A22 = new C15455o0(zBooleanValue, interfaceC25623t3, null);
                        Mo31819i.mo31830t(objMo31795A22);
                    }
                    Mo31819i.mo31804J();
                    C25555V.m31754g(bool2, (InterfaceC21237p) objMo31795A22, Mo31819i);
                    C15409Y0 c15409y1 = new C15409Y0(c25151qM6556k, interfaceC25623t0);
                    Mo31819i.mo31804J();
                    Mo31819i.mo31810P(-84720870);
                    zMo31797C4 = Mo31819i.mo31797C(r11);
                    objMo31795A23 = Mo31819i.mo31795A();
                    if (zMo31797C4) {
                        objMo31795A23 = new C1330m(r11, 4);
                        Mo31819i.mo31830t(objMo31795A23);
                    } else {
                        objMo31795A23 = new C1330m(r11, 4);
                        Mo31819i.mo31830t(objMo31795A23);
                    }
                    InterfaceC21222a interfaceC21222a7 = (InterfaceC21222a) objMo31795A23;
                    Mo31819i.m31917Y(false);
                    Mo31819i.mo31810P(-84718584);
                    zMo31809O9 = Mo31819i.mo31809O(interfaceC25623t0M1089c6);
                    objMo31795A24 = Mo31819i.mo31795A();
                    if (zMo31809O9) {
                        objMo31795A24 = new C10876d(interfaceC25623t0M1089c6);
                        Mo31819i.mo31830t(objMo31795A24);
                    } else {
                        objMo31795A24 = new C10876d(interfaceC25623t0M1089c6);
                        Mo31819i.mo31830t(objMo31795A24);
                    }
                    Mo31819i.m31917Y(false);
                    ?? r112 = r11;
                    C10877e c10877e2 = new C10877e(r110, r112, c15409y1, toolbarHeightInPx, c6427q, c6428r2, c6423n3, c6421m, f210, interfaceC21430a2, focusManager, z15, interfaceC25623t5, interfaceC25623t6, iMo28150a, interfaceC25617r0, interfaceC4052G, interfaceC25623t9, interfaceC25623t10, interfaceC25623t0M1089c8, interfaceC25623t4, i22, i21, f32);
                    ?? r21 = Mo31819i;
                    i12 = 1;
                    C6698X.m9047b(interfaceC21222a7, (InterfaceC21222a) objMo31795A24, C1853i.m3073c(104789630, true, c10877e2, r21), r21, C13449BR.showDescription);
                    r12 = r112;
                    r13 = r21;
                }
            } else {
                r12 = r11;
                r13 = Mo31819i;
                i12 = 1;
            }
            i13 = 0;
            r13.m31917Y(false);
            r16 = r12;
            r15 = r13;
            if (((Boolean) interfaceC25623t4.getValue()).booleanValue()) {
                C5852E1.m8325a(null, r13, 0, i12);
                r16 = r12;
                r15 = r13;
            }
        }
        C25550S0 c25550s0M31919a0 = r15.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C10941V0(i10, i13, r16);
        }
    }

    /* JADX INFO: renamed from: v1 */
    public final void m15523v1(InterfaceC21233l<? super String, Unit> interfaceC21233l, int i10, InterfaceC25604n interfaceC25604n, int i11) {
        InterfaceC21233l<? super String, Unit> interfaceC21233l2;
        int i12;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1620170861);
        int i13 = (c25613qMo31819i.mo31797C(interfaceC21233l) ? 4 : 2) | i11 | (c25613qMo31819i.mo31815e(i10) ? 32 : 16) | (c25613qMo31819i.mo31797C(this) ? 256 : 128);
        if ((i13 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            interfaceC21233l2 = interfaceC21233l;
            i12 = i10;
        } else {
            final InterfaceC25623t0 interfaceC25623t0M1089c = C0558f.m1089c(m15517A1().getRationaleState(), c25613qMo31819i);
            final InterfaceC25623t0 interfaceC25623t0M1089c2 = C0558f.m1089c(m15517A1().getEditState(), c25613qMo31819i);
            InterfaceC25623t0 interfaceC25623t0M1089c3 = C0558f.m1089c(m15517A1().getMotionEnabled(), c25613qMo31819i);
            InterfaceC25623t0 interfaceC25623t0M1089c4 = C0558f.m1089c(m15517A1().getSafetyMessage(), c25613qMo31819i);
            c25613qMo31819i.mo31810P(-1773325364);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = C0558f.m1091f(new InterfaceC21222a() { // from class: com.apple.android.music.collection.mediaapi.fragment.S0
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        String str;
                        HashMap<String, String> map = PlaylistEditFragment.f40032e;
                        InterfaceC25623t0 interfaceC25623t0 = interfaceC25623t0M1089c2;
                        return Boolean.valueOf(((((EnumC11156j) interfaceC25623t0.getValue()) != EnumC11156j.LOADED && ((EnumC11156j) interfaceC25623t0.getValue()) != EnumC11156j.REFINING && ((EnumC11156j) interfaceC25623t0.getValue()) != EnumC11156j.IDLE) || (str = (String) interfaceC25623t0M1089c.getValue()) == null || str.length() == 0) ? false : true);
                    }
                });
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            final InterfaceC25516D1 interfaceC25516D1 = (InterfaceC25516D1) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            C3241b c3241b = (C3241b) interfaceC25623t0M1089c4.getValue();
            c25613qMo31819i.mo31810P(-1773314827);
            boolean zMo31809O = c25613qMo31819i.mo31809O(c3241b);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31809O || objMo31795A2 == c26305a) {
                objMo31795A2 = C0558f.m1091f(new C6173x1(interfaceC25623t0M1089c4, 1));
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            final InterfaceC25516D1 interfaceC25516D2 = (InterfaceC25516D1) objMo31795A2;
            Object objM3855d = C2448C.m3855d(-1773311183, c25613qMo31819i, false);
            if (objM3855d == c26305a) {
                objM3855d = C0558f.m1091f(new InterfaceC21222a() { // from class: com.apple.android.music.collection.mediaapi.fragment.T0
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        HashMap<String, String> map = PlaylistEditFragment.f40032e;
                        return Boolean.valueOf(((Boolean) interfaceC25516D1.getValue()).booleanValue() || ((Boolean) interfaceC25516D2.getValue()).booleanValue());
                    }
                });
                c25613qMo31819i.mo31830t(objM3855d);
            }
            c25613qMo31819i.m31917Y(false);
            interfaceC21233l2 = interfaceC21233l;
            i12 = i10;
            C24323C.m30534c(C1853i.m3073c(1561452090, true, new C10880h(interfaceC25516D1, interfaceC25623t0M1089c, interfaceC25516D2, interfaceC25623t0M1089c3), c25613qMo31819i), i12, interfaceC21233l2, C1853i.m3073c(768349309, true, new C10881i(interfaceC25623t0M1089c4, interfaceC25516D1), c25613qMo31819i), null, ((Boolean) ((InterfaceC25516D1) objM3855d).getValue()).booleanValue(), c25613qMo31819i, (i13 & 112) | 3078 | ((i13 << 6) & 896));
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C9649X(this, interfaceC21233l2, i12, i11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:60:0x00fd  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: w1 */
    public final void m15524w1(final boolean z10, final InterfaceC21233l interfaceC21233l, final InterfaceC4052G interfaceC4052G, final boolean z11, final boolean z12, final int i10, final InterfaceC21233l interfaceC21233l2, final InterfaceC21233l interfaceC21233l3, final InterfaceC21233l interfaceC21233l4, final InterfaceC21222a interfaceC21222a, InterfaceC25604n interfaceC25604n, final int i11) {
        Object obj;
        final InterfaceC25623t0 interfaceC25623t0;
        boolean z13;
        Object obj2;
        InterfaceC25604n.a.C26305a c26305a;
        C25613q c25613q;
        ArrayList arrayList;
        final InterfaceC21430a1 interfaceC21430a1;
        boolean z14;
        InterfaceC2854a playlistEditSession;
        boolean z15;
        C25613q c25613q2;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-440690157);
        int i12 = i11 | (c25613qMo31819i.mo31813c(z10) ? 4 : 2) | (c25613qMo31819i.mo31797C(interfaceC4052G) ? 256 : 128) | (c25613qMo31819i.mo31813c(z11) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31813c(z12) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ) | (c25613qMo31819i.mo31815e(i10) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c25613qMo31819i.mo31797C(interfaceC21233l3) ? 67108864 : 33554432);
        int i13 = (c25613qMo31819i.mo31797C(interfaceC21222a) ? (char) 4 : (char) 2) | (c25613qMo31819i.mo31797C(this) ? ' ' : (char) 16);
        if ((i12 & 306783379) == 306783378 && ((i13 == true ? 1 : 0) & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q2 = c25613qMo31819i;
        } else {
            InterfaceC25604n.a.C26305a c26305a2 = InterfaceC25604n.a.f87992a;
            InterfaceC25623t0 interfaceC25623t0M15513B1 = m15513B1(c25613qMo31819i);
            InterfaceC21430a1 interfaceC21430a2 = (InterfaceC21430a1) c25613qMo31819i.mo31835y(C21471o0.f69659p);
            InterfaceC25623t0 interfaceC25623t0M1089c = C0558f.m1089c(m15517A1().getTitleToShow(), c25613qMo31819i);
            if (z10) {
                C25613q c25613q3 = c25613qMo31819i;
                c25613q3.mo31810P(1875109204);
                InterfaceC25623t0 interfaceC25623t0M1089c2 = C0558f.m1089c(m15517A1().getNumTrackSelectedForDeletion(), c25613q3);
                ArrayList arrayList2 = new ArrayList();
                final boolean z16 = ((Number) interfaceC25623t0M1089c2.getValue()).intValue() < i10;
                c25613q3.mo31810P(476143288);
                boolean zMo31813c = ((i12 & 234881024) == 67108864) | c25613q3.mo31813c(z16) | c25613q3.mo31797C(this);
                Object objMo31795A = c25613q3.mo31795A();
                Object obj3 = objMo31795A;
                if (zMo31813c || objMo31795A == c26305a2) {
                    InterfaceC21233l interfaceC21233l5 = new InterfaceC21233l() { // from class: com.apple.android.music.collection.mediaapi.fragment.Q0
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj4) {
                            ((Boolean) obj4).booleanValue();
                            HashMap<String, String> map = PlaylistEditFragment.f40032e;
                            interfaceC21233l3.invoke(z16 ? EnumC21868l.SELECT_ALL : EnumC21868l.DESELECT_ALL);
                            this.m15518D1();
                            return Unit.f64582a;
                        }
                    };
                    c25613q3.mo31830t(interfaceC21233l5);
                    obj3 = interfaceC21233l5;
                }
                InterfaceC21233l interfaceC21233l6 = (InterfaceC21233l) obj3;
                c25613q3.m31917Y(false);
                c25613q3.mo31810P(1722800718);
                C15406X c15406x = new C15406X(Integer.valueOf(R.drawable.actionsheet_selectall), null, null, null, ((C9916a) c25613q3.mo31835y(C5068n.f17225d)).f36216z, C15375H.f52059g, 0.0f, null, null, false, null, null, null, 1048526);
                C15419c0 c15419c0M19255a = C15414a1.m19255a(z16 ? R.string.playlist_edit_select_all : R.string.playlist_edit_deselect_all, c25613q3, 0);
                c25613q3.mo31810P(583972754);
                boolean zMo31809O = c25613q3.mo31809O(interfaceC21233l6) | c25613q3.mo31813c(z16);
                Object objMo31795A2 = c25613q3.mo31795A();
                Object obj4 = objMo31795A2;
                if (zMo31809O || objMo31795A2 == c26305a2) {
                    C9878c c9878c = new C9878c(1, interfaceC21233l6, z16);
                    c25613q3.mo31830t(c9878c);
                    obj4 = c9878c;
                }
                c25613q3.m31917Y(false);
                C15410Z c15410z = new C15410Z("multiselect", c15406x, c15419c0M19255a, (InterfaceC21222a) obj4, 0);
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(c15410z);
                C15390O0 c15390o0 = new C15390O0(arrayList3, (C15477y0) null, (InterfaceC4280i) null, (C15417b1) null, 30);
                c25613q3.m31917Y(false);
                arrayList2.add(C1853i.m3073c(-1274061927, true, new C11022s1(this, c15390o0), c25613q3));
                arrayList2.add(C1853i.m3073c(1551229122, true, new C11034w1(this, interfaceC25623t0M1089c2, interfaceC4052G, interfaceC21233l), c25613q3));
                c25613q3.mo31810P(476208285);
                Object objMo31795A3 = c25613q3.mo31795A();
                if (objMo31795A3 == c26305a2) {
                    c25613q3.mo31830t(arrayList2);
                    obj = arrayList2;
                } else {
                    obj = objMo31795A3;
                }
                List list = (List) obj;
                c25613q3.m31917Y(false);
                C1852h c1852hM3073c = C1853i.m3073c(77510792, true, new C11001l1(this, interfaceC25623t0M1089c2), c25613q3);
                c25613q3.mo31810P(476211485);
                boolean zMo31797C = c25613q3.mo31797C(this);
                Object objMo31795A4 = c25613q3.mo31795A();
                Object obj5 = objMo31795A4;
                if (zMo31797C || objMo31795A4 == c26305a2) {
                    C0729z0 c0729z0 = new C0729z0(this, 2, interfaceC21233l);
                    c25613q3.mo31830t(c0729z0);
                    obj5 = c0729z0;
                }
                InterfaceC21222a interfaceC21222a2 = (InterfaceC21222a) obj5;
                Object objM3855d = C2448C.m3855d(476210184, c25613q3, false);
                Object obj6 = objM3855d;
                if (objM3855d == c26305a2) {
                    C2993a0 c2993a0 = new C2993a0(6);
                    c25613q3.mo31830t(c2993a0);
                    obj6 = c2993a0;
                }
                c25613q3.m31917Y(false);
                C5850E.m8323a(c1852hM3073c, list, false, interfaceC21222a2, (InterfaceC21233l) obj6, c25613q3, 24582, 4);
                c25613q3.m31917Y(false);
                c25613q2 = c25613q3;
            } else {
                c25613qMo31819i.mo31810P(1871939578);
                ArrayList arrayList4 = new ArrayList();
                c25613qMo31819i.mo31810P(476030319);
                if (z11 || z12) {
                    interfaceC25623t0 = interfaceC25623t0M15513B1;
                    Unit unit = Unit.f64582a;
                } else {
                    InterfaceC2854a playlistEditSession2 = m15517A1().getPlaylistEditSession();
                    if (playlistEditSession2 != null) {
                        interfaceC25623t0 = interfaceC25623t0M15513B1;
                        z14 = true;
                        boolean z17 = playlistEditSession2.mo3691p();
                        playlistEditSession = m15517A1().getPlaylistEditSession();
                        if (playlistEditSession == null && playlistEditSession.mo3664B() == z14) {
                            z15 = z14;
                        } else {
                            z15 = false;
                        }
                        arrayList4.add(C1853i.m3073c(21131550, true, new C11004m1(z15, this), c25613qMo31819i));
                        arrayList4.add(C1853i.m3073c(-1951967481, true, new C11007n1(z17, this), c25613qMo31819i));
                    } else {
                        interfaceC25623t0 = interfaceC25623t0M15513B1;
                        z14 = true;
                    }
                    playlistEditSession = m15517A1().getPlaylistEditSession();
                    if (playlistEditSession == null) {
                        z15 = false;
                    } else {
                        z15 = false;
                    }
                    arrayList4.add(C1853i.m3073c(21131550, true, new C11004m1(z15, this), c25613qMo31819i));
                    arrayList4.add(C1853i.m3073c(-1951967481, true, new C11007n1(z17, this), c25613qMo31819i));
                }
                c25613qMo31819i.m31917Y(false);
                final boolean zBooleanValue = m15517A1().getPlaylistPublicSwitchState().getValue().booleanValue();
                c25613qMo31819i.mo31810P(476075388);
                Object objMo31795A5 = c25613qMo31819i.mo31795A();
                Object obj7 = objMo31795A5;
                if (objMo31795A5 == c26305a2) {
                    C3861P c3861p = new C3861P(interfaceC21233l, 4);
                    c25613qMo31819i.mo31830t(c3861p);
                    obj7 = c3861p;
                }
                InterfaceC21222a interfaceC21222a3 = (InterfaceC21222a) obj7;
                c25613qMo31819i.m31917Y(false);
                c25613qMo31819i.mo31810P(-1758820766);
                boolean z18 = i10 == 0;
                c25613qMo31819i.mo31810P(1214726613);
                boolean zMo31797C2 = c25613qMo31819i.mo31797C(this);
                Object objMo31795A6 = c25613qMo31819i.mo31795A();
                Object obj8 = objMo31795A6;
                if (zMo31797C2 || objMo31795A6 == c26305a2) {
                    C2042A0 c2042a0 = new C2042A0(this, 7);
                    c25613qMo31819i.mo31830t(c2042a0);
                    obj8 = c2042a0;
                }
                InterfaceC21222a interfaceC21222a4 = (InterfaceC21222a) obj8;
                c25613qMo31819i.m31917Y(false);
                c25613qMo31819i.mo31810P(1214739313);
                boolean zMo31809O2 = c25613qMo31819i.mo31809O(interfaceC21222a3) | c25613qMo31819i.mo31797C(this);
                Object objMo31795A7 = c25613qMo31819i.mo31795A();
                Object obj9 = objMo31795A7;
                if (zMo31809O2 || objMo31795A7 == c26305a2) {
                    C9570n c9570n = new C9570n(interfaceC21222a3, 1, this);
                    c25613qMo31819i.mo31830t(c9570n);
                    obj9 = c9570n;
                }
                InterfaceC21222a interfaceC21222a5 = (InterfaceC21222a) obj9;
                c25613qMo31819i.m31917Y(false);
                c25613qMo31819i.mo31810P(1214752416);
                boolean zMo31797C3 = c25613qMo31819i.mo31797C(this) | c25613qMo31819i.mo31797C(interfaceC4052G);
                Object objMo31795A8 = c25613qMo31819i.mo31795A();
                if (zMo31797C3 || objMo31795A8 == c26305a2) {
                    z13 = false;
                    C10938U0 c10938u0 = new C10938U0(this, false ? 1 : 0, interfaceC4052G);
                    c25613qMo31819i.mo31830t(c10938u0);
                    obj2 = c10938u0;
                } else {
                    z13 = false;
                    obj2 = objMo31795A8;
                }
                c25613qMo31819i.m31917Y(z13);
                c25613qMo31819i.mo31810P(1214776792);
                boolean zMo31797C4 = c25613qMo31819i.mo31797C(this) | c25613qMo31819i.mo31797C(interfaceC4052G);
                Object objMo31795A9 = c25613qMo31819i.mo31795A();
                Object obj10 = objMo31795A9;
                if (zMo31797C4 || objMo31795A9 == c26305a2) {
                    C7544g c7544g = new C7544g(this, 1, interfaceC4052G);
                    c25613qMo31819i.mo31830t(c7544g);
                    obj10 = c7544g;
                }
                c25613qMo31819i.m31917Y(false);
                c25613qMo31819i.mo31810P(1214791901);
                boolean zMo31797C5 = c25613qMo31819i.mo31797C(interfaceC4052G) | c25613qMo31819i.mo31797C(this);
                Object objMo31795A10 = c25613qMo31819i.mo31795A();
                Object obj11 = objMo31795A10;
                if (zMo31797C5 || objMo31795A10 == c26305a2) {
                    C2052F0 c2052f0 = new C2052F0(interfaceC4052G, 1, this);
                    c25613qMo31819i.mo31830t(c2052f0);
                    obj11 = c2052f0;
                }
                final InterfaceC21233l interfaceC21233l7 = (InterfaceC21233l) obj11;
                c25613qMo31819i.m31917Y(false);
                c25613qMo31819i.mo31810P(1214808086);
                boolean zMo31797C6 = c25613qMo31819i.mo31797C(this);
                Object objMo31795A11 = c25613qMo31819i.mo31795A();
                Object obj12 = objMo31795A11;
                if (zMo31797C6 || objMo31795A11 == c26305a2) {
                    C2962K0 c2962k0 = new C2962K0(this, 4);
                    c25613qMo31819i.mo31830t(c2962k0);
                    obj12 = c2962k0;
                }
                InterfaceC21222a interfaceC21222a6 = (InterfaceC21222a) obj12;
                c25613qMo31819i.m31917Y(false);
                c25613qMo31819i.mo31810P(355117286);
                float f10 = C15375H.f52059g;
                C25519E1 c25519e1 = C5068n.f17225d;
                boolean z19 = z18;
                C15410Z c15410z2 = new C15410Z("add_songs", new C15406X(Integer.valueOf(R.drawable.actionsheet_musicbadgeplus), null, null, null, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36216z, f10, 0.0f, null, null, false, null, null, null, 1048526), C15414a1.m19255a(R.string.playlist_add_song, c25613qMo31819i, 6), interfaceC21222a4, 0);
                C15410Z c15410z3 = new C15410Z("select", new C15406X(Integer.valueOf(R.drawable.actionsheet_checkmarkcircle), null, null, null, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36216z, f10, 0.0f, null, null, false, null, null, null, 1048526), C15414a1.m19255a(R.string.ploptions_select, c25613qMo31819i, 6), interfaceC21222a5, 0);
                new C15406X(Integer.valueOf(R.drawable.actionsheet_photo), null, null, null, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36216z, f10, 0.0f, null, null, false, null, null, null, 1048526);
                C15414a1.m19255a(R.string.ploptions_cover, c25613qMo31819i, 6);
                new C15406X(Integer.valueOf(R.drawable.actionsheet_textquote), null, null, null, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36216z, f10, 0.0f, null, null, false, null, null, null, 1048526);
                C15414a1.m19255a(R.string.ploptions_description, c25613qMo31819i, 6);
                new C15406X(Integer.valueOf(R.drawable.actionsheet_eyeslash), null, null, null, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36216z, f10, 0.0f, null, null, false, null, null, null, 1048526);
                C15414a1.m19255a(zBooleanValue ? R.string.hide_content_from_social_profile : R.string.ploptions_show_on_profile, c25613qMo31819i, 0);
                c25613qMo31819i.mo31810P(1756235491);
                boolean zMo31809O3 = c25613qMo31819i.mo31809O(interfaceC21233l7) | c25613qMo31819i.mo31813c(zBooleanValue);
                Object objMo31795A12 = c25613qMo31819i.mo31795A();
                Object obj13 = objMo31795A12;
                if (zMo31809O3 || objMo31795A12 == c26305a2) {
                    InterfaceC21222a interfaceC21222a7 = new InterfaceC21222a() { // from class: com.apple.android.music.ui.modal.Z0
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            interfaceC21233l7.invoke(Boolean.valueOf(!zBooleanValue));
                            return Unit.f64582a;
                        }
                    };
                    c25613qMo31819i.mo31830t(interfaceC21222a7);
                    obj13 = interfaceC21222a7;
                }
                c25613qMo31819i.m31917Y(false);
                C15410Z c15410z4 = new C15410Z("report_concern", new C15406X(Integer.valueOf(R.drawable.ic_actionsheet_report), null, null, null, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36216z, f10, 0.0f, null, null, false, null, null, null, 1048526), C15414a1.m19255a(R.string.profile_report_concern, c25613qMo31819i, 6), interfaceC21222a6, 0);
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(c15410z2);
                if (!z19) {
                    arrayList5.add(c15410z3);
                }
                arrayList5.add(c15410z4);
                C15390O0 c15390o1 = new C15390O0(arrayList5, (C15477y0) null, (InterfaceC4280i) null, (C15417b1) null, 30);
                c25613qMo31819i.m31917Y(false);
                c25613qMo31819i.m31917Y(false);
                c25613qMo31819i.mo31810P(476077784);
                if (z12) {
                    c26305a = c26305a2;
                    c25613q = c25613qMo31819i;
                    arrayList = arrayList4;
                    interfaceC21430a1 = interfaceC21430a2;
                } else {
                    arrayList4.add(C1853i.m3073c(554188336, true, new C11013p1(this, c15390o1), c25613qMo31819i));
                    c26305a = c26305a2;
                    C25613q c25613q4 = c25613qMo31819i;
                    arrayList = arrayList4;
                    interfaceC21430a1 = interfaceC21430a2;
                    arrayList.add(C1853i.m3073c(-2126116967, true, new C11019r1(this, interfaceC21430a1, interfaceC4052G, interfaceC21233l4, 0), c25613q4));
                    c25613q = c25613q4;
                }
                c25613q.m31917Y(false);
                C1852h c1852h = C10823I.f39912a;
                c25613q.mo31810P(476111532);
                boolean zMo31809O4 = c25613q.mo31809O(interfaceC25623t0) | c25613q.mo31809O(interfaceC21430a1) | (((i13 == true ? 1 : 0) & 14) == 4) | c25613q.mo31797C(this);
                Object objMo31795A13 = c25613q.mo31795A();
                Object obj14 = objMo31795A13;
                if (zMo31809O4 || objMo31795A13 == c26305a) {
                    InterfaceC21222a interfaceC21222a8 = new InterfaceC21222a() { // from class: com.apple.android.music.collection.mediaapi.fragment.P0
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            InterfaceC25623t0 interfaceC25623t1 = interfaceC25623t0;
                            HashMap<String, String> map = PlaylistEditFragment.f40032e;
                            ((Boolean) interfaceC25623t1.getValue()).getClass();
                            if (((Boolean) interfaceC25623t1.getValue()).booleanValue()) {
                                InterfaceC21430a1 interfaceC21430a3 = interfaceC21430a1;
                                if (interfaceC21430a3 != null) {
                                    interfaceC21430a3.mo28178b();
                                }
                            } else {
                                interfaceC21222a.invoke();
                                ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.DISMISS;
                                PlaylistEditFragment.m15514C1(this, ClickEvent.ClickTargetType.button, clickActionType, null, "Cancel", null, null, 492);
                            }
                            return Unit.f64582a;
                        }
                    };
                    c25613q.mo31830t(interfaceC21222a8);
                    obj14 = interfaceC21222a8;
                }
                c25613q.m31917Y(false);
                C5850E.m8323a(c1852h, arrayList, true, (InterfaceC21222a) obj14, interfaceC21233l2, c25613q, 24966, 0);
                c25613q.m31917Y(false);
                c25613q2 = c25613q;
            }
        }
        C25550S0 c25550s0M31919a0 = c25613q2.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(z10, interfaceC21233l, interfaceC4052G, z11, z12, i10, interfaceC21233l2, interfaceC21233l3, interfaceC21233l4, interfaceC21222a, i11) { // from class: com.apple.android.music.collection.mediaapi.fragment.R0

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ boolean f40155b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC21233l f40156c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ InterfaceC4052G f40157d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ boolean f40158e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ boolean f40159f;

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ int f40160g;

                /* JADX INFO: renamed from: h */
                public final /* synthetic */ InterfaceC21233l f40161h;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ InterfaceC21233l f40162j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ InterfaceC21233l f40163k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ InterfaceC21222a f40164l;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj15, Object obj16) {
                    InterfaceC25604n interfaceC25604n2 = (InterfaceC25604n) obj15;
                    ((Integer) obj16).getClass();
                    HashMap<String, String> map = PlaylistEditFragment.f40032e;
                    int iM16738m = C13017o.m16738m(819462193);
                    this.f40154a.m15524w1(this.f40155b, this.f40156c, this.f40157d, this.f40158e, this.f40159f, this.f40160g, this.f40161h, this.f40162j, this.f40163k, this.f40164l, interfaceC25604n2, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: y1 */
    public final AudioPreviewViewModel m15525y1() {
        return (AudioPreviewViewModel) this.f40035b.getValue();
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10873a implements InterfaceC25546Q {
        @Override // p984z0.InterfaceC25546Q
        public final void dispose() {
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10878f implements InterfaceC25546Q {
        @Override // p984z0.InterfaceC25546Q
        public final void dispose() {
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10879g implements InterfaceC25546Q {
        @Override // p984z0.InterfaceC25546Q
        public final void dispose() {
        }
    }
}
