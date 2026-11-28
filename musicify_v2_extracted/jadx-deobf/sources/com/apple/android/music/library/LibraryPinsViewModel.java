package com.apple.android.music.library;

import ai.C8541r;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.C9161c0;
import bi.C10076o;
import bi.C10083v;
import bi.C10085x;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.library.model.LibraryQueryHelper;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.C15515P0;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p006A6.C0076b;
import p017Ah.C0135a;
import p053C9.C0589e;
import p1000zh.AbstractC25927m;
import p118F9.C1371q;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p355Qj.C4854b;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4871j0;
import p355Qj.InterfaceC4899x0;
import p494Xh.C7846b;
import p494Xh.C7847c;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;
import p926w6.C24320c;
import p993z9.C25772j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 p2\u00020\u0001:\u0001qB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\bJ\u0015\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\r\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0086@¢\u0006\u0004\b\r\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0015\u0010\bJ\u0015\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\bJ\r\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b\u001f\u0010\bJ\r\u0010 \u001a\u00020\u0006¢\u0006\u0004\b \u0010\bJ\u001b\u0010#\u001a\u00020\u00062\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000e0!¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u0006¢\u0006\u0004\b%\u0010\bJ\u0015\u0010'\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u0016¢\u0006\u0004\b'\u0010\u0019J\r\u0010(\u001a\u00020\u0016¢\u0006\u0004\b(\u0010)J\u001d\u0010-\u001a\u00020\u00062\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020*¢\u0006\u0004\b-\u0010.J\u0010\u0010/\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b/\u00100J\u0019\u00103\u001a\u00020\u00062\b\u00102\u001a\u0004\u0018\u000101H\u0002¢\u0006\u0004\b3\u00104J\u0017\u00107\u001a\u00020*2\u0006\u00106\u001a\u000205H\u0002¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u0006H\u0002¢\u0006\u0004\b9\u0010\bR \u0010;\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0!0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R#\u0010>\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0!0=8\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020*0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010<R\u001d\u0010C\u001a\b\u0012\u0004\u0012\u00020*0=8\u0006¢\u0006\f\n\u0004\bC\u0010?\u001a\u0004\bD\u0010AR\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020*0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010<R\u001d\u0010F\u001a\b\u0012\u0004\u0012\u00020*0=8\u0006¢\u0006\f\n\u0004\bF\u0010?\u001a\u0004\bG\u0010AR\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00160:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010<R\u001d\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00160=8\u0006¢\u0006\f\n\u0004\bI\u0010?\u001a\u0004\bJ\u0010AR\u001a\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00160:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010<R\u001d\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00160=8\u0006¢\u0006\f\n\u0004\bL\u0010?\u001a\u0004\bM\u0010AR\u0016\u0010N\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010P\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010OR\u0016\u0010Q\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010OR\u0016\u0010R\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010T\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010SR\u0016\u0010U\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010OR\u0014\u0010W\u001a\u00020V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0018\u0010Z\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R$\u0010]\u001a\u0002052\u0006\u0010\\\u001a\u0002058\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b]\u0010S\u001a\u0004\b^\u0010_R\u0016\u0010`\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010SR\u0014\u0010b\u001a\u00020a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR$\u0010f\u001a\u0012\u0012\u0004\u0012\u00020\u000e0dj\b\u0012\u0004\u0012\u00020\u000e`e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR(\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\\\u001a\u0004\u0018\u00010\u001a8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001b\u0010h\u001a\u0004\bi\u0010jR\u0014\u0010n\u001a\u00020k8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bl\u0010mR\u0014\u0010o\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bo\u0010)¨\u0006r"}, m26487d2 = {"Lcom/apple/android/music/library/LibraryPinsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "onStart", "()V", "Landroid/os/Bundle;", "bundle", "parseArguments", "(Landroid/os/Bundle;)V", "loadData", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "mediaEntity", "removePinItemFromCache", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "Lcom/apple/android/medialibrary/results/l;", "queryResults", "(Lcom/apple/android/medialibrary/results/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onCleared", "", "isRefreshing", "updatePullToRefreshState", "(Z)V", "Lcom/apple/android/music/library/model/LibraryState;", "currentLibraryState", "setCurrentLibraryState", "(Lcom/apple/android/music/library/model/LibraryState;)V", "onDownloadedLibraryStateChanged", "createView", "onRefresh", "", "newLibItemPositions", "cacheNewItemPositions", "(Ljava/util/List;)V", "updatePinItemNewPositions", "editMode", "setEditMode", "isEditMode", "()Z", "", "title", AMSException.ErrorDescription, "setError", "(Ljava/lang/String;Ljava/lang/String;)V", "observeCloudServiceUpdates", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lw6/c;", "cloudServiceEvent", "onCloudServiceUpdate", "(Lw6/c;)V", "", "id", "getString", "(I)Ljava/lang/String;", "swipeRefreshLibraryUpdateCallback", "LQj/j0;", "_pinItems", "LQj/j0;", "LQj/x0;", "pinItems", "LQj/x0;", "getPinItems", "()LQj/x0;", "_errorTitle", "errorTitle", "getErrorTitle", "_errorDescription", "errorDescription", "getErrorDescription", "_libraryPinsState", "libraryPinsState", "getLibraryPinsState", "_libraryRefreshingSate", "libraryRefreshingState", "getLibraryRefreshingState", "hasLoadedOnce", "Z", "isLoadInProgress", "fullReload", "svQueryResultVersionNumber", "I", "downloadsSvQueryResultVersionNumber", "priorShowDownloaded", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isCommitingEditChanges", "Ljava/util/concurrent/atomic/AtomicBoolean;", "LNj/r0;", "mediaLibraryCreationJob", "LNj/r0;", "value", "playlistTrackCount", "getPlaylistTrackCount", "()I", "playlistSessionId", "LAh/a;", "compositeDisposable", "LAh/a;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "originalPinnedItemList", "Ljava/util/ArrayList;", "Lcom/apple/android/music/library/model/LibraryState;", "getCurrentLibraryState", "()Lcom/apple/android/music/library/model/LibraryState;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "context", "isDownloadedMusicMode", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class LibraryPinsViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final String TAG = "LibraryPinsViewModel";
    private final InterfaceC4871j0<String> _errorDescription;
    private final InterfaceC4871j0<String> _errorTitle;
    private final InterfaceC4871j0<Boolean> _libraryPinsState;
    private final InterfaceC4871j0<Boolean> _libraryRefreshingSate;
    private final InterfaceC4871j0<List<MediaEntity>> _pinItems;
    private final C0135a compositeDisposable;
    private LibraryState currentLibraryState;
    private int downloadsSvQueryResultVersionNumber;
    private final InterfaceC4899x0<String> errorDescription;
    private final InterfaceC4899x0<String> errorTitle;
    private boolean fullReload;
    private boolean hasLoadedOnce;
    private final AtomicBoolean isCommitingEditChanges;
    private boolean isLoadInProgress;
    private final InterfaceC4899x0<Boolean> libraryPinsState;
    private final InterfaceC4899x0<Boolean> libraryRefreshingState;
    private InterfaceC4124r0 mediaLibraryCreationJob;
    private final ArrayList<MediaEntity> originalPinnedItemList;
    private final InterfaceC4899x0<List<MediaEntity>> pinItems;
    private int playlistSessionId;
    private int playlistTrackCount;
    private boolean priorShowDownloaded;
    private int svQueryResultVersionNumber;

    /* JADX INFO: renamed from: com.apple.android.music.library.LibraryPinsViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.library.LibraryPinsViewModel$loadData$1", m24904f = "LibraryPinsViewModel.kt", m24905l = {C13449BR.gradientColorOverride, C13449BR.hasVariation}, m24906m = "invokeSuspend")
    public static final class C12595b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public AbstractC10525l f44936a;

        /* JADX INFO: renamed from: b */
        public int f44937b;

        public C12595b(Continuation<? super C12595b> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LibraryPinsViewModel.this.new C12595b(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12595b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x005e A[Catch: b -> 0x00a3, TryCatch #0 {b -> 0x00a3, blocks: (B:7:0x0013, B:21:0x0058, B:23:0x005e, B:29:0x009f, B:24:0x0062, B:26:0x006b, B:28:0x009c, B:27:0x007d, B:11:0x001f, B:17:0x003c, B:14:0x0026), top: B:34:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:24:0x0062 A[Catch: b -> 0x00a3, TryCatch #0 {b -> 0x00a3, blocks: (B:7:0x0013, B:21:0x0058, B:23:0x005e, B:29:0x009f, B:24:0x0062, B:26:0x006b, B:28:0x009c, B:27:0x007d, B:11:0x001f, B:17:0x003c, B:14:0x0026), top: B:34:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:26:0x006b A[Catch: b -> 0x00a3, TryCatch #0 {b -> 0x00a3, blocks: (B:7:0x0013, B:21:0x0058, B:23:0x005e, B:29:0x009f, B:24:0x0062, B:26:0x006b, B:28:0x009c, B:27:0x007d, B:11:0x001f, B:17:0x003c, B:14:0x0026), top: B:34:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:27:0x007d A[Catch: b -> 0x00a3, TryCatch #0 {b -> 0x00a3, blocks: (B:7:0x0013, B:21:0x0058, B:23:0x005e, B:29:0x009f, B:24:0x0062, B:26:0x006b, B:28:0x009c, B:27:0x007d, B:11:0x001f, B:17:0x003c, B:14:0x0026), top: B:34:0x000b }] */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws Exception {
            AbstractC10525l abstractC10525l;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f44937b;
            LibraryPinsViewModel libraryPinsViewModel = LibraryPinsViewModel.this;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    AbstractC25927m<AbstractC10525l> libraryPins = new LibraryQueryHelper(libraryPinsViewModel.isDownloadedMusicMode()).getLibraryPins();
                    this.f44937b = 1;
                    obj = C15515P0.m19376a(libraryPins, this);
                    if (obj == enumC18475a) {
                    }
                    return enumC18475a;
                }
                if (i10 == 1) {
                    C8541r.m11034b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    abstractC10525l = this.f44936a;
                    C8541r.m11034b(obj);
                }
                if (abstractC10525l.getItemCount() > 0) {
                    libraryPinsViewModel.hasLoadedOnce = true;
                } else {
                    String unused = LibraryPinsViewModel.TAG;
                    if (libraryPinsViewModel.isDownloadedMusicMode()) {
                        libraryPinsViewModel.setError(libraryPinsViewModel.getString(R.string.empty_downloads_error_title), libraryPinsViewModel.getString(R.string.empty_downloads_error_desc));
                    } else {
                        String string = libraryPinsViewModel.getContext().getString(R.string.empty_library_empty_title);
                        C19981l.m26524f(string, "getString(...)");
                        String string2 = libraryPinsViewModel.getContext().getString(R.string.empty_library_empty_desc);
                        C19981l.m26524f(string2, "getString(...)");
                        libraryPinsViewModel.setError(string, string2);
                    }
                    libraryPinsViewModel.isLoadInProgress = false;
                }
                abstractC10525l.release();
                return Unit.f64582a;
                C19981l.m26524f(obj, "toSuspendable(...)");
                AbstractC10525l abstractC10525l2 = (AbstractC10525l) obj;
                String unused2 = LibraryPinsViewModel.TAG;
                abstractC10525l2.getItemCount();
                abstractC10525l2.toString();
                this.f44936a = abstractC10525l2;
                this.f44937b = 2;
                if (libraryPinsViewModel.loadData(abstractC10525l2, this) != enumC18475a) {
                    abstractC10525l = abstractC10525l2;
                    if (abstractC10525l.getItemCount() > 0) {
                        libraryPinsViewModel.hasLoadedOnce = true;
                    } else {
                        String unused3 = LibraryPinsViewModel.TAG;
                        if (libraryPinsViewModel.isDownloadedMusicMode()) {
                            libraryPinsViewModel.setError(libraryPinsViewModel.getString(R.string.empty_downloads_error_title), libraryPinsViewModel.getString(R.string.empty_downloads_error_desc));
                        } else {
                            String string3 = libraryPinsViewModel.getContext().getString(R.string.empty_library_empty_title);
                            C19981l.m26524f(string3, "getString(...)");
                            String string4 = libraryPinsViewModel.getContext().getString(R.string.empty_library_empty_desc);
                            C19981l.m26524f(string4, "getString(...)");
                            libraryPinsViewModel.setError(string3, string4);
                        }
                        libraryPinsViewModel.isLoadInProgress = false;
                    }
                    abstractC10525l.release();
                    return Unit.f64582a;
                }
                return enumC18475a;
            } catch (C0076b unused4) {
                String unused5 = LibraryPinsViewModel.TAG;
                libraryPinsViewModel.isLoadInProgress = false;
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.LibraryPinsViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.library.LibraryPinsViewModel", m24904f = "LibraryPinsViewModel.kt", m24905l = {C13449BR.isDigitalMaster}, m24906m = "loadData")
    public static final class C12596c extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public LibraryPinsViewModel f44939a;

        /* JADX INFO: renamed from: b */
        public ArrayList f44940b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f44941c;

        /* JADX INFO: renamed from: e */
        public int f44943e;

        public C12596c(Continuation<? super C12596c> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f44941c = obj;
            this.f44943e |= Integer.MIN_VALUE;
            return LibraryPinsViewModel.this.loadData(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.LibraryPinsViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12597d<T> implements InterfaceC4866h {
        public C12597d() {
        }

        @Override // p355Qj.InterfaceC4866h
        public final Object emit(Object obj, Continuation continuation) {
            String unused = LibraryPinsViewModel.TAG;
            LibraryPinsViewModel.this.onCloudServiceUpdate((C24320c) obj);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.LibraryPinsViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.library.LibraryPinsViewModel$onStart$1", m24904f = "LibraryPinsViewModel.kt", m24905l = {98, 99}, m24906m = "invokeSuspend")
    public static final class C12598e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f44945a;

        /* JADX INFO: renamed from: com.apple.android.music.library.LibraryPinsViewModel$e$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.library.LibraryPinsViewModel$onStart$1$1", m24904f = "LibraryPinsViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<Boolean, Continuation<? super Boolean>, Object> {

            /* JADX INFO: renamed from: a */
            public /* synthetic */ Object f44947a;

            public a() {
                throw null;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(2, continuation);
                aVar.f44947a = obj;
                return aVar;
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(Boolean bool, Continuation<? super Boolean> continuation) {
                return ((a) create(bool, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                C8541r.m11034b(obj);
                return Boolean.valueOf(C19981l.m26521c((Boolean) this.f44947a, Boolean.TRUE));
            }
        }

        public C12598e(Continuation<? super C12598e> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LibraryPinsViewModel.this.new C12598e(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12598e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0041, code lost:
        
            if (r5.f44946b.observeCloudServiceUpdates(r5) == r0) goto L15;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f44945a;
            if (i10 != 0) {
                if (i10 == 1) {
                    C8541r.m11034b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            C7847c c7847c = C10503a.f38360F;
            C19981l.m26524f(c7847c, "libraryCreationObservable(...)");
            C4854b c4854bM32193a = C25772j.m32193a(c7847c);
            a aVar = new a(2, null);
            this.f44945a = 1;
            if (C12947Q0.m16693w(c4854bM32193a, aVar, this) != enumC18475a) {
            }
            return enumC18475a;
            this.f44945a = 2;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.LibraryPinsViewModel$f */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.library.LibraryPinsViewModel$onStart$2", m24904f = "LibraryPinsViewModel.kt", m24905l = {104}, m24906m = "invokeSuspend")
    public static final class C12599f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f44948a;

        public C12599f(Continuation<? super C12599f> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LibraryPinsViewModel.this.new C12599f(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12599f) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f44948a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f44948a = 1;
                if (LibraryPinsViewModel.this.observeCloudServiceUpdates(this) == enumC18475a) {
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

    /* JADX INFO: renamed from: com.apple.android.music.library.LibraryPinsViewModel$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12600g extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = LibraryPinsViewModel.TAG;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.LibraryPinsViewModel$h */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.library.LibraryPinsViewModel$updatePinItemNewPositions$2", m24904f = "LibraryPinsViewModel.kt", m24905l = {C13449BR.progress}, m24906m = "invokeSuspend")
    public static final class C12601h extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f44950a;

        public C12601h(Continuation<? super C12601h> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LibraryPinsViewModel.this.new C12601h(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12601h) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f44950a;
            LibraryPinsViewModel libraryPinsViewModel = LibraryPinsViewModel.this;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    libraryPinsViewModel.isCommitingEditChanges.set(true);
                    String unused = LibraryPinsViewModel.TAG;
                    String unused2 = LibraryPinsViewModel.TAG;
                    String unused3 = LibraryPinsViewModel.TAG;
                    int i11 = 0;
                    for (Object obj2 : (Iterable) libraryPinsViewModel._pinItems.getValue()) {
                        int i12 = i11 + 1;
                        if (i11 < 0) {
                            C10076o.m14396z();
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
                    C1371q c1371q = C1371q.f4149a;
                    ArrayList arrayList = libraryPinsViewModel.originalPinnedItemList;
                    List list = (List) libraryPinsViewModel._pinItems.getValue();
                    this.f44950a = 1;
                    if (c1371q.m2331b(arrayList, list, this) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                String unused6 = LibraryPinsViewModel.TAG;
                libraryPinsViewModel.originalPinnedItemList.size();
                Objects.toString(libraryPinsViewModel.originalPinnedItemList);
                libraryPinsViewModel.originalPinnedItemList.clear();
                libraryPinsViewModel.isCommitingEditChanges.set(false);
                return Unit.f64582a;
            } catch (Throwable th2) {
                libraryPinsViewModel.isCommitingEditChanges.set(false);
                throw th2;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LibraryPinsViewModel(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
        C4901y0 c4901y0M7132a = C4903z0.m7132a(C10085x.f36819a);
        this._pinItems = c4901y0M7132a;
        this.pinItems = C12947Q0.m16676f(c4901y0M7132a);
        C4901y0 c4901y0M7132a2 = C4903z0.m7132a("");
        this._errorTitle = c4901y0M7132a2;
        this.errorTitle = C12947Q0.m16676f(c4901y0M7132a2);
        C4901y0 c4901y0M7132a3 = C4903z0.m7132a("");
        this._errorDescription = c4901y0M7132a3;
        this.errorDescription = C12947Q0.m16676f(c4901y0M7132a3);
        Boolean bool = Boolean.FALSE;
        C4901y0 c4901y0M7132a4 = C4903z0.m7132a(bool);
        this._libraryPinsState = c4901y0M7132a4;
        this.libraryPinsState = C12947Q0.m16676f(c4901y0M7132a4);
        C4901y0 c4901y0M7132a5 = C4903z0.m7132a(bool);
        this._libraryRefreshingSate = c4901y0M7132a5;
        this.libraryRefreshingState = C12947Q0.m16676f(c4901y0M7132a5);
        this.downloadsSvQueryResultVersionNumber = -1;
        this.isCommitingEditChanges = new AtomicBoolean(false);
        this.compositeDisposable = new C0135a();
        this.originalPinnedItemList = new ArrayList<>();
        this.currentLibraryState = LibraryState.NORMAL;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Context getContext() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        return AppleMusicApplication.C10541a.m15193a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getString(int id2) {
        String string = getContext().getString(id2);
        C19981l.m26524f(string, "getString(...)");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isDownloadedMusicMode() {
        return this.currentLibraryState == LibraryState.DOWNLOADED_MUSIC;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object observeCloudServiceUpdates(Continuation<? super Unit> continuation) {
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            return Unit.f64582a;
        }
        C7846b c7846b = ((C10503a) mediaLibraryM15114d0).f38382r;
        C19981l.m26524f(c7846b, "cloudServiceObservable(...)");
        Object objCollect = C25772j.m32193a(c7846b).collect(new C12597d(), continuation);
        return objCollect == EnumC18475a.COROUTINE_SUSPENDED ? objCollect : Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onCloudServiceUpdate(C24320c cloudServiceEvent) {
        Objects.toString(cloudServiceEvent != null ? cloudServiceEvent.f82168a : null);
        if (cloudServiceEvent == null) {
            return;
        }
        C24320c.a aVar = cloudServiceEvent.f82168a;
        if (aVar == C24320c.a.REVISION_NUMBER_UPDATE || aVar == C24320c.a.ENTITY_CHANGE_EVENT) {
            loadData();
        }
    }

    private final void swipeRefreshLibraryUpdateCallback() {
        int i10;
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            updatePullToRefreshState(false);
            return;
        }
        C10503a c10503a = (C10503a) mediaLibraryM15114d0;
        int iM15135q0 = (int) c10503a.m15135q0();
        int i11 = this.svQueryResultVersionNumber;
        if (i11 == 0 || i11 != iM15135q0) {
            loadData();
        } else if (!isDownloadedMusicMode() || (i10 = this.downloadsSvQueryResultVersionNumber) == -1 || i10 == ((int) c10503a.m15120a0())) {
            updatePullToRefreshState(false);
        } else {
            loadData();
        }
    }

    public final void cacheNewItemPositions(List<? extends MediaEntity> newLibItemPositions) {
        C19981l.m26525g(newLibItemPositions, "newLibItemPositions");
        newLibItemPositions.size();
        this._pinItems.setValue(C10083v.m14426M0(newLibItemPositions));
    }

    public final void createView() {
        int i10;
        boolean zIsDownloadedMusicMode = isDownloadedMusicMode();
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (isDownloadedMusicMode() != this.priorShowDownloaded || !this.hasLoadedOnce) {
            loadData();
        } else if (mediaLibraryM15114d0 != null) {
            C10503a c10503a = (C10503a) mediaLibraryM15114d0;
            if (this.svQueryResultVersionNumber != ((int) c10503a.m15135q0())) {
                loadData();
            } else if (isDownloadedMusicMode() && (i10 = this.downloadsSvQueryResultVersionNumber) != -1 && i10 != ((int) c10503a.m15120a0())) {
                loadData();
            }
        }
        this.priorShowDownloaded = zIsDownloadedMusicMode;
    }

    public final LibraryState getCurrentLibraryState() {
        return this.currentLibraryState;
    }

    public final InterfaceC4899x0<String> getErrorDescription() {
        return this.errorDescription;
    }

    public final InterfaceC4899x0<String> getErrorTitle() {
        return this.errorTitle;
    }

    public final InterfaceC4899x0<Boolean> getLibraryPinsState() {
        return this.libraryPinsState;
    }

    public final InterfaceC4899x0<Boolean> getLibraryRefreshingState() {
        return this.libraryRefreshingState;
    }

    public final InterfaceC4899x0<List<MediaEntity>> getPinItems() {
        return this.pinItems;
    }

    public final int getPlaylistTrackCount() {
        return this.playlistTrackCount;
    }

    public final boolean isEditMode() {
        return this._libraryPinsState.getValue().booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object loadData(AbstractC10525l abstractC10525l, Continuation<? super Unit> continuation) {
        C12596c c12596c;
        ArrayList arrayList;
        int itemCount;
        if (continuation instanceof C12596c) {
            c12596c = (C12596c) continuation;
            int i10 = c12596c.f44943e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c12596c.f44943e = i10 - Integer.MIN_VALUE;
            } else {
                c12596c = new C12596c(continuation);
            }
        } else {
            c12596c = new C12596c(continuation);
        }
        Object obj = c12596c.f44941c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c12596c.f44943e;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            this.svQueryResultVersionNumber = abstractC10525l.m15166l();
            this.downloadsSvQueryResultVersionNumber = abstractC10525l.m15165k();
            arrayList = new ArrayList();
            if (abstractC10525l.getItemCount() > 0 && (itemCount = abstractC10525l.getItemCount() - 1) >= 0) {
                int i12 = 0;
                while (true) {
                    MediaEntity mediaEntityM1173i = C0589e.m1173i(abstractC10525l.getItemAtIndex(i12));
                    mediaEntityM1173i.getTitle();
                    mediaEntityM1173i.getId();
                    LibraryAttributes libraryAttributes = mediaEntityM1173i.getLibraryAttributes();
                    if (libraryAttributes != null) {
                        new Integer(libraryAttributes.getPinAction());
                    }
                    arrayList.add(mediaEntityM1173i);
                    if (i12 == itemCount) {
                        break;
                    }
                    i12++;
                }
            }
            LibraryViewModel.Companion companion = LibraryViewModel.INSTANCE;
            c12596c.f44939a = this;
            c12596c.f44940b = arrayList;
            c12596c.f44943e = 1;
            if (companion.m16640a(arrayList, c12596c) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ArrayList arrayList2 = c12596c.f44940b;
            LibraryPinsViewModel libraryPinsViewModel = c12596c.f44939a;
            C8541r.m11034b(obj);
            arrayList = arrayList2;
            this = libraryPinsViewModel;
        }
        this._pinItems.setValue(arrayList);
        this.fullReload = false;
        this.isLoadInProgress = false;
        this.updatePullToRefreshState(false);
        return Unit.f64582a;
    }

    @Override // androidx.lifecycle.AbstractC9159b0
    public void onCleared() {
        super.onCleared();
        InterfaceC4124r0 interfaceC4124r0 = this.mediaLibraryCreationJob;
        if (interfaceC4124r0 != null) {
            interfaceC4124r0.mo6132a(null);
        }
        this.mediaLibraryCreationJob = null;
        this.compositeDisposable.m317d();
    }

    public final void onDownloadedLibraryStateChanged() {
        this.fullReload = true;
    }

    public final void onRefresh() {
        swipeRefreshLibraryUpdateCallback();
    }

    public final void onStart() {
        InterfaceC4124r0 interfaceC4124r0;
        InterfaceC4124r0 interfaceC4124r1 = this.mediaLibraryCreationJob;
        if (interfaceC4124r1 != null && interfaceC4124r1.isActive() && (interfaceC4124r0 = this.mediaLibraryCreationJob) != null) {
            interfaceC4124r0.mo6132a(null);
        }
        if (C10503a.m15114d0() == null) {
            this.mediaLibraryCreationJob = C4101g.m6221c(C9161c0.m12808a(this), null, null, new C12598e(null), 3);
        } else {
            this.mediaLibraryCreationJob = C4101g.m6221c(C9161c0.m12808a(this), null, null, new C12599f(null), 3);
        }
    }

    public final void parseArguments(Bundle bundle) {
        C19981l.m26525g(bundle, "bundle");
        this.playlistSessionId = bundle.getInt("intent_key_playlist_edit_ongoing", -1);
        this.playlistTrackCount = bundle.getInt("intent_key_playlist_track_count", 0);
    }

    public final void removePinItemFromCache(MediaEntity mediaEntity) {
        C19981l.m26525g(mediaEntity, "mediaEntity");
        InterfaceC4871j0<List<MediaEntity>> interfaceC4871j0 = this._pinItems;
        ArrayList arrayListM14428O0 = C10083v.m14428O0(interfaceC4871j0.getValue());
        arrayListM14428O0.remove(mediaEntity);
        interfaceC4871j0.setValue(arrayListM14428O0);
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
        C19981l.m26525g(title, "title");
        C19981l.m26525g(description, "description");
        this._errorTitle.setValue(title);
        this._errorDescription.setValue(description);
    }

    public final void updatePinItemNewPositions() {
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null || ((C10503a) mediaLibraryM15114d0).isReady()) {
            C4101g.m6221c(C9161c0.m12808a(this), new C12600g(InterfaceC4046D.a.f13735a), null, new C12601h(null), 2);
        }
    }

    public final void updatePullToRefreshState(boolean isRefreshing) {
        this._libraryRefreshingSate.setValue(Boolean.valueOf(isRefreshing));
    }

    public final void loadData() {
        this.isCommitingEditChanges.get();
        isEditMode();
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C12595b(null), 3);
    }
}
