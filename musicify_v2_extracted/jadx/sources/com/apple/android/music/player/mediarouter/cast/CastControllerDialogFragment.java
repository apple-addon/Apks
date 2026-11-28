package com.apple.android.music.player.mediarouter.cast;

import Gj.A;
import J4.C1483x;
import Nj.C1699g;
import Nj.D;
import Nj.H;
import Nj.L0;
import Nj.Y;
import Xj.j;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.SeekBar;
import androidx.fragment.app.a0;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.C;
import androidx.lifecycle.P;
import com.apple.android.music.R;
import com.apple.android.music.common.MainActivityViewModel;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.BR;
import com.google.android.gms.cast.CastDevice;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.l;
import p020ai.k;
import p020ai.r;
import p038be.C3116e;
import p060ce.C3205e;
import p308oi.p;
import p338q8.C1;
import p509z3.C7043f;
import p509z3.C7052o;
import p509z3.C7059w;
import p509z3.E;
import p509z3.F;
import p509z3.M;
import p509z3.Q;
import p509z3.W;
import p509z3.y;
import p509z3.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u007f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0005*\u00015\b\u0007\u0018\u0000 82\u00020\u00012\u00020\u0002:\u00018B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u0017\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\u00020\u001c2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\"\u0010\u0004R\u001b\u0010(\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0018\u0010*\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010-\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00100\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00103\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00106\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107¨\u00069"}, d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;", "Lcom/google/android/material/bottomsheet/c;", "Lia/a$c;", "<init>", "()V", "", "updateCastInfo", "LJ4/x;", "browser", "updateMediaInfo", "(LJ4/x;)V", "updateSkipForwardButton", "", "playWhenReady", "updatePlayPauseButton", "(Z)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "", "getTheme", "()I", "onDestroyView", "Lcom/apple/android/music/common/MainActivityViewModel;", "mainViewModel$delegate", "Lai/k;", "getMainViewModel", "()Lcom/apple/android/music/common/MainActivityViewModel;", "mainViewModel", "Lq8/C1;", "binding", "Lq8/C1;", "Lce/e;", "castSession", "Lce/e;", "LNj/G;", "workScope", "LNj/G;", "Lz3/F$c;", "mediaBrowserListener", "Lz3/F$c;", "com/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$castVolumeListener$1", "castVolumeListener", "Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$castVolumeListener$1;", "Companion", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CastControllerDialogFragment extends com.google.android.material.bottomsheet.c implements ia.a.c {
    private C1 binding;
    private C3205e castSession;
    private final CastControllerDialogFragment$castVolumeListener$1 castVolumeListener;

    /* JADX INFO: renamed from: mainViewModel$delegate, reason: from kotlin metadata */
    private final k mainViewModel = a0.a(this, G.f62970a.b(MainActivityViewModel.class), new CastControllerDialogFragment$special$$inlined$activityViewModels$default$1(this), new CastControllerDialogFragment$special$$inlined$activityViewModels$default$2(null, this), new CastControllerDialogFragment$special$$inlined$activityViewModels$default$3(this));
    private final F.c mediaBrowserListener;
    private final Nj.G workScope;
    public static final int $stable = 8;
    private static final String TAG = G.f62970a.b(CastControllerDialogFragment.class).i();

    /* JADX INFO: renamed from: com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$onViewCreated$5, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$onViewCreated$5", f = "CastControllerDialogFragment.kt", l = {121}, m = "invokeSuspend")
    public static final class AnonymousClass5 extends p150gi.i implements p<Nj.G, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$onViewCreated$5$1, reason: invalid class name */
        /* JADX INFO: compiled from: MusicApp */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
        @p150gi.e(c = "com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$onViewCreated$5$1", f = "CastControllerDialogFragment.kt", l = {124, BR.footnote}, m = "invokeSuspend")
        public static final class AnonymousClass1 extends p150gi.i implements p<Nj.G, Continuation<? super Unit>, Object> {
            Object L$0;
            Object L$1;
            int label;
            final /* synthetic */ CastControllerDialogFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(CastControllerDialogFragment castControllerDialogFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = castControllerDialogFragment;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            /* JADX WARN: Code duplicated, block: B:17:0x004b  */
            /* JADX WARN: Code duplicated, block: B:20:0x006c  */
            /* JADX WARN: Code duplicated, block: B:22:0x007e  */
            /* JADX WARN: Code restructure failed: missing block: B:25:0x00a1, code lost:
            
                if (com.apple.android.music.library3.Q0.k(r8, r1, r7) == r0) goto L26;
             */
            @Override // p150gi.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                /*
                    r7 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r7.label
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L25
                    if (r1 == r3) goto L19
                    if (r1 != r2) goto L11
                    p020ai.r.b(r8)
                    goto La4
                L11:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L19:
                    java.lang.Object r1 = r7.L$1
                    com.apple.android.music.player.mediarouter.cast.CastManager r1 = (com.apple.android.music.player.mediarouter.cast.CastManager) r1
                    java.lang.Object r4 = r7.L$0
                    com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment r4 = (com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment) r4
                    p020ai.r.b(r8)
                    goto L45
                L25:
                    p020ai.r.b(r8)
                    com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment r8 = r7.this$0
                    android.content.Context r8 = r8.getContext()
                    if (r8 == 0) goto La4
                    com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment r4 = r7.this$0
                    com.apple.android.music.player.mediarouter.cast.CastManager$Companion r1 = com.apple.android.music.player.mediarouter.cast.CastManager.INSTANCE
                    com.apple.android.music.player.mediarouter.cast.CastManager r1 = r1.getInstance(r8)
                    r7.L$0 = r4
                    r7.L$1 = r1
                    r7.label = r3
                    java.lang.Object r8 = r1.getCastContext(r7)
                    if (r8 != r0) goto L45
                    goto La3
                L45:
                    J4.x r8 = r4.getMediaBrowser()
                    if (r8 == 0) goto L66
                    z3.F$c r5 = com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment.access$getMediaBrowserListener$p(r4)
                    r8.m(r5)
                    z3.F$c r5 = com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment.access$getMediaBrowserListener$p(r4)
                    r8.Y(r5)
                    boolean r5 = r8.getPlayWhenReady()
                    com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment.access$updatePlayPauseButton(r4, r5)
                    com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment.access$updateMediaInfo(r4, r8)
                    com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment.access$updateSkipForwardButton(r4)
                L66:
                    ce.e r8 = r1.getCurrentCastSession()
                    if (r8 == 0) goto L89
                    com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$castVolumeListener$1 r5 = com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment.access$getCastVolumeListener$p(r4)
                    r8.m(r5)
                    com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$castVolumeListener$1 r5 = com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment.access$getCastVolumeListener$p(r4)
                    java.lang.String r6 = "Must be called from the main thread."
                    p283ne.C5538m.d(r6)
                    if (r5 == 0) goto L83
                    java.util.HashSet r6 = r8.f37259d
                    r6.add(r5)
                L83:
                    com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment.access$setCastSession$p(r4, r8)
                    com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment.access$updateCastInfo(r4)
                L89:
                    Qj.g r8 = r1.getSessionStateFlow()
                    Qj.D r8 = com.apple.android.music.library3.Q0.p(r8, r3)
                    com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$onViewCreated$5$1$1$3 r1 = new com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$onViewCreated$5$1$1$3
                    r3 = 0
                    r1.<init>(r4, r3)
                    r7.L$0 = r3
                    r7.L$1 = r3
                    r7.label = r2
                    java.lang.Object r7 = com.apple.android.music.library3.Q0.k(r8, r1, r7)
                    if (r7 != r0) goto La4
                La3:
                    return r0
                La4:
                    kotlin.Unit r7 = kotlin.Unit.f62964a
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment.AnonymousClass5.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        public AnonymousClass5(Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CastControllerDialogFragment.this.new AnonymousClass5(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((AnonymousClass5) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                r.b(obj);
                C viewLifecycleOwner = CastControllerDialogFragment.this.getViewLifecycleOwner();
                l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                AbstractC2922u.b bVar = AbstractC2922u.b.STARTED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(CastControllerDialogFragment.this, null);
                this.label = 1;
                if (P.b(viewLifecycleOwner, bVar, anonymousClass1, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$castVolumeListener$1] */
    public CastControllerDialogFragment() {
        L0 l0C = Gj.p.c();
        Xj.c cVar = Y.f13596a;
        Xj.b.f26480b.getClass();
        this.workScope = H.a(ei.e.a.C0675a.c(l0C, j.f26494b.v0(1, "CastControllerDialogFragment")).plus(new CastControllerDialogFragment$special$$inlined$CoroutineExceptionHandler$1(D.a.f13561a)));
        this.mediaBrowserListener = new F.c() { // from class: com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$mediaBrowserListener$1
            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onCues(B3.c cVar2) {
            }

            @Override // z3.F.c
            public void onMediaMetadataChanged(y mediaMetadata) {
                l.g(mediaMetadata, "mediaMetadata");
                C1483x mediaBrowser = this.this$0.getMediaBrowser();
                if (mediaBrowser != null) {
                    this.this$0.updateMediaInfo(mediaBrowser);
                }
                this.this$0.updateSkipForwardButton();
            }

            @Override // z3.F.c
            public void onPlayWhenReadyChanged(boolean playWhenReady, int reason) {
                this.this$0.updatePlayPauseButton(playWhenReady);
            }

            @Override // z3.F.c
            @Deprecated
            public /* bridge */ /* synthetic */ void onPositionDiscontinuity(int i10) {
            }

            @Override // z3.F.c
            @Deprecated
            public /* bridge */ /* synthetic */ void onCues(List list) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onPositionDiscontinuity(F.d dVar, F.d dVar2, int i10) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onRenderedFirstFrame() {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onAudioAttributesChanged(C7043f c7043f) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onAudioSessionIdChanged(int i10) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onAvailableCommandsChanged(F.a aVar) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onDeviceInfoChanged(C7052o c7052o) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onIsLoadingChanged(boolean z10) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onIsPlayingChanged(boolean z10) {
            }

            @Override // z3.F.c
            @Deprecated
            public /* bridge */ /* synthetic */ void onLoadingChanged(boolean z10) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onMaxSeekToPreviousPositionChanged(long j10) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onMetadata(z zVar) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onPlaybackParametersChanged(E e10) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onPlaybackStateChanged(int i10) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onPlaybackSuppressionReasonChanged(int i10) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onPlayerError(p509z3.D d10) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onPlayerErrorChanged(p509z3.D d10) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onPlaylistMetadataChanged(y yVar) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onRepeatModeChanged(int i10) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onSeekBackIncrementChanged(long j10) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onSeekForwardIncrementChanged(long j10) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onShuffleModeEnabledChanged(boolean z10) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onSkipSilenceEnabledChanged(boolean z10) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onTrackSelectionParametersChanged(p509z3.P p8) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onTracksChanged(Q q2) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onVideoSizeChanged(W w) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onVolumeChanged(float f10) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onDeviceVolumeChanged(int i10, boolean z10) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onEvents(F f10, F.b bVar) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onMediaItemTransition(C7059w c7059w, int i10) {
            }

            @Override // z3.F.c
            @Deprecated
            public /* bridge */ /* synthetic */ void onPlayerStateChanged(boolean z10, int i10) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onSurfaceSizeChanged(int i10, int i11) {
            }

            @Override // z3.F.c
            public /* bridge */ /* synthetic */ void onTimelineChanged(M m10, int i10) {
            }
        };
        this.castVolumeListener = new C3116e.c() { // from class: com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$castVolumeListener$1
            @Override // p038be.C3116e.c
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
        C1483x mediaBrowser = castControllerDialogFragment.getMediaBrowser();
        if (mediaBrowser != null) {
            mediaBrowser.w();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$4(CastControllerDialogFragment castControllerDialogFragment, View view) {
        C1483x mediaBrowser = castControllerDialogFragment.getMediaBrowser();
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
        C1483x mediaBrowser = castControllerDialogFragment.getMediaBrowser();
        if (mediaBrowser != null) {
            mediaBrowser.I();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$7(CastControllerDialogFragment castControllerDialogFragment, View view) {
        Context context = castControllerDialogFragment.getContext();
        if (context != null) {
            if (p056ca.a.f36639b == null) {
                synchronized (G.f62970a.b(p056ca.a.class)) {
                    try {
                        if (p056ca.a.f36639b == null) {
                            Context applicationContext = context.getApplicationContext();
                            l.f(applicationContext, "getApplicationContext(...)");
                            p056ca.a.f36639b = new p056ca.a(applicationContext);
                        }
                        Unit unit = Unit.f62964a;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            p056ca.a aVar = p056ca.a.f36639b;
            if (aVar == null) {
                l.m("instance");
                throw null;
            }
            aVar.f36640a.unselectRoute(2);
            E1.M.g(castControllerDialogFragment).f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateCastInfo() {
        String str;
        SeekBar seekBar;
        CustomTextView customTextView;
        CastDevice castDeviceJ;
        C3205e c3205e = this.castSession;
        if (c3205e == null || (castDeviceJ = c3205e.j()) == null || (str = castDeviceJ.f52752d) == null) {
            str = "";
        }
        C1 c10 = this.binding;
        if (c10 != null && (customTextView = c10.f69687Z) != null) {
            customTextView.setText(str);
        }
        C3205e c3205e2 = this.castSession;
        if (c3205e2 != null) {
            double dL = c3205e2.l();
            C1 c11 = this.binding;
            if (c11 == null || (seekBar = c11.f69693f0) == null) {
                return;
            }
            seekBar.setProgress(p347qi.a.a(dL * ((double) 20)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateMediaInfo(C1483x browser) {
        CustomTextView customTextView;
        CustomTextView customTextView2;
        ImageView imageView;
        CustomTextView customTextView3;
        CustomTextView customTextView4;
        y yVarI0 = browser.i0();
        l.f(yVarI0, "getMediaMetadata(...)");
        CharSequence charSequence = yVarI0.f87169a;
        if (charSequence == null || A.Q(charSequence)) {
            C1 c10 = this.binding;
            if (c10 != null && (customTextView = c10.f69692e0) != null) {
                customTextView.setText(R.string.unknown_title);
            }
        } else {
            C1 c11 = this.binding;
            if (c11 != null && (customTextView4 = c11.f69692e0) != null) {
                customTextView4.setText(charSequence);
            }
        }
        CharSequence charSequence2 = yVarI0.f87170b;
        if (charSequence2 == null || A.Q(charSequence2)) {
            C1 c12 = this.binding;
            if (c12 != null && (customTextView2 = c12.f69686Y) != null) {
                customTextView2.setText(R.string.unknown_title);
            }
        } else {
            C1 c13 = this.binding;
            if (c13 != null && (customTextView3 = c13.f69686Y) != null) {
                customTextView3.setText(charSequence2);
            }
        }
        C1 c14 = this.binding;
        if (c14 == null || (imageView = c14.f69685X) == null) {
            return;
        }
        C1699g.c(this.workScope, null, null, new CastControllerDialogFragment$updateMediaInfo$1$1(yVarI0, imageView, null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updatePlayPauseButton(boolean playWhenReady) {
        ImageView imageView;
        C1 c10 = this.binding;
        if (c10 == null || (imageView = c10.f69689b0) == null) {
            return;
        }
        imageView.setImageResource(playWhenReady ? R.drawable.ic_nowplaying_pause : R.drawable.ic_nowplaying_play);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateSkipForwardButton() {
        C1 c10;
        ImageView imageView;
        C1483x mediaBrowser = getMediaBrowser();
        if (mediaBrowser == null || (c10 = this.binding) == null || (imageView = c10.f69691d0) == null) {
            return;
        }
        imageView.setEnabled(mediaBrowser.B());
    }

    @Override // ia.a.c
    public /* bridge */ /* synthetic */ C1483x getMediaBrowser() {
        return super.getMediaBrowser();
    }

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
        return R.style.AppTheme_EdgeToEdgeBottomSheetDialog;
    }

    @Override // com.google.android.material.bottomsheet.c, p212k.s, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        l.f(dialogOnCreateDialog, "onCreateDialog(...)");
        com.google.android.material.bottomsheet.b bVar = dialogOnCreateDialog instanceof com.google.android.material.bottomsheet.b ? (com.google.android.material.bottomsheet.b) dialogOnCreateDialog : null;
        if (bVar != null) {
            if (bVar.f54440f == null) {
                bVar.e();
            }
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior = bVar.f54440f;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.M(3);
                bottomSheetBehavior.f54407l0 = true;
            }
        }
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        l.g(inflater, "inflater");
        C1 c10 = (C1) androidx.databinding.g.d(inflater, R.layout.cast_controller_dialog, container, false, androidx.databinding.g.f30585b);
        c10.o0(getMainViewModel().getLiveNavBarHeight());
        this.binding = c10;
        return c10.f30564d;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public void onDestroyView() {
        C3205e c3205e = this.castSession;
        if (c3205e != null) {
            c3205e.m(this.castVolumeListener);
        }
        this.castSession = null;
        C1483x mediaBrowser = getMediaBrowser();
        if (mediaBrowser != null) {
            mediaBrowser.m(this.mediaBrowserListener);
        }
        H.d(this.workScope, null);
        super.onDestroyView();
        this.binding = null;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public void onViewCreated(View view, Bundle savedInstanceState) {
        SeekBar seekBar;
        CustomTextButton customTextButton;
        ImageView imageView;
        ImageView imageView2;
        ImageView imageView3;
        SeekBar seekBar2;
        l.g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        C1 c10 = this.binding;
        if (c10 != null && (seekBar2 = c10.f69693f0) != null) {
            seekBar2.setMax(20);
        }
        C1 c11 = this.binding;
        if (c11 != null && (imageView3 = c11.f69690c0) != null) {
            imageView3.setOnClickListener(new p009a7.h(this, 2));
        }
        C1 c12 = this.binding;
        if (c12 != null && (imageView2 = c12.f69689b0) != null) {
            imageView2.setOnClickListener(new p009a7.i(this, 1));
        }
        C1 c13 = this.binding;
        if (c13 != null && (imageView = c13.f69691d0) != null) {
            imageView.setOnClickListener(new com.apple.android.music.commerce.fragments.W(this, 1));
        }
        C1 c14 = this.binding;
        if (c14 != null && (customTextButton = c14.f69688a0) != null) {
            customTextButton.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.player.mediarouter.cast.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    CastControllerDialogFragment.onViewCreated$lambda$7(this.f47014a, view2);
                }
            });
        }
        C viewLifecycleOwner = getViewLifecycleOwner();
        l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1699g.c(E.a.g(viewLifecycleOwner), null, null, new AnonymousClass5(null), 3);
        C1 c15 = this.binding;
        if (c15 == null || (seekBar = c15.f69693f0) == null) {
            return;
        }
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment.onViewCreated.6
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar3, int progress, boolean fromUser) {
                if (fromUser) {
                    try {
                        C3205e c3205e = CastControllerDialogFragment.this.castSession;
                        if (c3205e != null) {
                            c3205e.n(((double) progress) / ((double) 20));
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
