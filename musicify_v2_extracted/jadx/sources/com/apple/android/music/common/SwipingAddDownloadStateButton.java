package com.apple.android.music.common;

import J3.C1344j;
import J4.B2;
import Nj.C1699g;
import Nj.C1727u0;
import Qj.InterfaceC1833h;
import Uj.C2505d;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MediatorLiveData;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.event.AddDownloadStateButtonDownloadEvent;
import com.apple.android.music.common.event.AddDownloadStateButtonDownloadedEvent;
import com.apple.android.music.common.event.AddDownloadStateButtonDownloadingEvent;
import com.apple.android.music.common.event.AddDownloadStateButtonLoadingEvent;
import com.apple.android.music.common.views.C3528a;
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
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.queue.LookupType;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.lang.ref.WeakReference;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H$¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u0010J\u0015\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u0010J\u0015\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u0010J\u0017\u0010\u0019\u001a\u00020\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u0006¢\u0006\u0004\b\u001f\u0010\u001dJ\u0015\u0010\"\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\fH\u0014¢\u0006\u0004\b%\u0010\u0010J\u0017\u0010'\u001a\u00020\u000e2\b\b\u0001\u0010&\u001a\u00020\u0006¢\u0006\u0004\b'\u0010\u001dJ\u0019\u0010)\u001a\u00020\u000e2\b\b\u0001\u0010(\u001a\u00020\u0006H\u0004¢\u0006\u0004\b)\u0010\u001dJ\u0015\u0010,\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-J\u0015\u0010,\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020.¢\u0006\u0004\b,\u0010/J\u0015\u0010,\u001a\u00020\u000e2\u0006\u0010+\u001a\u000200¢\u0006\u0004\b,\u00101J\u0015\u0010,\u001a\u00020\u000e2\u0006\u0010+\u001a\u000202¢\u0006\u0004\b,\u00103J\u0015\u0010,\u001a\u00020\u000e2\u0006\u00105\u001a\u000204¢\u0006\u0004\b,\u00106J\u000f\u00108\u001a\u0004\u0018\u000107¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b:\u0010;J\u0011\u0010=\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\b=\u0010>J\u0017\u0010@\u001a\u00020\u000e2\u0006\u0010?\u001a\u00020\fH\u0002¢\u0006\u0004\b@\u0010\u0010J\u0017\u0010C\u001a\u00020\u000e2\u0006\u0010B\u001a\u00020AH\u0002¢\u0006\u0004\bC\u0010DJ\u0017\u0010F\u001a\u00020\u000e2\u0006\u0010E\u001a\u00020\fH\u0002¢\u0006\u0004\bF\u0010\u0010J\u0017\u0010H\u001a\u00020\u000e2\u0006\u0010G\u001a\u00020\u0006H\u0002¢\u0006\u0004\bH\u0010\u001dJ\u0017\u0010J\u001a\u00020\u000e2\u0006\u0010I\u001a\u00020\fH\u0002¢\u0006\u0004\bJ\u0010\u0010J\u0017\u0010L\u001a\u00020\u000e2\u0006\u0010K\u001a\u00020\u0006H\u0002¢\u0006\u0004\bL\u0010\u001dJ\u0011\u0010N\u001a\u0004\u0018\u00010MH\u0002¢\u0006\u0004\bN\u0010OR(\u0010T\u001a\u0004\u0018\u00010\u00172\b\u0010P\u001a\u0004\u0018\u00010\u00178\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010;R(\u0010Z\u001a\u0004\u0018\u00010U2\b\u0010P\u001a\u0004\u0018\u00010U8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR(\u0010K\u001a\u00020\u00068\u0004@\u0004X\u0085\u000e¢\u0006\u0018\n\u0004\b[\u0010\\\u0012\u0004\b_\u0010`\u001a\u0004\b]\u0010\u000b\"\u0004\b^\u0010\u001dR\u001a\u0010e\u001a\b\u0012\u0004\u0012\u00020b0a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bc\u0010d¨\u0006f"}, d2 = {"Lcom/apple/android/music/common/SwipingAddDownloadStateButton;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "getBindingLayoutId", "()I", "", "isItemSelected", "", "setIsItemSelected", "(Z)V", "isShowOffYourPlaylistMode", "setIsShowOffYourPlaylistMode", "isLoading", "setLoading", "isSwipingSupported", "setSwipingActionSupported", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "entity", "setMediaEntity", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "buttonDownloadState", "setButtonDownloadState", "(I)V", "contentType", "setContentType", "", "persistentId", "setPersistentId", "(J)V", "isDownloading", "setDownloading", "newState", "setNewState", "state", "setState", "Lcom/apple/android/music/common/event/AddDownloadStateButtonLoadingEvent;", "e", "onEventMainThread", "(Lcom/apple/android/music/common/event/AddDownloadStateButtonLoadingEvent;)V", "Lcom/apple/android/music/common/event/AddDownloadStateButtonDownloadedEvent;", "(Lcom/apple/android/music/common/event/AddDownloadStateButtonDownloadedEvent;)V", "Lcom/apple/android/music/common/event/AddDownloadStateButtonDownloadEvent;", "(Lcom/apple/android/music/common/event/AddDownloadStateButtonDownloadEvent;)V", "Lcom/apple/android/music/common/event/AddDownloadStateButtonDownloadingEvent;", "(Lcom/apple/android/music/common/event/AddDownloadStateButtonDownloadingEvent;)V", "Lcom/apple/android/music/download/events/DownloadServiceProgressAvailableEvent;", "event", "(Lcom/apple/android/music/download/events/DownloadServiceProgressAvailableEvent;)V", "Landroidx/lifecycle/C;", "getParentLifecycleOwner", "()Landroidx/lifecycle/C;", "getMediaEntity", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Landroid/os/Handler;", "getHandler", "()Landroid/os/Handler;", "enable", "setEnableButton", "", "progress", "setProgress", "(F)V", "isEditMode", "setIsEditMode", "position", "setPosition", "isAddToPlaylist", "setAddMusicToPlaylistMode", "currentState", "setActionEnabled", "Lt8/c;", "getProgressListener", "()Lt8/c;", "value", CarrierLinkQueryParameters.ADAM_ID, "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getItem", LookupType.ITEM, "Landroidx/databinding/ViewDataBinding;", "b", "Landroidx/databinding/ViewDataBinding;", "getBinding", "()Landroidx/databinding/ViewDataBinding;", "binding", "c", "I", "getCurrentState", "setCurrentState", "getCurrentState$annotations", "()V", "Lzh/k;", "Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;", "getLibraryStateObserver", "()Lzh/k;", "libraryStateObserver", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class SwipingAddDownloadStateButton extends FrameLayout {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final /* synthetic */ int f40662L = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public Nj.J0 f40663H;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public MediaEntity item;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public ViewDataBinding binding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public int currentState;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C3528a f40667d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f40668e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public WeakReference<p398t8.e> f40669f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Ah.a f40670g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Handler f40671h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public MediatorLiveData<T0<MediaEntity>> f40672j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public G0 f40673k;
    public androidx.lifecycle.H<MediaApiResponse> l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public volatile boolean f40674x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public C2505d f40675y;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p522zh.k<MediaLibrary.MediaLibraryState> {
        public a() {
        }

        @Override // p522zh.k
        public final void a(Ah.b d10) {
            kotlin.jvm.internal.l.g(d10, "d");
            Ah.a aVar = SwipingAddDownloadStateButton.this.f40670g;
            if (aVar != null) {
                aVar.c(d10);
            }
        }

        @Override // p522zh.k
        public final void b() {
            int i10 = SwipingAddDownloadStateButton.f40662L;
        }

        @Override // p522zh.k
        public final void c(MediaLibrary.MediaLibraryState mediaLibraryState) {
            MediaLibrary.MediaLibraryState mediaLibraryState2 = mediaLibraryState;
            kotlin.jvm.internal.l.g(mediaLibraryState2, "mediaLibraryState");
            if (mediaLibraryState2 == MediaLibrary.MediaLibraryState.INITIALIZED) {
                SwipingAddDownloadStateButton.this.j();
            }
        }

        @Override // p522zh.k
        public final void onError(Throwable e10) {
            kotlin.jvm.internal.l.g(e10, "e");
            int i10 = SwipingAddDownloadStateButton.f40662L;
            e10.toString();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.SwipingAddDownloadStateButton$startListeningLegacyAppEvents$1", f = "SwipingAddDownloadStateButton.kt", l = {639}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f40677a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f40678b;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Nj.G f40680a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ SwipingAddDownloadStateButton f40681b;

            public a(Nj.G g10, SwipingAddDownloadStateButton swipingAddDownloadStateButton) {
                this.f40680a = g10;
                this.f40681b = swipingAddDownloadStateButton;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                P9.d dVar = (P9.d) obj;
                if (Nj.H.g(this.f40680a)) {
                    SwipingAddDownloadStateButton swipingAddDownloadStateButton = this.f40681b;
                    if (swipingAddDownloadStateButton.isAttachedToWindow()) {
                        int i10 = SwipingAddDownloadStateButton.f40662L;
                        int i11 = dVar.f15330a;
                        Object obj2 = dVar.f15331b;
                        Objects.toString(obj2);
                        if (obj2 instanceof AddToLibrarySuccessMLEvent) {
                            AddToLibrarySuccessMLEvent addToLibrarySuccessMLEvent = (AddToLibrarySuccessMLEvent) obj2;
                            if (swipingAddDownloadStateButton.i(addToLibrarySuccessMLEvent)) {
                                String str = addToLibrarySuccessMLEvent.f3287a;
                                swipingAddDownloadStateButton.p(true);
                            }
                        } else if (obj2 instanceof AddToLibraryFailedMLEvent) {
                            AddToLibraryFailedMLEvent addToLibraryFailedMLEvent = (AddToLibraryFailedMLEvent) obj2;
                            if (swipingAddDownloadStateButton.i(addToLibraryFailedMLEvent)) {
                                String str2 = addToLibraryFailedMLEvent.f3287a;
                                swipingAddDownloadStateButton.setNewState(0);
                            }
                        } else if (obj2 instanceof RemoveOfflineAvailableMLAction.a) {
                            RemoveOfflineAvailableMLAction.a aVar = (RemoveOfflineAvailableMLAction.a) obj2;
                            if (swipingAddDownloadStateButton.i(aVar) || swipingAddDownloadStateButton.h(aVar)) {
                                String str3 = aVar.f3287a;
                                swipingAddDownloadStateButton.setNewState(4);
                            }
                        } else if (obj2 instanceof RemoveOfflineAvailableSuccessMLEvent) {
                            SwipingAddDownloadStateButton.c(swipingAddDownloadStateButton, (RemoveOfflineAvailableSuccessMLEvent) obj2);
                        } else if (obj2 instanceof RemoveOfflineAvailableMLAction.RemoveOfflineAvailableFailedMLEvent) {
                            RemoveOfflineAvailableMLAction.RemoveOfflineAvailableFailedMLEvent removeOfflineAvailableFailedMLEvent = (RemoveOfflineAvailableMLAction.RemoveOfflineAvailableFailedMLEvent) obj2;
                            if (swipingAddDownloadStateButton.i(removeOfflineAvailableFailedMLEvent) || swipingAddDownloadStateButton.h(removeOfflineAvailableFailedMLEvent)) {
                                String str4 = removeOfflineAvailableFailedMLEvent.f3287a;
                                swipingAddDownloadStateButton.setNewState(3);
                            }
                        } else if (obj2 instanceof RemoveFromLibraryMLAction.RemoveFromLibraryStartMLEvent) {
                            RemoveFromLibraryMLAction.RemoveFromLibraryStartMLEvent removeFromLibraryStartMLEvent = (RemoveFromLibraryMLAction.RemoveFromLibraryStartMLEvent) obj2;
                            if (swipingAddDownloadStateButton.i(removeFromLibraryStartMLEvent) || swipingAddDownloadStateButton.h(removeFromLibraryStartMLEvent)) {
                                String str5 = removeFromLibraryStartMLEvent.f3287a;
                                swipingAddDownloadStateButton.setState(6);
                                swipingAddDownloadStateButton.setNewState(4);
                            }
                        } else if (obj2 instanceof RemoveFromLibrarySuccessMLEvent) {
                            SwipingAddDownloadStateButton.b(swipingAddDownloadStateButton, (RemoveFromLibrarySuccessMLEvent) obj2);
                        } else if (obj2 instanceof RemoveFromLibraryFailedMLEvent) {
                            RemoveFromLibraryFailedMLEvent removeFromLibraryFailedMLEvent = (RemoveFromLibraryFailedMLEvent) obj2;
                            if (swipingAddDownloadStateButton.i(removeFromLibraryFailedMLEvent) || swipingAddDownloadStateButton.h(removeFromLibraryFailedMLEvent)) {
                                String str6 = removeFromLibraryFailedMLEvent.f3287a;
                                swipingAddDownloadStateButton.setNewState(1);
                            }
                        } else if (obj2 instanceof AddToLibraryMLAction.AddToLibraryStartMLEvent) {
                            AddToLibraryMLAction.AddToLibraryStartMLEvent addToLibraryStartMLEvent = (AddToLibraryMLAction.AddToLibraryStartMLEvent) obj2;
                            if (swipingAddDownloadStateButton.i(addToLibraryStartMLEvent)) {
                                swipingAddDownloadStateButton.setState(6);
                                String str7 = addToLibraryStartMLEvent.f3287a;
                                swipingAddDownloadStateButton.setNewState(4);
                            }
                        } else {
                            Nj.K.c(Log.d("SwipingAddDownloadStateButton", "No handling event. Id: " + dVar.f15330a + " data: " + obj2));
                        }
                        return Unit.f62964a;
                    }
                }
                int i12 = SwipingAddDownloadStateButton.f40662L;
                return Unit.f62964a;
            }
        }

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = SwipingAddDownloadStateButton.this.new b(continuation);
            bVar.f40678b = obj;
            return bVar;
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f40677a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                Nj.G g10 = (Nj.G) this.f40678b;
                P9.f.f15333a.getClass();
                Qj.k0 k0Var = P9.f.f15343k;
                a aVar2 = new a(g10, SwipingAddDownloadStateButton.this);
                this.f40677a = 1;
                if (k0Var.f16132a.collect(aVar2, this) == aVar) {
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

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SwipingAddDownloadStateButton(Context context) {
        this(context, null, 6, 0);
        kotlin.jvm.internal.l.g(context, "context");
    }

    public static final void b(SwipingAddDownloadStateButton swipingAddDownloadStateButton, RemoveFromLibrarySuccessMLEvent removeFromLibrarySuccessMLEvent) {
        LibraryAttributes libraryAttributes;
        LibraryAttributes libraryAttributes2;
        if (swipingAddDownloadStateButton.i(removeFromLibrarySuccessMLEvent) || swipingAddDownloadStateButton.h(removeFromLibrarySuccessMLEvent)) {
            String str = removeFromLibrarySuccessMLEvent.f3287a;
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

    public static final void c(SwipingAddDownloadStateButton swipingAddDownloadStateButton, RemoveOfflineAvailableSuccessMLEvent removeOfflineAvailableSuccessMLEvent) {
        LibraryAttributes libraryAttributes;
        LibraryAttributes libraryAttributes2;
        if (swipingAddDownloadStateButton.i(removeOfflineAvailableSuccessMLEvent) || swipingAddDownloadStateButton.h(removeOfflineAvailableSuccessMLEvent)) {
            String str = removeOfflineAvailableSuccessMLEvent.f3287a;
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

    public static final void d(SwipingAddDownloadStateButton button, int i10, int i11, long j10) {
        kotlin.jvm.internal.l.g(button, "button");
        if (button.binding == null) {
            button.binding = androidx.databinding.g.d(LayoutInflater.from(button.getContext()), button.getBindingLayoutId(), button, true, androidx.databinding.g.f30585b);
        }
        Handler handler = button.getHandler();
        if (handler != null) {
            handler.post(new B2(button, 2));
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

    private final p522zh.k<MediaLibrary.MediaLibraryState> getLibraryStateObserver() {
        return new a();
    }

    private final p398t8.c getProgressListener() {
        if (this.f40667d == null) {
            this.f40667d = new C3528a(new WeakReference(this));
        }
        return this.f40667d;
    }

    private final void setActionEnabled(int currentState) {
        ViewDataBinding viewDataBinding = this.binding;
        if (viewDataBinding != null) {
            viewDataBinding.j0(BR.isActionDisabled, Boolean.valueOf(currentState == 6));
        }
    }

    private final void setAddMusicToPlaylistMode(boolean isAddToPlaylist) {
        ViewDataBinding viewDataBinding = this.binding;
        if (viewDataBinding != null) {
            viewDataBinding.j0(13, Boolean.valueOf(isAddToPlaylist));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setBindingComponent$lambda$0(SwipingAddDownloadStateButton swipingAddDownloadStateButton) {
        MediaEntity mediaEntity = swipingAddDownloadStateButton.item;
        if (!(mediaEntity instanceof Song)) {
            swipingAddDownloadStateButton.p(false);
        } else {
            kotlin.jvm.internal.l.e(mediaEntity, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
            swipingAddDownloadStateButton.q((Song) mediaEntity);
        }
    }

    private final void setEnableButton(boolean enable) {
        if (enable == this.f40668e) {
            return;
        }
        if (enable) {
            g();
        } else {
            e();
        }
        this.f40668e = enable;
    }

    private final void setIsEditMode(boolean isEditMode) {
        ViewDataBinding viewDataBinding = this.binding;
        if (viewDataBinding != null) {
            viewDataBinding.j0(219, Boolean.valueOf(isEditMode));
        }
    }

    private final void setPosition(int position) {
        ViewDataBinding viewDataBinding = this.binding;
        if (viewDataBinding != null) {
            viewDataBinding.j0(336, Integer.valueOf(position));
        }
    }

    private final void setProgress(float progress) {
        ViewDataBinding viewDataBinding = this.binding;
        if (viewDataBinding != null) {
            viewDataBinding.j0(BR.progress, Float.valueOf(progress));
        }
    }

    public void f() {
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
        if (this.f40671h == null) {
            this.f40671h = new Handler(Looper.getMainLooper());
        }
        return this.f40671h;
    }

    public final MediaEntity getItem() {
        return this.item;
    }

    public final MediaEntity getMediaEntity() {
        return this.item;
    }

    public final androidx.lifecycle.C getParentLifecycleOwner() {
        return Jc.a.b(this);
    }

    public final boolean h(E9.b bVar) {
        MediaEntity mediaEntity;
        Long collectionPersistentId;
        MediaEntity mediaEntity2 = this.item;
        if (mediaEntity2 == null) {
            return false;
        }
        if ((mediaEntity2 != null && (collectionPersistentId = mediaEntity2.getCollectionPersistentId()) != null && collectionPersistentId.longValue() == 0) || (mediaEntity = this.item) == null) {
            return false;
        }
        long j10 = bVar.f3288b;
        Long collectionPersistentId2 = mediaEntity.getCollectionPersistentId();
        return collectionPersistentId2 != null && j10 == collectionPersistentId2.longValue();
    }

    public final boolean i(E9.b bVar) {
        Long persistentId;
        MediaEntity mediaEntity = this.item;
        if (mediaEntity == null) {
            return false;
        }
        long j10 = bVar.f3288b;
        if (j10 != 0 && mediaEntity != null && (persistentId = mediaEntity.getPersistentId()) != null && j10 == persistentId.longValue()) {
            return true;
        }
        String str = bVar.f3287a;
        if (str == null) {
            return false;
        }
        MediaEntity mediaEntity2 = this.item;
        return kotlin.jvm.internal.l.c(str, mediaEntity2 != null ? mediaEntity2.getId() : null);
    }

    public final void j() {
        setEnableButton(true);
    }

    public final void k() {
        if (this.f40674x) {
            return;
        }
        try {
            if (!p248lh.b.b().e(this)) {
                p248lh.b.b().j(0, this, false);
            }
            this.f40674x = true;
        } catch (Exception unused) {
            this.f40674x = false;
        }
    }

    public final void l(MediaEntity mediaEntity, float f10) {
        Attributes attributes;
        if (mediaEntity != null && (attributes = mediaEntity.getAttributes()) != null) {
            attributes.setDownloadProgress(Float.valueOf(f10));
        }
        setProgress(f10);
    }

    public final void m() {
        C2505d c2505d = this.f40675y;
        if (c2505d == null || !Nj.H.g(c2505d)) {
            Xj.c cVar = Nj.Y.f13596a;
            C2505d c2505dA = Nj.H.a(Uj.q.f22955a.plus(C1727u0.c()));
            this.f40675y = c2505dA;
            this.f40663H = C1699g.c(c2505dA, null, null, new b(null), 3);
        }
    }

    public final void n() {
        try {
            Nj.J0 j10 = this.f40663H;
            if (j10 != null) {
                j10.a(null);
            }
            this.f40663H = null;
            C2505d c2505d = this.f40675y;
            if (c2505d != null) {
                Nj.H.d(c2505d, null);
            }
            this.f40675y = null;
        } catch (Exception unused) {
        }
    }

    public final void o() {
        try {
            if (p248lh.b.b().e(this)) {
                p248lh.b.b().l(this);
            }
        } catch (Exception unused) {
        } finally {
            this.f40674x = false;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        k();
        m();
        Objects.toString(getParentLifecycleOwner());
        androidx.lifecycle.C parentLifecycleOwner = getParentLifecycleOwner();
        if (parentLifecycleOwner != null && this.f40672j == null) {
            this.f40673k = new G0(this, 0);
            MediatorLiveData<T0<MediaEntity>> mediatorLiveData = new MediatorLiveData<>();
            G0 g10 = this.f40673k;
            if (g10 != null) {
                mediatorLiveData.observe(parentLifecycleOwner, g10);
            }
            this.f40672j = mediatorLiveData;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        MediatorLiveData<T0<MediaEntity>> mediatorLiveData;
        G0 g10;
        MediatorLiveData<T0<MediaEntity>> mediatorLiveData2;
        super.onDetachedFromWindow();
        o();
        n();
        this.item = null;
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.f40671h = null;
        if (getParentLifecycleOwner() != null && (g10 = this.f40673k) != null && (mediatorLiveData2 = this.f40672j) != null) {
            mediatorLiveData2.removeObserver(g10);
        }
        androidx.lifecycle.H<MediaApiResponse> h3 = this.l;
        if (h3 != null && (mediatorLiveData = this.f40672j) != null) {
            mediatorLiveData.removeSource(h3);
        }
        this.l = null;
        this.f40672j = null;
        this.f40673k = null;
        C3528a c3528a = this.f40667d;
        if (c3528a != null) {
            com.apple.android.music.download.controller.a.u(c3528a);
        }
        this.f40667d = null;
        Ah.a aVar = this.f40670g;
        if (aVar != null) {
            aVar.dispose();
        }
        this.f40670g = null;
        ViewDataBinding viewDataBinding = this.binding;
        if (viewDataBinding != null) {
            viewDataBinding.k0();
        }
        this.binding = null;
        WeakReference<p398t8.e> weakReference = this.f40669f;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f40669f = null;
    }

    public final void onEventMainThread(AddDownloadStateButtonLoadingEvent e10) {
        kotlin.jvm.internal.l.g(e10, "e");
        if (isAttachedToWindow() && i(e10)) {
            setState(4);
        }
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i10) {
        super.onWindowVisibilityChanged(i10);
        if (i10 != 0) {
            C3528a c3528a = this.f40667d;
            if (c3528a != null) {
                com.apple.android.music.download.controller.a.u(c3528a);
            }
            this.f40667d = null;
            n();
            o();
            Handler handler = getHandler();
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
            this.f40671h = null;
            Ah.a aVar = this.f40670g;
            if (aVar != null) {
                aVar.dispose();
            }
            this.f40670g = null;
            return;
        }
        k();
        m();
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null || !((com.apple.android.medialibrary.library.a) mediaLibraryD0).isReady()) {
            if (this.f40670g == null) {
                this.f40670g = new Ah.a();
            }
            Ah.a aVar2 = this.f40670g;
            if (aVar2 != null) {
                aVar2.c(F9.o.l(null, getLibraryStateObserver()).j(new C1344j(), new D0().a()));
            }
        } else {
            setEnableButton(true);
        }
        if (this.f40667d == null) {
            this.f40667d = new C3528a(new WeakReference(this));
        }
        com.apple.android.music.download.controller.a.u(this.f40667d);
        C3528a c3528a2 = this.f40667d;
        if (c3528a2 != null) {
            com.apple.android.music.download.controller.a.q(c3528a2);
        }
    }

    public final void p(boolean z10) {
        String id2;
        MediaEntity song;
        MediatorLiveData<T0<MediaEntity>> mediatorLiveData;
        MediatorLiveData<T0<MediaEntity>> mediatorLiveData2;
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
            MediaApiQueryCmd mediaApiQueryCmdBuild = new MediaApiQueryCmd.Builder().forEntity(song).withSources(p042bi.n.q0(new Integer[]{1, 2})).withMergeStrategy(p042bi.n.q0(new Integer[]{1, 2})).build();
            androidx.lifecycle.H<MediaApiResponse> h3 = this.l;
            if (h3 != null && (mediatorLiveData2 = this.f40672j) != null) {
                mediatorLiveData2.removeSource(h3);
            }
            androidx.lifecycle.H<MediaApiResponse> hQueryEntity = MediaApiRepositoryHolder.INSTANCE.getInstance().queryEntity(mediaApiQueryCmdBuild);
            this.l = hQueryEntity;
            if (hQueryEntity == null || (mediatorLiveData = this.f40672j) == null) {
                return;
            }
            mediatorLiveData.addSource(hQueryEntity, new SwipingAddDownloadStateButton$sam$androidx_lifecycle_Observer$0(new Ba.f0(this, 4)));
        }
    }

    public final void q(MediaEntity mediaEntity) {
        LibraryAttributes libraryAttributes;
        LibraryAttributes libraryAttributes2;
        Integer trackCount;
        mediaEntity.getTitle();
        mediaEntity.getId();
        mediaEntity.getPersistentId();
        MediaEntity mediaEntity2 = this.item;
        if (!(mediaEntity2 instanceof Album)) {
            com.apple.android.music.download.controller.a.f43025a.getClass();
            int i10 = com.apple.android.music.download.controller.a.i(mediaEntity2);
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
            setNewState(i10);
            return;
        }
        LibraryAttributes libraryAttributes3 = mediaEntity.getLibraryAttributes();
        int i11 = 0;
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
            i11 = 3;
        } else if (z10) {
            i11 = 2;
        } else if (z14 || z15) {
            i11 = 1;
        } else if (z11) {
            i11 = 4;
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
        setNewState(i11);
    }

    public final void setButtonDownloadState(int buttonDownloadState) {
        ViewDataBinding viewDataBinding = this.binding;
        if (viewDataBinding != null) {
            viewDataBinding.j0(56, Integer.valueOf(buttonDownloadState));
        }
    }

    public final void setContentType(int contentType) {
        ViewDataBinding viewDataBinding = this.binding;
        if (viewDataBinding != null) {
            viewDataBinding.j0(93, Integer.valueOf(contentType));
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
        C3528a c3528a = this.f40667d;
        if (c3528a != null) {
            com.apple.android.music.download.controller.a.u(c3528a);
        }
        this.f40667d = null;
    }

    public final void setIsItemSelected(boolean isItemSelected) {
        ViewDataBinding viewDataBinding = this.binding;
        if (viewDataBinding != null) {
            viewDataBinding.j0(BR.isItemSelected, Boolean.valueOf(isItemSelected));
        }
    }

    public final void setIsShowOffYourPlaylistMode(boolean isShowOffYourPlaylistMode) {
        ViewDataBinding viewDataBinding = this.binding;
        if (viewDataBinding != null) {
            viewDataBinding.j0(BR.isShowOffYourPlaylistMode, Boolean.valueOf(isShowOffYourPlaylistMode));
        }
    }

    public final void setLoading(boolean isLoading) {
        ViewDataBinding viewDataBinding = this.binding;
        if (viewDataBinding != null) {
            viewDataBinding.j0(BR.progress, Float.valueOf(-1.0f));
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
            viewDataBinding.j0(320, Long.valueOf((entity == null || (persistentId = entity.getPersistentId()) == null) ? 0L : persistentId.longValue()));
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
            viewDataBinding.j0(320, Long.valueOf((mediaEntity3 == null || (persistentId = mediaEntity3.getPersistentId()) == null) ? 0L : persistentId.longValue()));
        }
        setButtonDownloadState(newState);
        this.currentState = newState;
    }

    public final void setPersistentId(long persistentId) {
        ViewDataBinding viewDataBinding = this.binding;
        if (viewDataBinding != null) {
            viewDataBinding.j0(320, Long.valueOf(persistentId));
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
                viewDataBinding.j0(320, Long.valueOf(jLongValue));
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
            viewDataBinding2.j0(320, Long.valueOf(jLongValue));
        }
        MediaEntity mediaEntity3 = this.item;
        if ((mediaEntity3 instanceof Album) || (mediaEntity3 instanceof Playlist)) {
            ViewDataBinding viewDataBinding3 = this.binding;
            if (viewDataBinding3 != null) {
                viewDataBinding3.j0(BR.isTrackActionVisible, Boolean.TRUE);
            }
            setClickable(true);
            return;
        }
        ViewDataBinding viewDataBinding4 = this.binding;
        if (viewDataBinding4 != null) {
            viewDataBinding4.j0(BR.isTrackActionVisible, Boolean.valueOf(z10));
        }
    }

    public final void setSwipingActionSupported(boolean isSwipingSupported) {
        ViewDataBinding viewDataBinding = this.binding;
        if (viewDataBinding != null) {
            viewDataBinding.j0(BR.isSwipingActionSupported, Boolean.valueOf(isSwipingSupported));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SwipingAddDownloadStateButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        kotlin.jvm.internal.l.g(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwipingAddDownloadStateButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        kotlin.jvm.internal.l.g(context, "context");
        this.currentState = 100;
        this.f40668e = true;
        if (context instanceof BaseActivity) {
            this.f40669f = new WeakReference<>(((BaseActivity) context).f41165q0);
        }
        setFocusable(true);
    }

    public final void onEventMainThread(AddDownloadStateButtonDownloadedEvent e10) {
        Attributes attributes;
        kotlin.jvm.internal.l.g(e10, "e");
        if (isAttachedToWindow() && i(e10)) {
            MediaEntity mediaEntity = this.item;
            if (mediaEntity != null && (attributes = mediaEntity.getAttributes()) != null) {
                attributes.setDownloadProgress(Float.valueOf(-1.0f));
            }
            setState(3);
        }
    }

    public final void onEventMainThread(AddDownloadStateButtonDownloadEvent e10) {
        kotlin.jvm.internal.l.g(e10, "e");
        if (isAttachedToWindow() && i(e10)) {
            setState(1);
        }
    }

    public /* synthetic */ SwipingAddDownloadStateButton(Context context, AttributeSet attributeSet, int i10, int i11) {
        this(context, (i10 & 2) != 0 ? null : attributeSet, 0);
    }

    public final void onEventMainThread(AddDownloadStateButtonDownloadingEvent e10) {
        kotlin.jvm.internal.l.g(e10, "e");
        if (isAttachedToWindow() && i(e10)) {
            setState(2);
        }
    }

    public final void onEventMainThread(DownloadServiceProgressAvailableEvent event) throws Throwable {
        Dh.b<p398t8.c, Boolean> bVarA;
        MediaEntity mediaEntity;
        kotlin.jvm.internal.l.g(event, "event");
        if (!isAttachedToWindow() || (bVarA = event.a()) == null || (mediaEntity = this.item) == null) {
            return;
        }
        try {
            p398t8.c progressListener = getProgressListener();
            if (progressListener != null) {
                com.apple.android.music.download.controller.a.f43025a.getClass();
                Long persistentId = mediaEntity.getPersistentId();
                bVarA.a(Boolean.valueOf(persistentId == null || persistentId.longValue() != 0), progressListener);
                Unit unit = Unit.f62964a;
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static /* synthetic */ void getCurrentState$annotations() {
    }

    public void e() {
    }

    public void g() {
    }
}
