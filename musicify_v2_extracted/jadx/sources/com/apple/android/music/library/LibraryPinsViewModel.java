package com.apple.android.music.library;

import C9.C1012e;
import F9.q;
import Nj.C1699g;
import Nj.D;
import Nj.G;
import Nj.InterfaceC1721r0;
import Qj.InterfaceC1833h;
import Qj.j0;
import Qj.x0;
import Qj.y0;
import Qj.z0;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.c0;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.l;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.library.model.LibraryQueryHelper;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.P0;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p042bi.o;
import p042bi.v;
import p042bi.x;
import p150gi.i;
import p308oi.p;
import p515z9.j;
import p522zh.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 p2\u00020\u0001:\u0001qB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\bJ\u0015\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\r\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0086@¢\u0006\u0004\b\r\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0015\u0010\bJ\u0015\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\bJ\r\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b\u001f\u0010\bJ\r\u0010 \u001a\u00020\u0006¢\u0006\u0004\b \u0010\bJ\u001b\u0010#\u001a\u00020\u00062\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000e0!¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u0006¢\u0006\u0004\b%\u0010\bJ\u0015\u0010'\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u0016¢\u0006\u0004\b'\u0010\u0019J\r\u0010(\u001a\u00020\u0016¢\u0006\u0004\b(\u0010)J\u001d\u0010-\u001a\u00020\u00062\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020*¢\u0006\u0004\b-\u0010.J\u0010\u0010/\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b/\u00100J\u0019\u00103\u001a\u00020\u00062\b\u00102\u001a\u0004\u0018\u000101H\u0002¢\u0006\u0004\b3\u00104J\u0017\u00107\u001a\u00020*2\u0006\u00106\u001a\u000205H\u0002¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u0006H\u0002¢\u0006\u0004\b9\u0010\bR \u0010;\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0!0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R#\u0010>\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0!0=8\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020*0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010<R\u001d\u0010C\u001a\b\u0012\u0004\u0012\u00020*0=8\u0006¢\u0006\f\n\u0004\bC\u0010?\u001a\u0004\bD\u0010AR\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020*0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010<R\u001d\u0010F\u001a\b\u0012\u0004\u0012\u00020*0=8\u0006¢\u0006\f\n\u0004\bF\u0010?\u001a\u0004\bG\u0010AR\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00160:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010<R\u001d\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00160=8\u0006¢\u0006\f\n\u0004\bI\u0010?\u001a\u0004\bJ\u0010AR\u001a\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00160:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010<R\u001d\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00160=8\u0006¢\u0006\f\n\u0004\bL\u0010?\u001a\u0004\bM\u0010AR\u0016\u0010N\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010P\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010OR\u0016\u0010Q\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010OR\u0016\u0010R\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010T\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010SR\u0016\u0010U\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010OR\u0014\u0010W\u001a\u00020V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0018\u0010Z\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R$\u0010]\u001a\u0002052\u0006\u0010\\\u001a\u0002058\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b]\u0010S\u001a\u0004\b^\u0010_R\u0016\u0010`\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010SR\u0014\u0010b\u001a\u00020a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR$\u0010f\u001a\u0012\u0012\u0004\u0012\u00020\u000e0dj\b\u0012\u0004\u0012\u00020\u000e`e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR(\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\\\u001a\u0004\u0018\u00010\u001a8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001b\u0010h\u001a\u0004\bi\u0010jR\u0014\u0010n\u001a\u00020k8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bl\u0010mR\u0014\u0010o\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bo\u0010)¨\u0006r"}, d2 = {"Lcom/apple/android/music/library/LibraryPinsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "onStart", "()V", "Landroid/os/Bundle;", "bundle", "parseArguments", "(Landroid/os/Bundle;)V", "loadData", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "mediaEntity", "removePinItemFromCache", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "Lcom/apple/android/medialibrary/results/l;", "queryResults", "(Lcom/apple/android/medialibrary/results/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onCleared", "", "isRefreshing", "updatePullToRefreshState", "(Z)V", "Lcom/apple/android/music/library/model/LibraryState;", "currentLibraryState", "setCurrentLibraryState", "(Lcom/apple/android/music/library/model/LibraryState;)V", "onDownloadedLibraryStateChanged", "createView", "onRefresh", "", "newLibItemPositions", "cacheNewItemPositions", "(Ljava/util/List;)V", "updatePinItemNewPositions", "editMode", "setEditMode", "isEditMode", "()Z", "", "title", AMSException.ErrorDescription, "setError", "(Ljava/lang/String;Ljava/lang/String;)V", "observeCloudServiceUpdates", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lw6/c;", "cloudServiceEvent", "onCloudServiceUpdate", "(Lw6/c;)V", "", "id", "getString", "(I)Ljava/lang/String;", "swipeRefreshLibraryUpdateCallback", "LQj/j0;", "_pinItems", "LQj/j0;", "LQj/x0;", "pinItems", "LQj/x0;", "getPinItems", "()LQj/x0;", "_errorTitle", "errorTitle", "getErrorTitle", "_errorDescription", "errorDescription", "getErrorDescription", "_libraryPinsState", "libraryPinsState", "getLibraryPinsState", "_libraryRefreshingSate", "libraryRefreshingState", "getLibraryRefreshingState", "hasLoadedOnce", "Z", "isLoadInProgress", "fullReload", "svQueryResultVersionNumber", "I", "downloadsSvQueryResultVersionNumber", "priorShowDownloaded", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isCommitingEditChanges", "Ljava/util/concurrent/atomic/AtomicBoolean;", "LNj/r0;", "mediaLibraryCreationJob", "LNj/r0;", "value", "playlistTrackCount", "getPlaylistTrackCount", "()I", "playlistSessionId", "LAh/a;", "compositeDisposable", "LAh/a;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "originalPinnedItemList", "Ljava/util/ArrayList;", "Lcom/apple/android/music/library/model/LibraryState;", "getCurrentLibraryState", "()Lcom/apple/android/music/library/model/LibraryState;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "context", "isDownloadedMusicMode", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LibraryPinsViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final String TAG = "LibraryPinsViewModel";
    private final j0<String> _errorDescription;
    private final j0<String> _errorTitle;
    private final j0<Boolean> _libraryPinsState;
    private final j0<Boolean> _libraryRefreshingSate;
    private final j0<List<MediaEntity>> _pinItems;
    private final Ah.a compositeDisposable;
    private LibraryState currentLibraryState;
    private int downloadsSvQueryResultVersionNumber;
    private final x0<String> errorDescription;
    private final x0<String> errorTitle;
    private boolean fullReload;
    private boolean hasLoadedOnce;
    private final AtomicBoolean isCommitingEditChanges;
    private boolean isLoadInProgress;
    private final x0<Boolean> libraryPinsState;
    private final x0<Boolean> libraryRefreshingState;
    private InterfaceC1721r0 mediaLibraryCreationJob;
    private final ArrayList<MediaEntity> originalPinnedItemList;
    private final x0<List<MediaEntity>> pinItems;
    private int playlistSessionId;
    private int playlistTrackCount;
    private boolean priorShowDownloaded;
    private int svQueryResultVersionNumber;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library.LibraryPinsViewModel$loadData$1", f = "LibraryPinsViewModel.kt", l = {BR.gradientColorOverride, BR.hasVariation}, m = "invokeSuspend")
    public static final class b extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public l f43710a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f43711b;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LibraryPinsViewModel.this.new b(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x005e A[Catch: b -> 0x00a3, TryCatch #0 {b -> 0x00a3, blocks: (B:7:0x0013, B:21:0x0058, B:23:0x005e, B:29:0x009f, B:24:0x0062, B:26:0x006b, B:28:0x009c, B:27:0x007d, B:11:0x001f, B:17:0x003c, B:14:0x0026), top: B:34:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:24:0x0062 A[Catch: b -> 0x00a3, TryCatch #0 {b -> 0x00a3, blocks: (B:7:0x0013, B:21:0x0058, B:23:0x005e, B:29:0x009f, B:24:0x0062, B:26:0x006b, B:28:0x009c, B:27:0x007d, B:11:0x001f, B:17:0x003c, B:14:0x0026), top: B:34:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:26:0x006b A[Catch: b -> 0x00a3, TryCatch #0 {b -> 0x00a3, blocks: (B:7:0x0013, B:21:0x0058, B:23:0x005e, B:29:0x009f, B:24:0x0062, B:26:0x006b, B:28:0x009c, B:27:0x007d, B:11:0x001f, B:17:0x003c, B:14:0x0026), top: B:34:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:27:0x007d A[Catch: b -> 0x00a3, TryCatch #0 {b -> 0x00a3, blocks: (B:7:0x0013, B:21:0x0058, B:23:0x005e, B:29:0x009f, B:24:0x0062, B:26:0x006b, B:28:0x009c, B:27:0x007d, B:11:0x001f, B:17:0x003c, B:14:0x0026), top: B:34:0x000b }] */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws Exception {
            l lVar;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f43711b;
            LibraryPinsViewModel libraryPinsViewModel = LibraryPinsViewModel.this;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    m<l> libraryPins = new LibraryQueryHelper(libraryPinsViewModel.isDownloadedMusicMode()).getLibraryPins();
                    this.f43711b = 1;
                    obj = P0.a(libraryPins, this);
                    if (obj == aVar) {
                    }
                    return aVar;
                }
                if (i10 == 1) {
                    r.b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    lVar = this.f43710a;
                    r.b(obj);
                }
                if (lVar.getItemCount() > 0) {
                    libraryPinsViewModel.hasLoadedOnce = true;
                } else {
                    String unused = LibraryPinsViewModel.TAG;
                    if (libraryPinsViewModel.isDownloadedMusicMode()) {
                        libraryPinsViewModel.setError(libraryPinsViewModel.getString(R.string.empty_downloads_error_title), libraryPinsViewModel.getString(R.string.empty_downloads_error_desc));
                    } else {
                        String string = libraryPinsViewModel.getContext().getString(R.string.empty_library_empty_title);
                        kotlin.jvm.internal.l.f(string, "getString(...)");
                        String string2 = libraryPinsViewModel.getContext().getString(R.string.empty_library_empty_desc);
                        kotlin.jvm.internal.l.f(string2, "getString(...)");
                        libraryPinsViewModel.setError(string, string2);
                    }
                    libraryPinsViewModel.isLoadInProgress = false;
                }
                lVar.release();
                return Unit.f62964a;
                kotlin.jvm.internal.l.f(obj, "toSuspendable(...)");
                l lVar2 = (l) obj;
                String unused2 = LibraryPinsViewModel.TAG;
                lVar2.getItemCount();
                lVar2.toString();
                this.f43710a = lVar2;
                this.f43711b = 2;
                if (libraryPinsViewModel.loadData(lVar2, this) != aVar) {
                    lVar = lVar2;
                    if (lVar.getItemCount() > 0) {
                        libraryPinsViewModel.hasLoadedOnce = true;
                    } else {
                        String unused3 = LibraryPinsViewModel.TAG;
                        if (libraryPinsViewModel.isDownloadedMusicMode()) {
                            libraryPinsViewModel.setError(libraryPinsViewModel.getString(R.string.empty_downloads_error_title), libraryPinsViewModel.getString(R.string.empty_downloads_error_desc));
                        } else {
                            String string3 = libraryPinsViewModel.getContext().getString(R.string.empty_library_empty_title);
                            kotlin.jvm.internal.l.f(string3, "getString(...)");
                            String string4 = libraryPinsViewModel.getContext().getString(R.string.empty_library_empty_desc);
                            kotlin.jvm.internal.l.f(string4, "getString(...)");
                            libraryPinsViewModel.setError(string3, string4);
                        }
                        libraryPinsViewModel.isLoadInProgress = false;
                    }
                    lVar.release();
                    return Unit.f62964a;
                }
                return aVar;
            } catch (A6.b unused4) {
                String unused5 = LibraryPinsViewModel.TAG;
                libraryPinsViewModel.isLoadInProgress = false;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library.LibraryPinsViewModel", f = "LibraryPinsViewModel.kt", l = {BR.isDigitalMaster}, m = "loadData")
    public static final class c extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public LibraryPinsViewModel f43713a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ArrayList f43714b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f43715c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f43717e;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f43715c = obj;
            this.f43717e |= Integer.MIN_VALUE;
            return LibraryPinsViewModel.this.loadData(null, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d<T> implements InterfaceC1833h {
        public d() {
        }

        @Override // Qj.InterfaceC1833h
        public final Object emit(Object obj, Continuation continuation) {
            String unused = LibraryPinsViewModel.TAG;
            LibraryPinsViewModel.this.onCloudServiceUpdate((p452w6.c) obj);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library.LibraryPinsViewModel$onStart$1", f = "LibraryPinsViewModel.kt", l = {98, 99}, m = "invokeSuspend")
    public static final class e extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f43719a;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.library.LibraryPinsViewModel$onStart$1$1", f = "LibraryPinsViewModel.kt", l = {}, m = "invokeSuspend")
        public static final class a extends i implements p<Boolean, Continuation<? super Boolean>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ Object f43721a;

            public a() {
                throw null;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(2, continuation);
                aVar.f43721a = obj;
                return aVar;
            }

            @Override // p308oi.p
            public final Object invoke(Boolean bool, Continuation<? super Boolean> continuation) {
                return ((a) create(bool, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                r.b(obj);
                return Boolean.valueOf(kotlin.jvm.internal.l.c((Boolean) this.f43721a, Boolean.TRUE));
            }
        }

        public e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LibraryPinsViewModel.this.new e(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0041, code lost:
        
            if (r5.f43720b.observeCloudServiceUpdates(r5) == r0) goto L15;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f43719a
                r2 = 1
                r3 = 2
                if (r1 == 0) goto L1c
                if (r1 == r2) goto L18
                if (r1 != r3) goto L10
                p020ai.r.b(r6)
                goto L44
            L10:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L18:
                p020ai.r.b(r6)
                goto L39
            L1c:
                p020ai.r.b(r6)
                Xh.c r6 = com.apple.android.medialibrary.library.a.f37767F
                java.lang.String r1 = "libraryCreationObservable(...)"
                kotlin.jvm.internal.l.f(r6, r1)
                Qj.b r6 = p515z9.j.a(r6)
                com.apple.android.music.library.LibraryPinsViewModel$e$a r1 = new com.apple.android.music.library.LibraryPinsViewModel$e$a
                r4 = 0
                r1.<init>(r3, r4)
                r5.f43719a = r2
                java.lang.Object r6 = com.apple.android.music.library3.Q0.w(r6, r1, r5)
                if (r6 != r0) goto L39
                goto L43
            L39:
                r5.f43719a = r3
                com.apple.android.music.library.LibraryPinsViewModel r6 = com.apple.android.music.library.LibraryPinsViewModel.this
                java.lang.Object r5 = com.apple.android.music.library.LibraryPinsViewModel.access$observeCloudServiceUpdates(r6, r5)
                if (r5 != r0) goto L44
            L43:
                return r0
            L44:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.library.LibraryPinsViewModel.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library.LibraryPinsViewModel$onStart$2", f = "LibraryPinsViewModel.kt", l = {104}, m = "invokeSuspend")
    public static final class f extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f43722a;

        public f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LibraryPinsViewModel.this.new f(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((f) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f43722a;
            if (i10 == 0) {
                r.b(obj);
                this.f43722a = 1;
                if (LibraryPinsViewModel.this.observeCloudServiceUpdates(this) == aVar) {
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

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends p108ei.a implements D {
        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = LibraryPinsViewModel.TAG;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library.LibraryPinsViewModel$updatePinItemNewPositions$2", f = "LibraryPinsViewModel.kt", l = {BR.progress}, m = "invokeSuspend")
    public static final class h extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f43724a;

        public h(Continuation<? super h> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LibraryPinsViewModel.this.new h(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((h) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f43724a;
            LibraryPinsViewModel libraryPinsViewModel = LibraryPinsViewModel.this;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    libraryPinsViewModel.isCommitingEditChanges.set(true);
                    String unused = LibraryPinsViewModel.TAG;
                    String unused2 = LibraryPinsViewModel.TAG;
                    String unused3 = LibraryPinsViewModel.TAG;
                    int i11 = 0;
                    for (Object obj2 : (Iterable) libraryPinsViewModel._pinItems.getValue()) {
                        int i12 = i11 + 1;
                        if (i11 < 0) {
                            o.z();
                            throw null;
                        }
                        MediaEntity mediaEntity = (MediaEntity) obj2;
                        String unused4 = LibraryPinsViewModel.TAG;
                        mediaEntity.getTitle();
                        mediaEntity.getPersistentId();
                        mediaEntity.getId();
                        i11 = i12;
                    }
                    String unused5 = LibraryPinsViewModel.TAG;
                    libraryPinsViewModel.originalPinnedItemList.size();
                    Objects.toString(libraryPinsViewModel.originalPinnedItemList);
                    q qVar = q.f4134a;
                    ArrayList arrayList = libraryPinsViewModel.originalPinnedItemList;
                    List list = (List) libraryPinsViewModel._pinItems.getValue();
                    this.f43724a = 1;
                    if (qVar.b(arrayList, list, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                String unused6 = LibraryPinsViewModel.TAG;
                libraryPinsViewModel.originalPinnedItemList.size();
                Objects.toString(libraryPinsViewModel.originalPinnedItemList);
                libraryPinsViewModel.originalPinnedItemList.clear();
                libraryPinsViewModel.isCommitingEditChanges.set(false);
                return Unit.f62964a;
            } catch (Throwable th2) {
                libraryPinsViewModel.isCommitingEditChanges.set(false);
                throw th2;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LibraryPinsViewModel(Application application) {
        super(application);
        kotlin.jvm.internal.l.g(application, "application");
        y0 y0VarA = z0.a(x.f36258a);
        this._pinItems = y0VarA;
        this.pinItems = Q0.f(y0VarA);
        y0 y0VarA2 = z0.a("");
        this._errorTitle = y0VarA2;
        this.errorTitle = Q0.f(y0VarA2);
        y0 y0VarA3 = z0.a("");
        this._errorDescription = y0VarA3;
        this.errorDescription = Q0.f(y0VarA3);
        Boolean bool = Boolean.FALSE;
        y0 y0VarA4 = z0.a(bool);
        this._libraryPinsState = y0VarA4;
        this.libraryPinsState = Q0.f(y0VarA4);
        y0 y0VarA5 = z0.a(bool);
        this._libraryRefreshingSate = y0VarA5;
        this.libraryRefreshingState = Q0.f(y0VarA5);
        this.downloadsSvQueryResultVersionNumber = -1;
        this.isCommitingEditChanges = new AtomicBoolean(false);
        this.compositeDisposable = new Ah.a();
        this.originalPinnedItemList = new ArrayList<>();
        this.currentLibraryState = LibraryState.NORMAL;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Context getContext() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        return AppleMusicApplication.a.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getString(int id2) {
        String string = getContext().getString(id2);
        kotlin.jvm.internal.l.f(string, "getString(...)");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isDownloadedMusicMode() {
        return this.currentLibraryState == LibraryState.DOWNLOADED_MUSIC;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object observeCloudServiceUpdates(Continuation<? super Unit> continuation) {
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null) {
            return Unit.f62964a;
        }
        Xh.b bVar = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).f37788r;
        kotlin.jvm.internal.l.f(bVar, "cloudServiceObservable(...)");
        Object objCollect = j.a(bVar).collect(new d(), continuation);
        return objCollect == p129fi.a.COROUTINE_SUSPENDED ? objCollect : Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onCloudServiceUpdate(p452w6.c cloudServiceEvent) {
        Objects.toString(cloudServiceEvent != null ? cloudServiceEvent.f80338a : null);
        if (cloudServiceEvent == null) {
            return;
        }
        w6.c.a aVar = cloudServiceEvent.f80338a;
        if (aVar == w6.c.a.REVISION_NUMBER_UPDATE || aVar == w6.c.a.ENTITY_CHANGE_EVENT) {
            loadData();
        }
    }

    private final void swipeRefreshLibraryUpdateCallback() {
        int i10;
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null) {
            updatePullToRefreshState(false);
            return;
        }
        com.apple.android.medialibrary.library.a aVar = (com.apple.android.medialibrary.library.a) mediaLibraryD0;
        int iQ0 = (int) aVar.q0();
        int i11 = this.svQueryResultVersionNumber;
        if (i11 == 0 || i11 != iQ0) {
            loadData();
        } else if (!isDownloadedMusicMode() || (i10 = this.downloadsSvQueryResultVersionNumber) == -1 || i10 == ((int) aVar.a0())) {
            updatePullToRefreshState(false);
        } else {
            loadData();
        }
    }

    public final void cacheNewItemPositions(List<? extends MediaEntity> newLibItemPositions) {
        kotlin.jvm.internal.l.g(newLibItemPositions, "newLibItemPositions");
        newLibItemPositions.size();
        this._pinItems.setValue(v.M0(newLibItemPositions));
    }

    public final void createView() {
        int i10;
        boolean zIsDownloadedMusicMode = isDownloadedMusicMode();
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (isDownloadedMusicMode() != this.priorShowDownloaded || !this.hasLoadedOnce) {
            loadData();
        } else if (mediaLibraryD0 != null) {
            com.apple.android.medialibrary.library.a aVar = (com.apple.android.medialibrary.library.a) mediaLibraryD0;
            if (this.svQueryResultVersionNumber != ((int) aVar.q0())) {
                loadData();
            } else if (isDownloadedMusicMode() && (i10 = this.downloadsSvQueryResultVersionNumber) != -1 && i10 != ((int) aVar.a0())) {
                loadData();
            }
        }
        this.priorShowDownloaded = zIsDownloadedMusicMode;
    }

    public final LibraryState getCurrentLibraryState() {
        return this.currentLibraryState;
    }

    public final x0<String> getErrorDescription() {
        return this.errorDescription;
    }

    public final x0<String> getErrorTitle() {
        return this.errorTitle;
    }

    public final x0<Boolean> getLibraryPinsState() {
        return this.libraryPinsState;
    }

    public final x0<Boolean> getLibraryRefreshingState() {
        return this.libraryRefreshingState;
    }

    public final x0<List<MediaEntity>> getPinItems() {
        return this.pinItems;
    }

    public final int getPlaylistTrackCount() {
        return this.playlistTrackCount;
    }

    public final boolean isEditMode() {
        return this._libraryPinsState.getValue().booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object loadData(l lVar, Continuation<? super Unit> continuation) {
        c cVar;
        ArrayList arrayList;
        int itemCount;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i10 = cVar.f43717e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f43717e = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object obj = cVar.f43715c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = cVar.f43717e;
        if (i11 == 0) {
            r.b(obj);
            this.svQueryResultVersionNumber = lVar.l();
            this.downloadsSvQueryResultVersionNumber = lVar.k();
            arrayList = new ArrayList();
            if (lVar.getItemCount() > 0 && (itemCount = lVar.getItemCount() - 1) >= 0) {
                int i12 = 0;
                while (true) {
                    MediaEntity mediaEntityI = C1012e.i(lVar.getItemAtIndex(i12));
                    mediaEntityI.getTitle();
                    mediaEntityI.getId();
                    LibraryAttributes libraryAttributes = mediaEntityI.getLibraryAttributes();
                    if (libraryAttributes != null) {
                        new Integer(libraryAttributes.getPinAction());
                    }
                    arrayList.add(mediaEntityI);
                    if (i12 == itemCount) {
                        break;
                    }
                    i12++;
                }
            }
            LibraryViewModel.Companion companion = LibraryViewModel.INSTANCE;
            cVar.f43713a = this;
            cVar.f43714b = arrayList;
            cVar.f43717e = 1;
            if (companion.a(arrayList, cVar) == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ArrayList arrayList2 = cVar.f43714b;
            LibraryPinsViewModel libraryPinsViewModel = cVar.f43713a;
            r.b(obj);
            arrayList = arrayList2;
            this = libraryPinsViewModel;
        }
        this._pinItems.setValue(arrayList);
        this.fullReload = false;
        this.isLoadInProgress = false;
        this.updatePullToRefreshState(false);
        return Unit.f62964a;
    }

    @Override // androidx.lifecycle.b0
    public void onCleared() {
        super.onCleared();
        InterfaceC1721r0 interfaceC1721r0 = this.mediaLibraryCreationJob;
        if (interfaceC1721r0 != null) {
            interfaceC1721r0.a(null);
        }
        this.mediaLibraryCreationJob = null;
        this.compositeDisposable.d();
    }

    public final void onDownloadedLibraryStateChanged() {
        this.fullReload = true;
    }

    public final void onRefresh() {
        swipeRefreshLibraryUpdateCallback();
    }

    public final void onStart() {
        InterfaceC1721r0 interfaceC1721r0;
        InterfaceC1721r0 interfaceC1721r1 = this.mediaLibraryCreationJob;
        if (interfaceC1721r1 != null && interfaceC1721r1.isActive() && (interfaceC1721r0 = this.mediaLibraryCreationJob) != null) {
            interfaceC1721r0.a(null);
        }
        if (com.apple.android.medialibrary.library.a.d0() == null) {
            this.mediaLibraryCreationJob = C1699g.c(c0.a(this), null, null, new e(null), 3);
        } else {
            this.mediaLibraryCreationJob = C1699g.c(c0.a(this), null, null, new f(null), 3);
        }
    }

    public final void parseArguments(Bundle bundle) {
        kotlin.jvm.internal.l.g(bundle, "bundle");
        this.playlistSessionId = bundle.getInt("intent_key_playlist_edit_ongoing", -1);
        this.playlistTrackCount = bundle.getInt("intent_key_playlist_track_count", 0);
    }

    public final void removePinItemFromCache(MediaEntity mediaEntity) {
        kotlin.jvm.internal.l.g(mediaEntity, "mediaEntity");
        j0<List<MediaEntity>> j0Var = this._pinItems;
        ArrayList arrayListO0 = v.O0(j0Var.getValue());
        arrayListO0.remove(mediaEntity);
        j0Var.setValue(arrayListO0);
    }

    public final void setCurrentLibraryState(LibraryState currentLibraryState) {
        this.currentLibraryState = currentLibraryState;
    }

    public final void setEditMode(boolean editMode) {
        this._libraryPinsState.setValue(Boolean.valueOf(editMode));
        if (editMode) {
            this.originalPinnedItemList.clear();
            this.originalPinnedItemList.addAll(this._pinItems.getValue());
        }
    }

    public final void setError(String title, String description) {
        kotlin.jvm.internal.l.g(title, "title");
        kotlin.jvm.internal.l.g(description, "description");
        this._errorTitle.setValue(title);
        this._errorDescription.setValue(description);
    }

    public final void updatePinItemNewPositions() {
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null || ((com.apple.android.medialibrary.library.a) mediaLibraryD0).isReady()) {
            C1699g.c(c0.a(this), new g(D.a.f13561a), null, new h(null), 2);
        }
    }

    public final void updatePullToRefreshState(boolean isRefreshing) {
        this._libraryRefreshingSate.setValue(Boolean.valueOf(isRefreshing));
    }

    public final void loadData() {
        this.isCommitingEditChanges.get();
        isEditMode();
        C1699g.c(c0.a(this), null, null, new b(null), 3);
    }
}
