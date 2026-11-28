package com.apple.android.music.player.mediarouter.cast;

import ai.C8541r;
import ai.InterfaceC8534k;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.SeekBar;
import androidx.databinding.C8878g;
import androidx.fragment.app.C9009a0;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.C9146P;
import androidx.lifecycle.InterfaceC9131C;
import be.C9986e;
import ca.C10165a;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.ViewOnClickListenerC11366W;
import com.apple.android.music.common.MainActivityViewModel;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.playback.C13449BR;
import com.google.android.gms.cast.CastDevice;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.C17563c;
import com.google.android.material.bottomsheet.DialogC17562b;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import ne.C20856m;
import p025B3.C0231c;
import p087E.C0911a;
import p089E1.C0953M;
import p149Gj.C1708A;
import p149Gj.C1725p;
import p196J4.C2806x;
import p292Nj.C4054H;
import p292Nj.C4063L0;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4052G;
import p355Qj.C4828D;
import p496Xj.C7858c;
import p496Xj.C7865j;
import p496Xj.ExecutorC7857b;
import p546a7.ViewOnClickListenerC8435h;
import p546a7.ViewOnClickListenerC8436i;
import p582ce.C10312e;
import p625ei.InterfaceC18310e;
import p692ia.C19132a;
import p803oi.InterfaceC21237p;
import p829q8.AbstractC21905C1;
import p837qi.C22829a;
import p987z3.AbstractC25712M;
import p987z3.C25703D;
import p987z3.C25704E;
import p987z3.C25715P;
import p987z3.C25716Q;
import p987z3.C25721W;
import p987z3.C25727f;
import p987z3.C25736o;
import p987z3.C25744w;
import p987z3.C25746y;
import p987z3.C25747z;
import p987z3.InterfaceC25705F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u007f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0005*\u00015\b\u0007\u0018\u0000 82\u00020\u00012\u00020\u0002:\u00018B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u0017\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\u00020\u001c2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\"\u0010\u0004R\u001b\u0010(\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0018\u0010*\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010-\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00100\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00103\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00106\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107¨\u00069"}, m26487d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;", "Lcom/google/android/material/bottomsheet/c;", "Lia/a$c;", "<init>", "()V", "", "updateCastInfo", "LJ4/x;", "browser", "updateMediaInfo", "(LJ4/x;)V", "updateSkipForwardButton", "", "playWhenReady", "updatePlayPauseButton", "(Z)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "", "getTheme", "()I", "onDestroyView", "Lcom/apple/android/music/common/MainActivityViewModel;", "mainViewModel$delegate", "Lai/k;", "getMainViewModel", "()Lcom/apple/android/music/common/MainActivityViewModel;", "mainViewModel", "Lq8/C1;", "binding", "Lq8/C1;", "Lce/e;", "castSession", "Lce/e;", "LNj/G;", "workScope", "LNj/G;", "Lz3/F$c;", "mediaBrowserListener", "Lz3/F$c;", "com/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$castVolumeListener$1", "castVolumeListener", "Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$castVolumeListener$1;", "Companion", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class CastControllerDialogFragment extends C17563c implements C19132a.c {
    private AbstractC21905C1 binding;
    private C10312e castSession;
    private final CastControllerDialogFragment$castVolumeListener$1 castVolumeListener;

    /* JADX INFO: renamed from: mainViewModel$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k mainViewModel = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(MainActivityViewModel.class), new C13838x8dc67ce9(this), new C13839x8dc67cea(null, this), new C13840x8dc67ceb(this));
    private final InterfaceC25705F.c mediaBrowserListener;
    private final InterfaceC4052G workScope;
    public static final int $stable = 8;
    private static final String TAG = C19965G.f64588a.mo26494b(CastControllerDialogFragment.class).mo26515i();

    /* JADX INFO: renamed from: com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$onViewCreated$5 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$onViewCreated$5", m24904f = "CastControllerDialogFragment.kt", m24905l = {121}, m24906m = "invokeSuspend")
    public static final class C138355 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$onViewCreated$5$1, reason: invalid class name */
        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
        @InterfaceC18777e(m24903c = "com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$onViewCreated$5$1", m24904f = "CastControllerDialogFragment.kt", m24905l = {124, C13449BR.footnote}, m24906m = "invokeSuspend")
        public static final class AnonymousClass1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
            Object L$0;
            Object L$1;
            int label;
            final /* synthetic */ CastControllerDialogFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(CastControllerDialogFragment castControllerDialogFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = castControllerDialogFragment;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            /* JADX WARN: Code duplicated, block: B:17:0x004b  */
            /* JADX WARN: Code duplicated, block: B:20:0x006c  */
            /* JADX WARN: Code duplicated, block: B:22:0x007e  */
            /* JADX WARN: Code restructure failed: missing block: B:25:0x00a1, code lost:
            
                if (com.apple.android.music.library3.C12947Q0.m16681k(r8, r1, r7) == r0) goto L26;
             */
            @Override // gi.AbstractC18773a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                CastControllerDialogFragment castControllerDialogFragment;
                CastManager companion;
                C2806x mediaBrowser;
                C10312e currentCastSession;
                CastControllerDialogFragment$castVolumeListener$1 castControllerDialogFragment$castVolumeListener$1;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.label;
                if (i10 != 0) {
                    if (i10 == 1) {
                        companion = (CastManager) this.L$1;
                        castControllerDialogFragment = (CastControllerDialogFragment) this.L$0;
                        C8541r.m11034b(obj);
                        mediaBrowser = castControllerDialogFragment.getMediaBrowser();
                        if (mediaBrowser != null) {
                            mediaBrowser.mo4120m(castControllerDialogFragment.mediaBrowserListener);
                            mediaBrowser.mo4094Y(castControllerDialogFragment.mediaBrowserListener);
                            castControllerDialogFragment.updatePlayPauseButton(mediaBrowser.getPlayWhenReady());
                            castControllerDialogFragment.updateMediaInfo(mediaBrowser);
                            castControllerDialogFragment.updateSkipForwardButton();
                        }
                        currentCastSession = companion.getCurrentCastSession();
                        if (currentCastSession != null) {
                            currentCastSession.m14795m(castControllerDialogFragment.castVolumeListener);
                            castControllerDialogFragment$castVolumeListener$1 = castControllerDialogFragment.castVolumeListener;
                            C20856m.m27423d("Must be called from the main thread.");
                            if (castControllerDialogFragment$castVolumeListener$1 != null) {
                                currentCastSession.f37840d.add(castControllerDialogFragment$castVolumeListener$1);
                            }
                            castControllerDialogFragment.castSession = currentCastSession;
                            castControllerDialogFragment.updateCastInfo();
                        }
                        C4828D c4828dM16686p = C12947Q0.m16686p(companion.getSessionStateFlow(), 1);
                        CastControllerDialogFragment$onViewCreated$5$1$1$3 castControllerDialogFragment$onViewCreated$5$1$1$3 = new CastControllerDialogFragment$onViewCreated$5$1$1$3(castControllerDialogFragment, null);
                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = 2;
                    } else {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C8541r.m11034b(obj);
                    }
                    return Unit.f64582a;
                }
                C8541r.m11034b(obj);
                Context context = this.this$0.getContext();
                if (context != null) {
                    castControllerDialogFragment = this.this$0;
                    companion = CastManager.INSTANCE.getInstance(context);
                    this.L$0 = castControllerDialogFragment;
                    this.L$1 = companion;
                    this.label = 1;
                    if (companion.getCastContext(this) != enumC18475a) {
                        mediaBrowser = castControllerDialogFragment.getMediaBrowser();
                        if (mediaBrowser != null) {
                            mediaBrowser.mo4120m(castControllerDialogFragment.mediaBrowserListener);
                            mediaBrowser.mo4094Y(castControllerDialogFragment.mediaBrowserListener);
                            castControllerDialogFragment.updatePlayPauseButton(mediaBrowser.getPlayWhenReady());
                            castControllerDialogFragment.updateMediaInfo(mediaBrowser);
                            castControllerDialogFragment.updateSkipForwardButton();
                        }
                        currentCastSession = companion.getCurrentCastSession();
                        if (currentCastSession != null) {
                            currentCastSession.m14795m(castControllerDialogFragment.castVolumeListener);
                            castControllerDialogFragment$castVolumeListener$1 = castControllerDialogFragment.castVolumeListener;
                            C20856m.m27423d("Must be called from the main thread.");
                            if (castControllerDialogFragment$castVolumeListener$1 != null) {
                                currentCastSession.f37840d.add(castControllerDialogFragment$castVolumeListener$1);
                            }
                            castControllerDialogFragment.castSession = currentCastSession;
                            castControllerDialogFragment.updateCastInfo();
                        }
                        C4828D c4828dM16686p2 = C12947Q0.m16686p(companion.getSessionStateFlow(), 1);
                        CastControllerDialogFragment$onViewCreated$5$1$1$3 castControllerDialogFragment$onViewCreated$5$1$1$4 = new CastControllerDialogFragment$onViewCreated$5$1$1$3(castControllerDialogFragment, null);
                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = 2;
                    }
                    return enumC18475a;
                }
                return Unit.f64582a;
            }
        }

        public C138355(Continuation<? super C138355> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CastControllerDialogFragment.this.new C138355(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C138355) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC9131C viewLifecycleOwner = CastControllerDialogFragment.this.getViewLifecycleOwner();
                C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                AbstractC9187u.b bVar = AbstractC9187u.b.STARTED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(CastControllerDialogFragment.this, null);
                this.label = 1;
                if (C9146P.m12787b(viewLifecycleOwner, bVar, anonymousClass1, this) == enumC18475a) {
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

    /* JADX WARN: Type inference failed for: r0v8, types: [com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$castVolumeListener$1] */
    public CastControllerDialogFragment() {
        C4063L0 c4063l0M2943c = C1725p.m2943c();
        C7858c c7858c = C4087Y.f13770a;
        ExecutorC7857b.f26834b.getClass();
        this.workScope = C4054H.m6142a(InterfaceC18310e.a.C26213a.m24332c(c4063l0M2943c, C7865j.f26848b.mo6127v0(1, "CastControllerDialogFragment")).plus(new C13837xf28c58df(InterfaceC4046D.a.f13735a)));
        this.mediaBrowserListener = new InterfaceC25705F.c() { // from class: com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$mediaBrowserListener$1
            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onCues(C0231c c0231c) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public void onMediaMetadataChanged(C25746y mediaMetadata) {
                C19981l.m26525g(mediaMetadata, "mediaMetadata");
                C2806x mediaBrowser = this.this$0.getMediaBrowser();
                if (mediaBrowser != null) {
                    this.this$0.updateMediaInfo(mediaBrowser);
                }
                this.this$0.updateSkipForwardButton();
            }

            @Override // p987z3.InterfaceC25705F.c
            public void onPlayWhenReadyChanged(boolean playWhenReady, int reason) {
                this.this$0.updatePlayPauseButton(playWhenReady);
            }

            @Override // p987z3.InterfaceC25705F.c
            @Deprecated
            public /* bridge */ /* synthetic */ void onPositionDiscontinuity(int i10) {
            }

            @Override // p987z3.InterfaceC25705F.c
            @Deprecated
            public /* bridge */ /* synthetic */ void onCues(List list) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onPositionDiscontinuity(InterfaceC25705F.d dVar, InterfaceC25705F.d dVar2, int i10) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onRenderedFirstFrame() {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onAudioAttributesChanged(C25727f c25727f) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onAudioSessionIdChanged(int i10) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onAvailableCommandsChanged(InterfaceC25705F.a aVar) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onDeviceInfoChanged(C25736o c25736o) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onIsLoadingChanged(boolean z10) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onIsPlayingChanged(boolean z10) {
            }

            @Override // p987z3.InterfaceC25705F.c
            @Deprecated
            public /* bridge */ /* synthetic */ void onLoadingChanged(boolean z10) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onMaxSeekToPreviousPositionChanged(long j10) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onMetadata(C25747z c25747z) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onPlaybackParametersChanged(C25704E c25704e) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onPlaybackStateChanged(int i10) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onPlaybackSuppressionReasonChanged(int i10) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onPlayerError(C25703D c25703d) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onPlayerErrorChanged(C25703D c25703d) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onPlaylistMetadataChanged(C25746y c25746y) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onRepeatModeChanged(int i10) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onSeekBackIncrementChanged(long j10) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onSeekForwardIncrementChanged(long j10) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onShuffleModeEnabledChanged(boolean z10) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onSkipSilenceEnabledChanged(boolean z10) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onTrackSelectionParametersChanged(C25715P c25715p) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onTracksChanged(C25716Q c25716q) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onVideoSizeChanged(C25721W c25721w) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onVolumeChanged(float f10) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onDeviceVolumeChanged(int i10, boolean z10) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onEvents(InterfaceC25705F interfaceC25705F, InterfaceC25705F.b bVar) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onMediaItemTransition(C25744w c25744w, int i10) {
            }

            @Override // p987z3.InterfaceC25705F.c
            @Deprecated
            public /* bridge */ /* synthetic */ void onPlayerStateChanged(boolean z10, int i10) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onSurfaceSizeChanged(int i10, int i11) {
            }

            @Override // p987z3.InterfaceC25705F.c
            public /* bridge */ /* synthetic */ void onTimelineChanged(AbstractC25712M abstractC25712M, int i10) {
            }
        };
        this.castVolumeListener = new C9986e.c() { // from class: com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$castVolumeListener$1
            @Override // be.C9986e.c
            public void onVolumeChanged() {
                this.this$0.updateCastInfo();
            }
        };
    }

    private final MainActivityViewModel getMainViewModel() {
        return (MainActivityViewModel) this.mainViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$2(CastControllerDialogFragment castControllerDialogFragment, View view) {
        C2806x mediaBrowser = castControllerDialogFragment.getMediaBrowser();
        if (mediaBrowser != null) {
            mediaBrowser.mo4135w();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$4(CastControllerDialogFragment castControllerDialogFragment, View view) {
        C2806x mediaBrowser = castControllerDialogFragment.getMediaBrowser();
        if (mediaBrowser != null) {
            if (mediaBrowser.getPlayWhenReady()) {
                mediaBrowser.pause();
            } else {
                mediaBrowser.play();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$5(CastControllerDialogFragment castControllerDialogFragment, View view) {
        C2806x mediaBrowser = castControllerDialogFragment.getMediaBrowser();
        if (mediaBrowser != null) {
            mediaBrowser.mo4078I();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$7(CastControllerDialogFragment castControllerDialogFragment, View view) {
        Context context = castControllerDialogFragment.getContext();
        if (context != null) {
            if (C10165a.f37210b == null) {
                synchronized (C19965G.f64588a.mo26494b(C10165a.class)) {
                    try {
                        if (C10165a.f37210b == null) {
                            Context applicationContext = context.getApplicationContext();
                            C19981l.m26524f(applicationContext, "getApplicationContext(...)");
                            C10165a.f37210b = new C10165a(applicationContext);
                        }
                        Unit unit = Unit.f64582a;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            C10165a c10165a = C10165a.f37210b;
            if (c10165a == null) {
                C19981l.m26531m("instance");
                throw null;
            }
            c10165a.f37211a.unselectRoute(2);
            C0953M.m1666g(castControllerDialogFragment).m6721f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateCastInfo() {
        String str;
        SeekBar seekBar;
        CustomTextView customTextView;
        CastDevice castDeviceM14792j;
        C10312e c10312e = this.castSession;
        if (c10312e == null || (castDeviceM14792j = c10312e.m14792j()) == null || (str = castDeviceM14792j.f54184d) == null) {
            str = "";
        }
        AbstractC21905C1 abstractC21905C1 = this.binding;
        if (abstractC21905C1 != null && (customTextView = abstractC21905C1.f71395Z) != null) {
            customTextView.setText(str);
        }
        C10312e c10312e2 = this.castSession;
        if (c10312e2 != null) {
            double dM14794l = c10312e2.m14794l();
            AbstractC21905C1 abstractC21905C2 = this.binding;
            if (abstractC21905C2 == null || (seekBar = abstractC21905C2.f71401f0) == null) {
                return;
            }
            seekBar.setProgress(C22829a.m29133a(dM14794l * ((double) 20)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateMediaInfo(C2806x browser) {
        CustomTextView customTextView;
        CustomTextView customTextView2;
        ImageView imageView;
        CustomTextView customTextView3;
        CustomTextView customTextView4;
        C25746y c25746yMo4113i0 = browser.mo4113i0();
        C19981l.m26524f(c25746yMo4113i0, "getMediaMetadata(...)");
        CharSequence charSequence = c25746yMo4113i0.f89110a;
        if (charSequence == null || C1708A.m2860Q(charSequence)) {
            AbstractC21905C1 abstractC21905C1 = this.binding;
            if (abstractC21905C1 != null && (customTextView = abstractC21905C1.f71400e0) != null) {
                customTextView.setText(R.string.unknown_title);
            }
        } else {
            AbstractC21905C1 abstractC21905C2 = this.binding;
            if (abstractC21905C2 != null && (customTextView4 = abstractC21905C2.f71400e0) != null) {
                customTextView4.setText(charSequence);
            }
        }
        CharSequence charSequence2 = c25746yMo4113i0.f89111b;
        if (charSequence2 == null || C1708A.m2860Q(charSequence2)) {
            AbstractC21905C1 abstractC21905C3 = this.binding;
            if (abstractC21905C3 != null && (customTextView2 = abstractC21905C3.f71394Y) != null) {
                customTextView2.setText(R.string.unknown_title);
            }
        } else {
            AbstractC21905C1 abstractC21905C4 = this.binding;
            if (abstractC21905C4 != null && (customTextView3 = abstractC21905C4.f71394Y) != null) {
                customTextView3.setText(charSequence2);
            }
        }
        AbstractC21905C1 abstractC21905C5 = this.binding;
        if (abstractC21905C5 == null || (imageView = abstractC21905C5.f71393X) == null) {
            return;
        }
        C4101g.m6221c(this.workScope, null, null, new CastControllerDialogFragment$updateMediaInfo$1$1(c25746yMo4113i0, imageView, null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updatePlayPauseButton(boolean playWhenReady) {
        ImageView imageView;
        AbstractC21905C1 abstractC21905C1 = this.binding;
        if (abstractC21905C1 == null || (imageView = abstractC21905C1.f71397b0) == null) {
            return;
        }
        imageView.setImageResource(playWhenReady ? R.drawable.ic_nowplaying_pause : R.drawable.ic_nowplaying_play);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateSkipForwardButton() {
        AbstractC21905C1 abstractC21905C1;
        ImageView imageView;
        C2806x mediaBrowser = getMediaBrowser();
        if (mediaBrowser == null || (abstractC21905C1 = this.binding) == null || (imageView = abstractC21905C1.f71399d0) == null) {
            return;
        }
        imageView.setEnabled(mediaBrowser.mo4071B());
    }

    @Override // p692ia.C19132a.c
    public /* bridge */ /* synthetic */ C2806x getMediaBrowser() {
        return super.getMediaBrowser();
    }

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
        return R.style.AppTheme_EdgeToEdgeBottomSheetDialog;
    }

    @Override // com.google.android.material.bottomsheet.C17563c, p722k.C19624s, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        C19981l.m26524f(dialogOnCreateDialog, "onCreateDialog(...)");
        DialogC17562b dialogC17562b = dialogOnCreateDialog instanceof DialogC17562b ? (DialogC17562b) dialogOnCreateDialog : null;
        if (dialogC17562b != null) {
            if (dialogC17562b.f55890f == null) {
                dialogC17562b.m22256e();
            }
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior = dialogC17562b.f55890f;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.m22239M(3);
                bottomSheetBehavior.f55857l0 = true;
            }
        }
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C19981l.m26525g(inflater, "inflater");
        AbstractC21905C1 abstractC21905C1 = (AbstractC21905C1) C8878g.m11715d(inflater, R.layout.cast_controller_dialog, container, false, C8878g.f31039b);
        abstractC21905C1.mo28582o0(getMainViewModel().getLiveNavBarHeight());
        this.binding = abstractC21905C1;
        return abstractC21905C1.f31017d;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public void onDestroyView() {
        C10312e c10312e = this.castSession;
        if (c10312e != null) {
            c10312e.m14795m(this.castVolumeListener);
        }
        this.castSession = null;
        C2806x mediaBrowser = getMediaBrowser();
        if (mediaBrowser != null) {
            mediaBrowser.mo4120m(this.mediaBrowserListener);
        }
        C4054H.m6145d(this.workScope, null);
        super.onDestroyView();
        this.binding = null;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public void onViewCreated(View view, Bundle savedInstanceState) {
        SeekBar seekBar;
        CustomTextButton customTextButton;
        ImageView imageView;
        ImageView imageView2;
        ImageView imageView3;
        SeekBar seekBar2;
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        AbstractC21905C1 abstractC21905C1 = this.binding;
        if (abstractC21905C1 != null && (seekBar2 = abstractC21905C1.f71401f0) != null) {
            seekBar2.setMax(20);
        }
        AbstractC21905C1 abstractC21905C2 = this.binding;
        if (abstractC21905C2 != null && (imageView3 = abstractC21905C2.f71398c0) != null) {
            imageView3.setOnClickListener(new ViewOnClickListenerC8435h(this, 2));
        }
        AbstractC21905C1 abstractC21905C3 = this.binding;
        if (abstractC21905C3 != null && (imageView2 = abstractC21905C3.f71397b0) != null) {
            imageView2.setOnClickListener(new ViewOnClickListenerC8436i(this, 1));
        }
        AbstractC21905C1 abstractC21905C4 = this.binding;
        if (abstractC21905C4 != null && (imageView = abstractC21905C4.f71399d0) != null) {
            imageView.setOnClickListener(new ViewOnClickListenerC11366W(this, 1));
        }
        AbstractC21905C1 abstractC21905C5 = this.binding;
        if (abstractC21905C5 != null && (customTextButton = abstractC21905C5.f71396a0) != null) {
            customTextButton.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.player.mediarouter.cast.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    CastControllerDialogFragment.onViewCreated$lambda$7(this.f48292a, view2);
                }
            });
        }
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner), null, null, new C138355(null), 3);
        AbstractC21905C1 abstractC21905C6 = this.binding;
        if (abstractC21905C6 == null || (seekBar = abstractC21905C6.f71401f0) == null) {
            return;
        }
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment.onViewCreated.6
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar3, int progress, boolean fromUser) {
                if (fromUser) {
                    try {
                        C10312e c10312e = CastControllerDialogFragment.this.castSession;
                        if (c10312e != null) {
                            c10312e.m14796n(((double) progress) / ((double) 20));
                        }
                    } catch (IOException unused) {
                        String unused2 = CastControllerDialogFragment.TAG;
                    }
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar3) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar3) {
            }
        });
    }
}
