package com.apple.android.music.common;

import ai.C8531h;
import ai.C8541r;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import androidx.databinding.C8878g;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.MediatorLiveData;
import bi.C10075n;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.event.AddDownloadStateButtonDownloadEvent;
import com.apple.android.music.common.event.AddDownloadStateButtonDownloadedEvent;
import com.apple.android.music.common.event.AddDownloadStateButtonDownloadingEvent;
import com.apple.android.music.common.event.AddDownloadStateButtonLoadingEvent;
import com.apple.android.music.common.views.C12121a;
import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.download.events.DownloadServiceProgressAvailableEvent;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Playlist;
import com.apple.android.music.mediaapi.models.Song;
import com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd;
import com.apple.android.music.medialibrary.actions.AddToLibraryMLAction;
import com.apple.android.music.medialibrary.actions.RemoveFromLibraryMLAction;
import com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction;
import com.apple.android.music.medialibrary.events.AddToLibraryFailedMLEvent;
import com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibraryFailedMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.queue.LookupType;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.lang.ref.WeakReference;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p017Ah.C0135a;
import p017Ah.InterfaceC0136b;
import p032Ba.C0314f0;
import p083Dh.InterfaceC0870b;
import p097E9.C1040b;
import p1000zh.InterfaceC25925k;
import p118F9.C1369o;
import p195J3.C2505j;
import p196J4.RunnableC2547B2;
import p204Jc.C2859a;
import p292Nj.C4054H;
import p292Nj.C4059J0;
import p292Nj.C4060K;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.C4130u0;
import p292Nj.InterfaceC4052G;
import p324P9.C4592d;
import p324P9.C4594f;
import p355Qj.C4873k0;
import p355Qj.InterfaceC4866h;
import p436Uj.C6877d;
import p436Uj.C6890q;
import p496Xj.C7858c;
import p753lh.C20390b;
import p803oi.InterfaceC21237p;
import p881t8.C23304e;
import p881t8.InterfaceC23302c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H$¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u0010J\u0015\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u0010J\u0015\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u0010J\u0017\u0010\u0019\u001a\u00020\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u0006¢\u0006\u0004\b\u001f\u0010\u001dJ\u0015\u0010\"\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\fH\u0014¢\u0006\u0004\b%\u0010\u0010J\u0017\u0010'\u001a\u00020\u000e2\b\b\u0001\u0010&\u001a\u00020\u0006¢\u0006\u0004\b'\u0010\u001dJ\u0019\u0010)\u001a\u00020\u000e2\b\b\u0001\u0010(\u001a\u00020\u0006H\u0004¢\u0006\u0004\b)\u0010\u001dJ\u0015\u0010,\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-J\u0015\u0010,\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020.¢\u0006\u0004\b,\u0010/J\u0015\u0010,\u001a\u00020\u000e2\u0006\u0010+\u001a\u000200¢\u0006\u0004\b,\u00101J\u0015\u0010,\u001a\u00020\u000e2\u0006\u0010+\u001a\u000202¢\u0006\u0004\b,\u00103J\u0015\u0010,\u001a\u00020\u000e2\u0006\u00105\u001a\u000204¢\u0006\u0004\b,\u00106J\u000f\u00108\u001a\u0004\u0018\u000107¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b:\u0010;J\u0011\u0010=\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\b=\u0010>J\u0017\u0010@\u001a\u00020\u000e2\u0006\u0010?\u001a\u00020\fH\u0002¢\u0006\u0004\b@\u0010\u0010J\u0017\u0010C\u001a\u00020\u000e2\u0006\u0010B\u001a\u00020AH\u0002¢\u0006\u0004\bC\u0010DJ\u0017\u0010F\u001a\u00020\u000e2\u0006\u0010E\u001a\u00020\fH\u0002¢\u0006\u0004\bF\u0010\u0010J\u0017\u0010H\u001a\u00020\u000e2\u0006\u0010G\u001a\u00020\u0006H\u0002¢\u0006\u0004\bH\u0010\u001dJ\u0017\u0010J\u001a\u00020\u000e2\u0006\u0010I\u001a\u00020\fH\u0002¢\u0006\u0004\bJ\u0010\u0010J\u0017\u0010L\u001a\u00020\u000e2\u0006\u0010K\u001a\u00020\u0006H\u0002¢\u0006\u0004\bL\u0010\u001dJ\u0011\u0010N\u001a\u0004\u0018\u00010MH\u0002¢\u0006\u0004\bN\u0010OR(\u0010T\u001a\u0004\u0018\u00010\u00172\b\u0010P\u001a\u0004\u0018\u00010\u00178\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010;R(\u0010Z\u001a\u0004\u0018\u00010U2\b\u0010P\u001a\u0004\u0018\u00010U8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR(\u0010K\u001a\u00020\u00068\u0004@\u0004X\u0085\u000e¢\u0006\u0018\n\u0004\b[\u0010\\\u0012\u0004\b_\u0010`\u001a\u0004\b]\u0010\u000b\"\u0004\b^\u0010\u001dR\u001a\u0010e\u001a\b\u0012\u0004\u0012\u00020b0a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bc\u0010d¨\u0006f"}, m26487d2 = {"Lcom/apple/android/music/common/SwipingAddDownloadStateButton;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "getBindingLayoutId", "()I", "", "isItemSelected", "", "setIsItemSelected", "(Z)V", "isShowOffYourPlaylistMode", "setIsShowOffYourPlaylistMode", "isLoading", "setLoading", "isSwipingSupported", "setSwipingActionSupported", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "entity", "setMediaEntity", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "buttonDownloadState", "setButtonDownloadState", "(I)V", "contentType", "setContentType", "", "persistentId", "setPersistentId", "(J)V", "isDownloading", "setDownloading", "newState", "setNewState", "state", "setState", "Lcom/apple/android/music/common/event/AddDownloadStateButtonLoadingEvent;", "e", "onEventMainThread", "(Lcom/apple/android/music/common/event/AddDownloadStateButtonLoadingEvent;)V", "Lcom/apple/android/music/common/event/AddDownloadStateButtonDownloadedEvent;", "(Lcom/apple/android/music/common/event/AddDownloadStateButtonDownloadedEvent;)V", "Lcom/apple/android/music/common/event/AddDownloadStateButtonDownloadEvent;", "(Lcom/apple/android/music/common/event/AddDownloadStateButtonDownloadEvent;)V", "Lcom/apple/android/music/common/event/AddDownloadStateButtonDownloadingEvent;", "(Lcom/apple/android/music/common/event/AddDownloadStateButtonDownloadingEvent;)V", "Lcom/apple/android/music/download/events/DownloadServiceProgressAvailableEvent;", "event", "(Lcom/apple/android/music/download/events/DownloadServiceProgressAvailableEvent;)V", "Landroidx/lifecycle/C;", "getParentLifecycleOwner", "()Landroidx/lifecycle/C;", "getMediaEntity", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Landroid/os/Handler;", "getHandler", "()Landroid/os/Handler;", "enable", "setEnableButton", "", "progress", "setProgress", "(F)V", "isEditMode", "setIsEditMode", "position", "setPosition", "isAddToPlaylist", "setAddMusicToPlaylistMode", "currentState", "setActionEnabled", "Lt8/c;", "getProgressListener", "()Lt8/c;", "value", CarrierLinkQueryParameters.ADAM_ID, "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getItem", LookupType.ITEM, "Landroidx/databinding/ViewDataBinding;", "b", "Landroidx/databinding/ViewDataBinding;", "getBinding", "()Landroidx/databinding/ViewDataBinding;", "binding", "c", "I", "getCurrentState", "setCurrentState", "getCurrentState$annotations", "()V", "Lzh/k;", "Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;", "getLibraryStateObserver", "()Lzh/k;", "libraryStateObserver", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public abstract class SwipingAddDownloadStateButton extends FrameLayout {

    /* JADX INFO: renamed from: L */
    public static final /* synthetic */ int f41849L = 0;

    /* JADX INFO: renamed from: H */
    public C4059J0 f41850H;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public MediaEntity item;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public ViewDataBinding binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int currentState;

    /* JADX INFO: renamed from: d */
    public C12121a f41854d;

    /* JADX INFO: renamed from: e */
    public boolean f41855e;

    /* JADX INFO: renamed from: f */
    public WeakReference<C23304e> f41856f;

    /* JADX INFO: renamed from: g */
    public C0135a f41857g;

    /* JADX INFO: renamed from: h */
    public Handler f41858h;

    /* JADX INFO: renamed from: j */
    public MediatorLiveData<C11590T0<MediaEntity>> f41859j;

    /* JADX INFO: renamed from: k */
    public C11503G0 f41860k;

    /* JADX INFO: renamed from: l */
    public AbstractC9138H<MediaApiResponse> f41861l;

    /* JADX INFO: renamed from: x */
    public volatile boolean f41862x;

    /* JADX INFO: renamed from: y */
    public C6877d f41863y;

    /* JADX INFO: renamed from: com.apple.android.music.common.SwipingAddDownloadStateButton$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11587a implements InterfaceC25925k<MediaLibrary.MediaLibraryState> {
        public C11587a() {
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: a */
        public final void mo1742a(InterfaceC0136b d10) {
            C19981l.m26525g(d10, "d");
            C0135a c0135a = SwipingAddDownloadStateButton.this.f41857g;
            if (c0135a != null) {
                c0135a.mo316c(d10);
            }
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: b */
        public final void mo1743b() {
            int i10 = SwipingAddDownloadStateButton.f41849L;
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: c */
        public final void mo1744c(MediaLibrary.MediaLibraryState mediaLibraryState) {
            MediaLibrary.MediaLibraryState mediaLibraryState2 = mediaLibraryState;
            C19981l.m26525g(mediaLibraryState2, "mediaLibraryState");
            if (mediaLibraryState2 == MediaLibrary.MediaLibraryState.INITIALIZED) {
                SwipingAddDownloadStateButton.this.m15865j();
            }
        }

        @Override // p1000zh.InterfaceC25925k
        public final void onError(Throwable e10) {
            C19981l.m26525g(e10, "e");
            int i10 = SwipingAddDownloadStateButton.f41849L;
            e10.toString();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.SwipingAddDownloadStateButton$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.SwipingAddDownloadStateButton$startListeningLegacyAppEvents$1", m24904f = "SwipingAddDownloadStateButton.kt", m24905l = {639}, m24906m = "invokeSuspend")
    public static final class C11588b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f41865a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f41866b;

        /* JADX INFO: renamed from: com.apple.android.music.common.SwipingAddDownloadStateButton$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC4052G f41868a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ SwipingAddDownloadStateButton f41869b;

            public a(InterfaceC4052G interfaceC4052G, SwipingAddDownloadStateButton swipingAddDownloadStateButton) {
                this.f41868a = interfaceC4052G;
                this.f41869b = swipingAddDownloadStateButton;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                C4592d c4592d = (C4592d) obj;
                if (C4054H.m6148g(this.f41868a)) {
                    SwipingAddDownloadStateButton swipingAddDownloadStateButton = this.f41869b;
                    if (swipingAddDownloadStateButton.isAttachedToWindow()) {
                        int i10 = SwipingAddDownloadStateButton.f41849L;
                        int i11 = c4592d.f15519a;
                        Object obj2 = c4592d.f15520b;
                        Objects.toString(obj2);
                        if (obj2 instanceof AddToLibrarySuccessMLEvent) {
                            AddToLibrarySuccessMLEvent addToLibrarySuccessMLEvent = (AddToLibrarySuccessMLEvent) obj2;
                            if (swipingAddDownloadStateButton.m15864i(addToLibrarySuccessMLEvent)) {
                                String str = addToLibrarySuccessMLEvent.f3293a;
                                swipingAddDownloadStateButton.m15871p(true);
                            }
                        } else if (obj2 instanceof AddToLibraryFailedMLEvent) {
                            AddToLibraryFailedMLEvent addToLibraryFailedMLEvent = (AddToLibraryFailedMLEvent) obj2;
                            if (swipingAddDownloadStateButton.m15864i(addToLibraryFailedMLEvent)) {
                                String str2 = addToLibraryFailedMLEvent.f3293a;
                                swipingAddDownloadStateButton.setNewState(0);
                            }
                        } else if (obj2 instanceof RemoveOfflineAvailableMLAction.C13328a) {
                            RemoveOfflineAvailableMLAction.C13328a c13328a = (RemoveOfflineAvailableMLAction.C13328a) obj2;
                            if (swipingAddDownloadStateButton.m15864i(c13328a) || swipingAddDownloadStateButton.m15863h(c13328a)) {
                                String str3 = c13328a.f3293a;
                                swipingAddDownloadStateButton.setNewState(4);
                            }
                        } else if (obj2 instanceof RemoveOfflineAvailableSuccessMLEvent) {
                            SwipingAddDownloadStateButton.m15858c(swipingAddDownloadStateButton, (RemoveOfflineAvailableSuccessMLEvent) obj2);
                        } else if (obj2 instanceof RemoveOfflineAvailableMLAction.RemoveOfflineAvailableFailedMLEvent) {
                            RemoveOfflineAvailableMLAction.RemoveOfflineAvailableFailedMLEvent removeOfflineAvailableFailedMLEvent = (RemoveOfflineAvailableMLAction.RemoveOfflineAvailableFailedMLEvent) obj2;
                            if (swipingAddDownloadStateButton.m15864i(removeOfflineAvailableFailedMLEvent) || swipingAddDownloadStateButton.m15863h(removeOfflineAvailableFailedMLEvent)) {
                                String str4 = removeOfflineAvailableFailedMLEvent.f3293a;
                                swipingAddDownloadStateButton.setNewState(3);
                            }
                        } else if (obj2 instanceof RemoveFromLibraryMLAction.RemoveFromLibraryStartMLEvent) {
                            RemoveFromLibraryMLAction.RemoveFromLibraryStartMLEvent removeFromLibraryStartMLEvent = (RemoveFromLibraryMLAction.RemoveFromLibraryStartMLEvent) obj2;
                            if (swipingAddDownloadStateButton.m15864i(removeFromLibraryStartMLEvent) || swipingAddDownloadStateButton.m15863h(removeFromLibraryStartMLEvent)) {
                                String str5 = removeFromLibraryStartMLEvent.f3293a;
                                swipingAddDownloadStateButton.setState(6);
                                swipingAddDownloadStateButton.setNewState(4);
                            }
                        } else if (obj2 instanceof RemoveFromLibrarySuccessMLEvent) {
                            SwipingAddDownloadStateButton.m15857b(swipingAddDownloadStateButton, (RemoveFromLibrarySuccessMLEvent) obj2);
                        } else if (obj2 instanceof RemoveFromLibraryFailedMLEvent) {
                            RemoveFromLibraryFailedMLEvent removeFromLibraryFailedMLEvent = (RemoveFromLibraryFailedMLEvent) obj2;
                            if (swipingAddDownloadStateButton.m15864i(removeFromLibraryFailedMLEvent) || swipingAddDownloadStateButton.m15863h(removeFromLibraryFailedMLEvent)) {
                                String str6 = removeFromLibraryFailedMLEvent.f3293a;
                                swipingAddDownloadStateButton.setNewState(1);
                            }
                        } else if (obj2 instanceof AddToLibraryMLAction.AddToLibraryStartMLEvent) {
                            AddToLibraryMLAction.AddToLibraryStartMLEvent addToLibraryStartMLEvent = (AddToLibraryMLAction.AddToLibraryStartMLEvent) obj2;
                            if (swipingAddDownloadStateButton.m15864i(addToLibraryStartMLEvent)) {
                                swipingAddDownloadStateButton.setState(6);
                                String str7 = addToLibraryStartMLEvent.f3293a;
                                swipingAddDownloadStateButton.setNewState(4);
                            }
                        } else {
                            C4060K.m6151c(Log.d("SwipingAddDownloadStateButton", "No handling event. Id: " + c4592d.f15519a + " data: " + obj2));
                        }
                        return Unit.f64582a;
                    }
                }
                int i12 = SwipingAddDownloadStateButton.f41849L;
                return Unit.f64582a;
            }
        }

        public C11588b(Continuation<? super C11588b> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C11588b c11588b = SwipingAddDownloadStateButton.this.new C11588b(continuation);
            c11588b.f41866b = obj;
            return c11588b;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11588b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f41865a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f41866b;
                C4594f.f15522a.getClass();
                C4873k0 c4873k0 = C4594f.f15532k;
                a aVar = new a(interfaceC4052G, SwipingAddDownloadStateButton.this);
                this.f41865a = 1;
                if (c4873k0.f16331a.collect(aVar, this) == enumC18475a) {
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

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SwipingAddDownloadStateButton(Context context) {
        this(context, null, 6, 0);
        C19981l.m26525g(context, "context");
    }

    /* JADX INFO: renamed from: b */
    public static final void m15857b(SwipingAddDownloadStateButton swipingAddDownloadStateButton, RemoveFromLibrarySuccessMLEvent removeFromLibrarySuccessMLEvent) {
        LibraryAttributes libraryAttributes;
        LibraryAttributes libraryAttributes2;
        if (swipingAddDownloadStateButton.m15864i(removeFromLibrarySuccessMLEvent) || swipingAddDownloadStateButton.m15863h(removeFromLibrarySuccessMLEvent)) {
            String str = removeFromLibrarySuccessMLEvent.f3293a;
            MediaEntity mediaEntity = swipingAddDownloadStateButton.item;
            if (mediaEntity != null && (libraryAttributes2 = mediaEntity.getLibraryAttributes()) != null) {
                libraryAttributes2.setInMyLibrary(false);
            }
            MediaEntity mediaEntity2 = swipingAddDownloadStateButton.item;
            if (mediaEntity2 != null && (libraryAttributes = mediaEntity2.getLibraryAttributes()) != null) {
                libraryAttributes.setDownloaded(false);
            }
            MediaEntity mediaEntity3 = swipingAddDownloadStateButton.item;
            if (mediaEntity3 != null) {
                mediaEntity3.setPersistentId(0L);
            }
            swipingAddDownloadStateButton.setActionEnabled(0);
            swipingAddDownloadStateButton.setNewState(0);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m15858c(SwipingAddDownloadStateButton swipingAddDownloadStateButton, RemoveOfflineAvailableSuccessMLEvent removeOfflineAvailableSuccessMLEvent) {
        LibraryAttributes libraryAttributes;
        LibraryAttributes libraryAttributes2;
        if (swipingAddDownloadStateButton.m15864i(removeOfflineAvailableSuccessMLEvent) || swipingAddDownloadStateButton.m15863h(removeOfflineAvailableSuccessMLEvent)) {
            String str = removeOfflineAvailableSuccessMLEvent.f3293a;
            MediaEntity mediaEntity = swipingAddDownloadStateButton.item;
            if (mediaEntity != null && (libraryAttributes2 = mediaEntity.getLibraryAttributes()) != null) {
                libraryAttributes2.setInMyLibrary(true);
            }
            MediaEntity mediaEntity2 = swipingAddDownloadStateButton.item;
            if (mediaEntity2 != null && (libraryAttributes = mediaEntity2.getLibraryAttributes()) != null) {
                libraryAttributes.setDownloaded(false);
            }
            MediaEntity mediaEntity3 = swipingAddDownloadStateButton.item;
            if (mediaEntity3 instanceof Album) {
                LibraryAttributes libraryAttributes3 = mediaEntity3 != null ? mediaEntity3.getLibraryAttributes() : null;
                AlbumLibraryAttributes albumLibraryAttributes = libraryAttributes3 instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes3 : null;
                if (albumLibraryAttributes != null) {
                    albumLibraryAttributes.setDownloadedItemCount(0);
                }
            }
            swipingAddDownloadStateButton.setActionEnabled(1);
            swipingAddDownloadStateButton.setNewState(1);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m15859d(SwipingAddDownloadStateButton button, int i10, int i11, long j10) {
        C19981l.m26525g(button, "button");
        if (button.binding == null) {
            button.binding = C8878g.m11715d(LayoutInflater.from(button.getContext()), button.getBindingLayoutId(), button, true, C8878g.f31039b);
        }
        Handler handler = button.getHandler();
        if (handler != null) {
            handler.post(new RunnableC2547B2(button, 2));
        }
        button.setIsEditMode(false);
        button.setAddMusicToPlaylistMode(false);
        button.setIsItemSelected(false);
        button.setPosition(0);
        button.setIsShowOffYourPlaylistMode(false);
        button.setSwipingActionSupported(false);
        button.setButtonDownloadState(i10);
        button.setContentType(i11);
        button.setPersistentId(j10);
    }

    private final InterfaceC25925k<MediaLibrary.MediaLibraryState> getLibraryStateObserver() {
        return new C11587a();
    }

    private final InterfaceC23302c getProgressListener() {
        if (this.f41854d == null) {
            this.f41854d = new C12121a(new WeakReference(this));
        }
        return this.f41854d;
    }

    private final void setActionEnabled(int currentState) {
        ViewDataBinding viewDataBinding = this.binding;
        if (viewDataBinding != null) {
            viewDataBinding.mo11688j0(C13449BR.isActionDisabled, Boolean.valueOf(currentState == 6));
        }
    }

    private final void setAddMusicToPlaylistMode(boolean isAddToPlaylist) {
        ViewDataBinding viewDataBinding = this.binding;
        if (viewDataBinding != null) {
            viewDataBinding.mo11688j0(13, Boolean.valueOf(isAddToPlaylist));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setBindingComponent$lambda$0(SwipingAddDownloadStateButton swipingAddDownloadStateButton) {
        MediaEntity mediaEntity = swipingAddDownloadStateButton.item;
        if (!(mediaEntity instanceof Song)) {
            swipingAddDownloadStateButton.m15871p(false);
        } else {
            C19981l.m26523e(mediaEntity, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
            swipingAddDownloadStateButton.m15872q((Song) mediaEntity);
        }
    }

    private final void setEnableButton(boolean enable) {
        if (enable == this.f41855e) {
            return;
        }
        if (enable) {
            mo15862g();
        } else {
            mo15860e();
        }
        this.f41855e = enable;
    }

    private final void setIsEditMode(boolean isEditMode) {
        ViewDataBinding viewDataBinding = this.binding;
        if (viewDataBinding != null) {
            viewDataBinding.mo11688j0(219, Boolean.valueOf(isEditMode));
        }
    }

    private final void setPosition(int position) {
        ViewDataBinding viewDataBinding = this.binding;
        if (viewDataBinding != null) {
            viewDataBinding.mo11688j0(336, Integer.valueOf(position));
        }
    }

    private final void setProgress(float progress) {
        ViewDataBinding viewDataBinding = this.binding;
        if (viewDataBinding != null) {
            viewDataBinding.mo11688j0(C13449BR.progress, Float.valueOf(progress));
        }
    }

    /* JADX INFO: renamed from: f */
    public void mo15861f() {
        setNewState(2);
    }

    public final ViewDataBinding getBinding() {
        return this.binding;
    }

    public abstract int getBindingLayoutId();

    public final int getCurrentState() {
        return this.currentState;
    }

    @Override // android.view.View
    public Handler getHandler() {
        if (this.f41858h == null) {
            this.f41858h = new Handler(Looper.getMainLooper());
        }
        return this.f41858h;
    }

    public final MediaEntity getItem() {
        return this.item;
    }

    public final MediaEntity getMediaEntity() {
        return this.item;
    }

    public final InterfaceC9131C getParentLifecycleOwner() {
        return C2859a.m4704b(this);
    }

    /* JADX INFO: renamed from: h */
    public final boolean m15863h(C1040b c1040b) {
        MediaEntity mediaEntity;
        Long collectionPersistentId;
        MediaEntity mediaEntity2 = this.item;
        if (mediaEntity2 == null) {
            return false;
        }
        if ((mediaEntity2 != null && (collectionPersistentId = mediaEntity2.getCollectionPersistentId()) != null && collectionPersistentId.longValue() == 0) || (mediaEntity = this.item) == null) {
            return false;
        }
        long j10 = c1040b.f3294b;
        Long collectionPersistentId2 = mediaEntity.getCollectionPersistentId();
        return collectionPersistentId2 != null && j10 == collectionPersistentId2.longValue();
    }

    /* JADX INFO: renamed from: i */
    public final boolean m15864i(C1040b c1040b) {
        Long persistentId;
        MediaEntity mediaEntity = this.item;
        if (mediaEntity == null) {
            return false;
        }
        long j10 = c1040b.f3294b;
        if (j10 != 0 && mediaEntity != null && (persistentId = mediaEntity.getPersistentId()) != null && j10 == persistentId.longValue()) {
            return true;
        }
        String str = c1040b.f3293a;
        if (str == null) {
            return false;
        }
        MediaEntity mediaEntity2 = this.item;
        return C19981l.m26521c(str, mediaEntity2 != null ? mediaEntity2.getId() : null);
    }

    /* JADX INFO: renamed from: j */
    public final void m15865j() {
        setEnableButton(true);
    }

    /* JADX INFO: renamed from: k */
    public final void m15866k() {
        if (this.f41862x) {
            return;
        }
        try {
            if (!C20390b.m26863b().m26866e(this)) {
                C20390b.m26863b().m26871j(0, this, false);
            }
            this.f41862x = true;
        } catch (Exception unused) {
            this.f41862x = false;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m15867l(MediaEntity mediaEntity, float f10) {
        Attributes attributes;
        if (mediaEntity != null && (attributes = mediaEntity.getAttributes()) != null) {
            attributes.setDownloadProgress(Float.valueOf(f10));
        }
        setProgress(f10);
    }

    /* JADX INFO: renamed from: m */
    public final void m15868m() {
        C6877d c6877d = this.f41863y;
        if (c6877d == null || !C4054H.m6148g(c6877d)) {
            C7858c c7858c = C4087Y.f13770a;
            C6877d c6877dM6142a = C4054H.m6142a(C6890q.f23247a.plus(C4130u0.m6259c()));
            this.f41863y = c6877dM6142a;
            this.f41850H = C4101g.m6221c(c6877dM6142a, null, null, new C11588b(null), 3);
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m15869n() {
        try {
            C4059J0 c4059j0 = this.f41850H;
            if (c4059j0 != null) {
                c4059j0.mo6132a(null);
            }
            this.f41850H = null;
            C6877d c6877d = this.f41863y;
            if (c6877d != null) {
                C4054H.m6145d(c6877d, null);
            }
            this.f41863y = null;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m15870o() {
        try {
            if (C20390b.m26863b().m26866e(this)) {
                C20390b.m26863b().m26873l(this);
            }
        } catch (Exception unused) {
        } finally {
            this.f41862x = false;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        m15866k();
        m15868m();
        Objects.toString(getParentLifecycleOwner());
        InterfaceC9131C parentLifecycleOwner = getParentLifecycleOwner();
        if (parentLifecycleOwner != null && this.f41859j == null) {
            this.f41860k = new C11503G0(this, 0);
            MediatorLiveData<C11590T0<MediaEntity>> mediatorLiveData = new MediatorLiveData<>();
            C11503G0 c11503g0 = this.f41860k;
            if (c11503g0 != null) {
                mediatorLiveData.observe(parentLifecycleOwner, c11503g0);
            }
            this.f41859j = mediatorLiveData;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        MediatorLiveData<C11590T0<MediaEntity>> mediatorLiveData;
        C11503G0 c11503g0;
        MediatorLiveData<C11590T0<MediaEntity>> mediatorLiveData2;
        super.onDetachedFromWindow();
        m15870o();
        m15869n();
        this.item = null;
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.f41858h = null;
        if (getParentLifecycleOwner() != null && (c11503g0 = this.f41860k) != null && (mediatorLiveData2 = this.f41859j) != null) {
            mediatorLiveData2.removeObserver(c11503g0);
        }
        AbstractC9138H<MediaApiResponse> abstractC9138H = this.f41861l;
        if (abstractC9138H != null && (mediatorLiveData = this.f41859j) != null) {
            mediatorLiveData.removeSource(abstractC9138H);
        }
        this.f41861l = null;
        this.f41859j = null;
        this.f41860k = null;
        C12121a c12121a = this.f41854d;
        if (c12121a != null) {
            C12357a.m16325u(c12121a);
        }
        this.f41854d = null;
        C0135a c0135a = this.f41857g;
        if (c0135a != null) {
            c0135a.dispose();
        }
        this.f41857g = null;
        ViewDataBinding viewDataBinding = this.binding;
        if (viewDataBinding != null) {
            viewDataBinding.m11690k0();
        }
        this.binding = null;
        WeakReference<C23304e> weakReference = this.f41856f;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f41856f = null;
    }

    public final void onEventMainThread(AddDownloadStateButtonLoadingEvent e10) {
        C19981l.m26525g(e10, "e");
        if (isAttachedToWindow() && m15864i(e10)) {
            setState(4);
        }
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i10) {
        super.onWindowVisibilityChanged(i10);
        if (i10 != 0) {
            C12121a c12121a = this.f41854d;
            if (c12121a != null) {
                C12357a.m16325u(c12121a);
            }
            this.f41854d = null;
            m15869n();
            m15870o();
            Handler handler = getHandler();
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
            this.f41858h = null;
            C0135a c0135a = this.f41857g;
            if (c0135a != null) {
                c0135a.dispose();
            }
            this.f41857g = null;
            return;
        }
        m15866k();
        m15868m();
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null || !((C10503a) mediaLibraryM15114d0).isReady()) {
            if (this.f41857g == null) {
                this.f41857g = new C0135a();
            }
            C0135a c0135a2 = this.f41857g;
            if (c0135a2 != null) {
                c0135a2.mo316c(C1369o.m2315l(null, getLibraryStateObserver()).m32279j(new C2505j(), new C11497D0().m15767a()));
            }
        } else {
            setEnableButton(true);
        }
        if (this.f41854d == null) {
            this.f41854d = new C12121a(new WeakReference(this));
        }
        C12357a.m16325u(this.f41854d);
        C12121a c12121a2 = this.f41854d;
        if (c12121a2 != null) {
            C12357a.m16321q(c12121a2);
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m15871p(boolean z10) {
        String id2;
        MediaEntity song;
        MediatorLiveData<C11590T0<MediaEntity>> mediatorLiveData;
        MediatorLiveData<C11590T0<MediaEntity>> mediatorLiveData2;
        String id3;
        MediaEntity mediaEntity = this.item;
        if (mediaEntity != null) {
            mediaEntity.getId();
        }
        Objects.toString(Thread.currentThread());
        MediaEntity mediaEntity2 = this.item;
        if (!(mediaEntity2 instanceof Song) || z10) {
            if (mediaEntity2 instanceof Album) {
                if (mediaEntity2 == null || (id3 = mediaEntity2.getId()) == null) {
                    return;
                } else {
                    song = new Album(id3);
                }
            } else if (mediaEntity2 == null || (id2 = mediaEntity2.getId()) == null) {
                return;
            } else {
                song = new Song(id2);
            }
            MediaApiQueryCmd mediaApiQueryCmdBuild = new MediaApiQueryCmd.Builder().forEntity(song).withSources(C10075n.m14383q0(new Integer[]{1, 2})).withMergeStrategy(C10075n.m14383q0(new Integer[]{1, 2})).build();
            AbstractC9138H<MediaApiResponse> abstractC9138H = this.f41861l;
            if (abstractC9138H != null && (mediatorLiveData2 = this.f41859j) != null) {
                mediatorLiveData2.removeSource(abstractC9138H);
            }
            AbstractC9138H<MediaApiResponse> abstractC9138HQueryEntity = MediaApiRepositoryHolder.INSTANCE.getInstance().queryEntity(mediaApiQueryCmdBuild);
            this.f41861l = abstractC9138HQueryEntity;
            if (abstractC9138HQueryEntity == null || (mediatorLiveData = this.f41859j) == null) {
                return;
            }
            mediatorLiveData.addSource(abstractC9138HQueryEntity, new SwipingAddDownloadStateButton$sam$androidx_lifecycle_Observer$0(new C0314f0(this, 4)));
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m15872q(MediaEntity mediaEntity) {
        LibraryAttributes libraryAttributes;
        LibraryAttributes libraryAttributes2;
        Integer trackCount;
        mediaEntity.getTitle();
        mediaEntity.getId();
        mediaEntity.getPersistentId();
        MediaEntity mediaEntity2 = this.item;
        if (!(mediaEntity2 instanceof Album)) {
            C12357a.f44236a.getClass();
            int iM16313i = C12357a.m16313i(mediaEntity2);
            MediaEntity mediaEntity3 = this.item;
            if (mediaEntity3 != null) {
                mediaEntity3.getTitle();
            }
            MediaEntity mediaEntity4 = this.item;
            if (mediaEntity4 != null) {
                mediaEntity4.getPersistentId();
            }
            MediaEntity mediaEntity5 = this.item;
            if (mediaEntity5 != null && (libraryAttributes2 = mediaEntity5.getLibraryAttributes()) != null) {
                libraryAttributes2.getInMyLibrary();
            }
            MediaEntity mediaEntity6 = this.item;
            if (mediaEntity6 != null && (libraryAttributes = mediaEntity6.getLibraryAttributes()) != null) {
                libraryAttributes.getIsDownloaded();
            }
            setNewState(iM16313i);
            return;
        }
        LibraryAttributes libraryAttributes3 = mediaEntity.getLibraryAttributes();
        int i10 = 0;
        boolean zIsDownloaded = libraryAttributes3 != null ? libraryAttributes3.getIsDownloaded() : false;
        LibraryAttributes libraryAttributes4 = mediaEntity.getLibraryAttributes();
        boolean z10 = libraryAttributes4 != null && libraryAttributes4.getActionButtonState() == 2;
        LibraryAttributes libraryAttributes5 = mediaEntity.getLibraryAttributes();
        AlbumLibraryAttributes albumLibraryAttributes = libraryAttributes5 instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes5 : null;
        int libraryItemCount = albumLibraryAttributes != null ? albumLibraryAttributes.getLibraryItemCount() : 0;
        LibraryAttributes libraryAttributes6 = mediaEntity.getLibraryAttributes();
        AlbumLibraryAttributes albumLibraryAttributes2 = libraryAttributes6 instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes6 : null;
        int downloadedItemCount = albumLibraryAttributes2 != null ? albumLibraryAttributes2.getDownloadedItemCount() : 0;
        Attributes attributes = mediaEntity.getAttributes();
        int iIntValue = (attributes == null || (trackCount = attributes.getTrackCount()) == null) ? 0 : trackCount.intValue();
        LibraryAttributes libraryAttributes7 = mediaEntity.getLibraryAttributes();
        boolean z11 = libraryAttributes7 != null && libraryAttributes7.getActionButtonState() == 4;
        boolean z12 = zIsDownloaded || (libraryItemCount > 0 && downloadedItemCount > 0 && libraryItemCount == downloadedItemCount && libraryItemCount < iIntValue);
        boolean z13 = zIsDownloaded || (downloadedItemCount > 0 && downloadedItemCount == iIntValue && libraryItemCount == iIntValue);
        boolean z14 = libraryItemCount > 0 && iIntValue > 0 && libraryItemCount < iIntValue;
        boolean z15 = libraryItemCount > 0 && iIntValue > 0 && libraryItemCount == iIntValue;
        if (z13 || z12) {
            i10 = 3;
        } else if (z10) {
            i10 = 2;
        } else if (z14 || z15) {
            i10 = 1;
        } else if (z11) {
            i10 = 4;
        }
        MediaEntity mediaEntity7 = this.item;
        if (mediaEntity7 != null) {
            mediaEntity7.getTitle();
        }
        MediaEntity mediaEntity8 = this.item;
        if (mediaEntity8 != null) {
            mediaEntity8.getId();
        }
        MediaEntity mediaEntity9 = this.item;
        if (mediaEntity9 != null) {
            mediaEntity9.getPersistentId();
        }
        LibraryAttributes libraryAttributes8 = mediaEntity.getLibraryAttributes();
        if (libraryAttributes8 != null) {
            libraryAttributes8.getInMyLibrary();
        }
        setNewState(i10);
    }

    public final void setButtonDownloadState(int buttonDownloadState) {
        ViewDataBinding viewDataBinding = this.binding;
        if (viewDataBinding != null) {
            viewDataBinding.mo11688j0(56, Integer.valueOf(buttonDownloadState));
        }
    }

    public final void setContentType(int contentType) {
        ViewDataBinding viewDataBinding = this.binding;
        if (viewDataBinding != null) {
            viewDataBinding.mo11688j0(93, Integer.valueOf(contentType));
        }
    }

    public final void setCurrentState(int i10) {
        this.currentState = i10;
    }

    public void setDownloading(boolean isDownloading) {
        if (isDownloading) {
            setNewState(2);
            return;
        }
        C12121a c12121a = this.f41854d;
        if (c12121a != null) {
            C12357a.m16325u(c12121a);
        }
        this.f41854d = null;
    }

    public final void setIsItemSelected(boolean isItemSelected) {
        ViewDataBinding viewDataBinding = this.binding;
        if (viewDataBinding != null) {
            viewDataBinding.mo11688j0(C13449BR.isItemSelected, Boolean.valueOf(isItemSelected));
        }
    }

    public final void setIsShowOffYourPlaylistMode(boolean isShowOffYourPlaylistMode) {
        ViewDataBinding viewDataBinding = this.binding;
        if (viewDataBinding != null) {
            viewDataBinding.mo11688j0(C13449BR.isShowOffYourPlaylistMode, Boolean.valueOf(isShowOffYourPlaylistMode));
        }
    }

    public final void setLoading(boolean isLoading) {
        ViewDataBinding viewDataBinding = this.binding;
        if (viewDataBinding != null) {
            viewDataBinding.mo11688j0(C13449BR.progress, Float.valueOf(-1.0f));
        }
        setNewState(2);
    }

    public final void setMediaEntity(MediaEntity entity) {
        Long persistentId;
        LibraryAttributes libraryAttributes;
        LibraryAttributes libraryAttributes2;
        this.item = entity;
        if (entity != null) {
            entity.getTitle();
        }
        if (entity != null) {
            entity.getId();
        }
        if (entity != null) {
            entity.getPersistentId();
        }
        if (entity != null && (libraryAttributes2 = entity.getLibraryAttributes()) != null) {
            libraryAttributes2.getInMyLibrary();
        }
        if (entity != null && (libraryAttributes = entity.getLibraryAttributes()) != null) {
            libraryAttributes.getIsDownloaded();
        }
        ViewDataBinding viewDataBinding = this.binding;
        if (viewDataBinding != null) {
            viewDataBinding.mo11688j0(320, Long.valueOf((entity == null || (persistentId = entity.getPersistentId()) == null) ? 0L : persistentId.longValue()));
        }
    }

    public final void setNewState(int newState) {
        Long persistentId;
        LibraryAttributes libraryAttributes;
        MediaEntity mediaEntity = this.item;
        if (mediaEntity != null) {
            mediaEntity.getTitle();
        }
        MediaEntity mediaEntity2 = this.item;
        if (mediaEntity2 != null && (libraryAttributes = mediaEntity2.getLibraryAttributes()) != null) {
            libraryAttributes.getInMyLibrary();
        }
        setActionEnabled(this.currentState);
        ViewDataBinding viewDataBinding = this.binding;
        if (viewDataBinding != null) {
            MediaEntity mediaEntity3 = this.item;
            viewDataBinding.mo11688j0(320, Long.valueOf((mediaEntity3 == null || (persistentId = mediaEntity3.getPersistentId()) == null) ? 0L : persistentId.longValue()));
        }
        setButtonDownloadState(newState);
        this.currentState = newState;
    }

    public final void setPersistentId(long persistentId) {
        ViewDataBinding viewDataBinding = this.binding;
        if (viewDataBinding != null) {
            viewDataBinding.mo11688j0(320, Long.valueOf(persistentId));
        }
    }

    public final void setState(int state) {
        Long persistentId;
        Long persistentId2;
        int i10 = this.currentState;
        long jLongValue = 0;
        if (i10 == state) {
            setActionEnabled(i10);
            ViewDataBinding viewDataBinding = this.binding;
            if (viewDataBinding != null) {
                MediaEntity mediaEntity = this.item;
                if (mediaEntity != null && (persistentId2 = mediaEntity.getPersistentId()) != null) {
                    jLongValue = persistentId2.longValue();
                }
                viewDataBinding.mo11688j0(320, Long.valueOf(jLongValue));
                return;
            }
            return;
        }
        this.currentState = state;
        boolean z10 = false;
        if (state != 1) {
            if (state == 2) {
                setDownloading(true);
                setClickable(false);
            } else if (state == 3) {
                setLoading(false);
                setDownloading(false);
                setClickable(false);
            } else if (state != 4) {
                setClickable(false);
            } else {
                setLoading(true);
                setClickable(true);
            }
            z10 = true;
        } else {
            setLoading(false);
            setDownloading(false);
        }
        setActionEnabled(this.currentState);
        ViewDataBinding viewDataBinding2 = this.binding;
        if (viewDataBinding2 != null) {
            MediaEntity mediaEntity2 = this.item;
            if (mediaEntity2 != null && (persistentId = mediaEntity2.getPersistentId()) != null) {
                jLongValue = persistentId.longValue();
            }
            viewDataBinding2.mo11688j0(320, Long.valueOf(jLongValue));
        }
        MediaEntity mediaEntity3 = this.item;
        if ((mediaEntity3 instanceof Album) || (mediaEntity3 instanceof Playlist)) {
            ViewDataBinding viewDataBinding3 = this.binding;
            if (viewDataBinding3 != null) {
                viewDataBinding3.mo11688j0(C13449BR.isTrackActionVisible, Boolean.TRUE);
            }
            setClickable(true);
            return;
        }
        ViewDataBinding viewDataBinding4 = this.binding;
        if (viewDataBinding4 != null) {
            viewDataBinding4.mo11688j0(C13449BR.isTrackActionVisible, Boolean.valueOf(z10));
        }
    }

    public final void setSwipingActionSupported(boolean isSwipingSupported) {
        ViewDataBinding viewDataBinding = this.binding;
        if (viewDataBinding != null) {
            viewDataBinding.mo11688j0(C13449BR.isSwipingActionSupported, Boolean.valueOf(isSwipingSupported));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SwipingAddDownloadStateButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        C19981l.m26525g(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwipingAddDownloadStateButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C19981l.m26525g(context, "context");
        this.currentState = 100;
        this.f41855e = true;
        if (context instanceof BaseActivity) {
            this.f41856f = new WeakReference<>(((BaseActivity) context).f42357q0);
        }
        setFocusable(true);
    }

    public final void onEventMainThread(AddDownloadStateButtonDownloadedEvent e10) {
        Attributes attributes;
        C19981l.m26525g(e10, "e");
        if (isAttachedToWindow() && m15864i(e10)) {
            MediaEntity mediaEntity = this.item;
            if (mediaEntity != null && (attributes = mediaEntity.getAttributes()) != null) {
                attributes.setDownloadProgress(Float.valueOf(-1.0f));
            }
            setState(3);
        }
    }

    public final void onEventMainThread(AddDownloadStateButtonDownloadEvent e10) {
        C19981l.m26525g(e10, "e");
        if (isAttachedToWindow() && m15864i(e10)) {
            setState(1);
        }
    }

    public /* synthetic */ SwipingAddDownloadStateButton(Context context, AttributeSet attributeSet, int i10, int i11) {
        this(context, (i10 & 2) != 0 ? null : attributeSet, 0);
    }

    public final void onEventMainThread(AddDownloadStateButtonDownloadingEvent e10) {
        C19981l.m26525g(e10, "e");
        if (isAttachedToWindow() && m15864i(e10)) {
            setState(2);
        }
    }

    public final void onEventMainThread(DownloadServiceProgressAvailableEvent event) throws Throwable {
        InterfaceC0870b<InterfaceC23302c, Boolean> interfaceC0870bM16328a;
        MediaEntity mediaEntity;
        C19981l.m26525g(event, "event");
        if (!isAttachedToWindow() || (interfaceC0870bM16328a = event.m16328a()) == null || (mediaEntity = this.item) == null) {
            return;
        }
        try {
            InterfaceC23302c progressListener = getProgressListener();
            if (progressListener != null) {
                C12357a.f44236a.getClass();
                Long persistentId = mediaEntity.getPersistentId();
                interfaceC0870bM16328a.mo1534a(Boolean.valueOf(persistentId == null || persistentId.longValue() != 0), progressListener);
                Unit unit = Unit.f64582a;
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static /* synthetic */ void getCurrentState$annotations() {
    }

    /* JADX INFO: renamed from: e */
    public void mo15860e() {
    }

    /* JADX INFO: renamed from: g */
    public void mo15862g() {
    }
}
