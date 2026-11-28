package com.apple.android.music.common;

import ai.C8541r;
import android.content.Context;
import androidx.lifecycle.AbstractC9159b0;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.C9180n;
import androidx.lifecycle.MutableLiveData;
import bi.C10060L;
import bi.C10075n;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.LibraryAlbum;
import com.apple.android.music.mediaapi.models.LibraryPlaylist;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Playlist;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.repository.MediaApiRepository;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd;
import com.apple.android.music.model.ArtworkVariantType;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.extensions.DelegatingCollectionItemView;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.viewmodel.InterfaceC15614a;
import com.apple.android.music.viewmodel.InterfaceC15616c;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.IOException;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p064Ck.C0660H;
import p280N6.C3918f;
import p292Nj.C4054H;
import p292Nj.C4073Q0;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p355Qj.C4835I;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p658gc.C18715d;
import p689i7.EnumC19125j;
import p712ja.C19465u0;
import p803oi.InterfaceC21237p;
import p926w6.C24318a;
import p926w6.C24320c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\t\b\u0017\u0018\u0000 >2\u00020\u0001:\u0001?B9\b\u0007\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0012\u001a\u00020\u000b2\b\b\u0001\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u000b¢\u0006\u0004\b\u0017\u0010\rJ\u000f\u0010\u0018\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0018\u0010\rJ\u0017\u0010\u001b\u001a\u00020\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0084@¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010!\u001a\u00020\u000b2\b\u0010 \u001a\u0004\u0018\u00010\u0019H\u0084@¢\u0006\u0004\b!\u0010\u001fJ\u000f\u0010\"\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\"\u0010\rR\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0004@\u0004X\u0085\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010#R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0004@\u0004X\u0085\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010#R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0004@\u0004X\u0085\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010$R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0004@\u0004X\u0085\u000e¢\u0006\u0006\n\u0004\b\b\u0010%R$\u0010'\u001a\u00020\u00142\u0006\u0010&\u001a\u00020\u00148\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010\u0016R\"\u0010+\u001a\u00020*8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b+\u0010-\"\u0004\b.\u0010/R\u0016\u00101\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0013\u00106\u001a\u0004\u0018\u0001038F¢\u0006\u0006\u001a\u0004\b4\u00105R\u0011\u0010:\u001a\u0002078F¢\u0006\u0006\u001a\u0004\b8\u00109R\u0011\u0010=\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b;\u0010<¨\u0006@"}, m26487d2 = {"Lcom/apple/android/music/common/BaseViewModel;", "Landroidx/lifecycle/b0;", "Lcom/apple/android/music/viewmodel/a;", "activityLevelAttributesReaderInterface", "playerLevelAttributesReaderInterface", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "<init>", "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V", "", "startListeningCloudServiceEvents", "()V", "", "code", "", "payload", "setAndNotifyActivityAttributeChange", "(ILjava/lang/Object;)V", "", "canLoadContent", "()Z", "updateNetworkConnectionStatus", "reloadFromCloudServiceEvent", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "mediaEntity", "updateLibraryAttributesForItem", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "queryLibraryAttributesFromSource", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "responseCollection", "fetchLibraryArtworksIfNeeded", "onCleared", "Lcom/apple/android/music/viewmodel/a;", "Lcom/apple/android/music/library2/LibraryViewModel;", "Lcom/apple/android/music/viewmodel/c;", "value", "hasNetworkConnection", "Z", "getHasNetworkConnection", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isCatalogSubmitted", "Ljava/util/concurrent/atomic/AtomicBoolean;", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "setCatalogSubmitted", "(Ljava/util/concurrent/atomic/AtomicBoolean;)V", "Lcom/apple/android/music/common/B;", "cloudServiceEventsListener", "Lcom/apple/android/music/common/B;", "", "getCurrentPlaybackId", "()Ljava/lang/String;", "currentPlaybackId", "", "getCurrentPlaybackPersistentId", "()J", "currentPlaybackPersistentId", "getCurrentPlaybackState", "()I", "currentPlaybackState", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public class BaseViewModel extends AbstractC9159b0 {
    public static final int $stable = 8;
    public static final long MOTION_ARTWORK_TIMEOUT_MS = 5000;
    private static final String TAG = "BaseViewModel";
    protected InterfaceC15614a activityLevelAttributesReaderInterface;
    private C11422B cloudServiceEventsListener;
    private boolean hasNetworkConnection;
    private AtomicBoolean isCatalogSubmitted;
    protected LibraryViewModel libraryViewModel;
    protected InterfaceC15616c notifyActivityOfChanges;
    protected InterfaceC15614a playerLevelAttributesReaderInterface;

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.BaseViewModel", m24904f = "BaseViewModel.kt", m24905l = {C13449BR.hideEndMargin, C13449BR.isPronunciationRtl}, m24906m = "fetchLibraryArtworksIfNeeded")
    public static final class C11485b extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public BaseViewModel f41569a;

        /* JADX INFO: renamed from: b */
        public MediaEntity f41570b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f41571c;

        /* JADX INFO: renamed from: e */
        public int f41573e;

        public C11485b(Continuation<? super C11485b> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f41571c = obj;
            this.f41573e |= Integer.MIN_VALUE;
            return BaseViewModel.this.fetchLibraryArtworksIfNeeded(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.BaseViewModel$fetchLibraryArtworksIfNeeded$2", m24904f = "BaseViewModel.kt", m24905l = {C13449BR.isSeeAllInvisible}, m24906m = "invokeSuspend")
    public static final class C11486c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f41574a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ MutableLiveData<String[]> f41575b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ long f41576c;

        /* JADX INFO: renamed from: com.apple.android.music.common.BaseViewModel$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {
            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                System.currentTimeMillis();
                String unused = BaseViewModel.TAG;
                int length = ((String[]) obj).length;
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11486c(MutableLiveData<String[]> mutableLiveData, long j10, Continuation<? super C11486c> continuation) {
            super(2, continuation);
            this.f41575b = mutableLiveData;
            this.f41576c = j10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11486c(this.f41575b, this.f41576c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11486c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f41574a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C4835I c4835iM16668F = C12947Q0.m16668F(C9180n.m12818a(this.f41575b), 1);
                a aVar = new a();
                this.f41574a = 1;
                if (c4835iM16668F.collect(aVar, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.BaseViewModel", m24904f = "BaseViewModel.kt", m24905l = {C13449BR.forceLyricsButtonEnabled}, m24906m = "queryLibraryAttributesFromSource")
    public static final class C11487d extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public C19964F f41577a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f41578b;

        /* JADX INFO: renamed from: d */
        public int f41580d;

        public C11487d(Continuation<? super C11487d> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f41578b = obj;
            this.f41580d |= Integer.MIN_VALUE;
            return BaseViewModel.this.queryLibraryAttributesFromSource(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11488e<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C19964F<LibraryAttributes> f41581a;

        public C11488e(C19964F<LibraryAttributes> c19964f) {
            this.f41581a = c19964f;
        }

        @Override // p355Qj.InterfaceC4866h
        public final Object emit(Object obj, Continuation continuation) {
            MediaEntity[] data;
            MediaEntity[] data2;
            MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
            String unused = BaseViewModel.TAG;
            if (mediaApiResponse != null && (data2 = mediaApiResponse.getData()) != null) {
                new Integer(data2.length);
            }
            MediaEntity mediaEntity = null;
            if (mediaApiResponse != null && (data = mediaApiResponse.getData()) != null) {
                if (data.length == 0) {
                    data = null;
                }
                if (data != null) {
                    mediaEntity = (MediaEntity) C10075n.m14359S(data);
                }
            }
            if (mediaEntity != null) {
                String unused2 = BaseViewModel.TAG;
                mediaEntity.getTitle();
                mediaEntity.getId();
                mediaEntity.getPersistentId();
                Objects.toString(mediaEntity.getLibraryAttributes());
                this.f41581a.f64587a = (T) mediaEntity.getLibraryAttributes();
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseViewModel$f */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.BaseViewModel$updateLibraryAttributesForItem$1", m24904f = "BaseViewModel.kt", m24905l = {C13449BR.drawableResId}, m24906m = "invokeSuspend")
    public static final class C11489f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f41582a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ MediaEntity f41584c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11489f(MediaEntity mediaEntity, Continuation<? super C11489f> continuation) {
            super(2, continuation);
            this.f41584c = mediaEntity;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BaseViewModel.this.new C11489f(this.f41584c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11489f) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f41582a;
            MediaEntity mediaEntity = this.f41584c;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f41582a = 1;
                obj = BaseViewModel.this.queryLibraryAttributesFromSource(mediaEntity, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            LibraryAttributes libraryAttributes = (LibraryAttributes) obj;
            if (libraryAttributes != null && mediaEntity != null) {
                mediaEntity.setLibraryAttributes(libraryAttributes);
            }
            return Unit.f64582a;
        }
    }

    public BaseViewModel() {
        this(null, null, null, null, 15, null);
    }

    private final void startListeningCloudServiceEvents() {
        this.cloudServiceEventsListener.m15741b(new C0660H(this, 3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startListeningCloudServiceEvents$lambda$0(BaseViewModel baseViewModel, C24320c c24320c) {
        if ((c24320c != null ? c24320c.f82168a : null) == C24320c.a.REVISION_NUMBER_UPDATE && (c24320c instanceof C24318a)) {
            C24318a c24318a = (C24318a) c24320c;
            if (c24318a.f82165c > c24318a.f82164b) {
                baseViewModel.reloadFromCloudServiceEvent();
            }
        }
        return Unit.f64582a;
    }

    public final boolean canLoadContent() {
        C18715d c18715dM24829d = C18715d.m24829d();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
        c18715dM24829d.getClass();
        boolean zM24831f = C18715d.m24831f(contextM15193a);
        boolean useCellularData = MediaPlaybackPreferences.getInstance().getUseCellularData(AppleMusicApplication.C10541a.m15193a());
        if (!zM24831f) {
            return false;
        }
        if (useCellularData) {
            return true;
        }
        C18715d.m24829d().getClass();
        return C18715d.m24832g();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x012b, code lost:
    
        if (p292Nj.C4076S0.m6183b(5000, r13, r0) == r1) goto L81;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetchLibraryArtworksIfNeeded(MediaEntity mediaEntity, Continuation<? super Unit> continuation) throws IOException {
        C11485b c11485b;
        if (continuation instanceof C11485b) {
            c11485b = (C11485b) continuation;
            int i10 = c11485b.f41573e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c11485b.f41573e = i10 - Integer.MIN_VALUE;
            } else {
                c11485b = new C11485b(continuation);
            }
        } else {
            c11485b = new C11485b(continuation);
        }
        Object objM25680e = c11485b.f41571c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c11485b.f41573e;
        try {
            if (i11 != 0) {
                if (i11 == 1) {
                    mediaEntity = c11485b.f41570b;
                    this = c11485b.f41569a;
                    C8541r.m11034b(objM25680e);
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(objM25680e);
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(objM25680e);
            if (!(mediaEntity instanceof LibraryAlbum) && !(mediaEntity instanceof LibraryPlaylist)) {
                Objects.toString(mediaEntity);
                return Unit.f64582a;
            }
            C19465u0 c19465u0 = C19465u0.f62547a;
            c11485b.f41569a = this;
            c11485b.f41570b = mediaEntity;
            c11485b.f41573e = 1;
            c19465u0.getClass();
            objM25680e = C19465u0.m25828j().m25680e(C19465u0.f62552f, Boolean.TRUE, c11485b);
            if (objM25680e != enumC18475a) {
            }
            return enumC18475a;
            boolean zBooleanValue = ((Boolean) objM25680e).booleanValue();
            if (!C4054H.m6148g(C9161c0.m12808a(this))) {
                return Unit.f64582a;
            }
            LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
            Map<ArtworkVariantType, String> allArtworkTokens = libraryAttributes != null ? libraryAttributes.getAllArtworkTokens() : null;
            if (allArtworkTokens == null || allArtworkTokens.isEmpty()) {
                return Unit.f64582a;
            }
            Long persistentId = mediaEntity.getPersistentId();
            long jLongValue = persistentId != null ? persistentId.longValue() : 0L;
            if (jLongValue == 0) {
                return Unit.f64582a;
            }
            ArtworkVariantType artworkVariantType = ArtworkVariantType.PORTRAIT_MOTION;
            if (!allArtworkTokens.containsKey(artworkVariantType) || !zBooleanValue) {
                artworkVariantType = ArtworkVariantType.PORTRAIT;
                if (!allArtworkTokens.containsKey(artworkVariantType)) {
                    artworkVariantType = ArtworkVariantType.MOTION;
                    if (!allArtworkTokens.containsKey(artworkVariantType) || !zBooleanValue) {
                        artworkVariantType = ArtworkVariantType.DEFAULT;
                        allArtworkTokens.containsKey(artworkVariantType);
                    }
                }
            }
            String str = allArtworkTokens.get(artworkVariantType);
            if (str == null || str.length() == 0) {
                return Unit.f64582a;
            }
            String strM15823q = EnumC11551N.m15823q(jLongValue, str, artworkVariantType);
            if (strM15823q == null || strM15823q.length() == 0) {
                Objects.toString(artworkVariantType);
                return Unit.f64582a;
            }
            String strM25363q = EnumC19125j.INSTANCE.m25363q(strM15823q);
            if (strM25363q != null && strM25363q.length() != 0) {
                mediaEntity.getId();
                return Unit.f64582a;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            CollectionItemView collectionItemView = mediaEntity.toCollectionItemView(null);
            if (collectionItemView == null) {
                return Unit.f64582a;
            }
            MutableLiveData mutableLiveData = new MutableLiveData();
            EnumC11551N.INSTANCE.m15831x(new DelegatingCollectionItemView(collectionItemView, mutableLiveData, false, 4, null), artworkVariantType);
            C11486c c11486c = new C11486c(mutableLiveData, jCurrentTimeMillis, null);
            c11485b.f41569a = null;
            c11485b.f41570b = null;
            c11485b.f41573e = 2;
        } catch (C4073Q0 | CancellationException | Exception unused) {
        }
    }

    public final String getCurrentPlaybackId() {
        InterfaceC15614a interfaceC15614a = this.playerLevelAttributesReaderInterface;
        if (interfaceC15614a != null) {
            return (String) interfaceC15614a.getAttributeValue(41, String.class);
        }
        return null;
    }

    public final long getCurrentPlaybackPersistentId() {
        Long l;
        InterfaceC15614a interfaceC15614a = this.playerLevelAttributesReaderInterface;
        if (interfaceC15614a == null || (l = (Long) interfaceC15614a.getAttributeValue(39, Long.class)) == null) {
            return -1L;
        }
        return l.longValue();
    }

    public final int getCurrentPlaybackState() {
        Integer num;
        InterfaceC15614a interfaceC15614a = this.playerLevelAttributesReaderInterface;
        if (interfaceC15614a == null || (num = (Integer) interfaceC15614a.getAttributeValue(40, Integer.class)) == null) {
            return 0;
        }
        return num.intValue();
    }

    public final boolean getHasNetworkConnection() {
        return this.hasNetworkConnection;
    }

    /* JADX INFO: renamed from: isCatalogSubmitted, reason: from getter */
    public final AtomicBoolean getIsCatalogSubmitted() {
        return this.isCatalogSubmitted;
    }

    @Override // androidx.lifecycle.AbstractC9159b0
    public void onCleared() {
        super.onCleared();
        this.cloudServiceEventsListener.m15740a();
        this.activityLevelAttributesReaderInterface = null;
        this.playerLevelAttributesReaderInterface = null;
        this.libraryViewModel = null;
        this.notifyActivityOfChanges = null;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0055  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object queryLibraryAttributesFromSource(MediaEntity mediaEntity, Continuation<? super LibraryAttributes> continuation) {
        C11487d c11487d;
        String id2;
        MediaEntity album;
        C19964F c19964f;
        if (continuation instanceof C11487d) {
            c11487d = (C11487d) continuation;
            int i10 = c11487d.f41580d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c11487d.f41580d = i10 - Integer.MIN_VALUE;
            } else {
                c11487d = new C11487d(continuation);
            }
        } else {
            c11487d = new C11487d(continuation);
        }
        Object obj = c11487d.f41578b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c11487d.f41580d;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            if (mediaEntity == null || (id2 = mediaEntity.getId()) == null) {
                return null;
            }
            int contentType = mediaEntity.getContentType();
            if (contentType == 3) {
                album = new Album(id2);
            } else if (contentType == 4) {
                album = new Playlist(id2);
            } else if (contentType != 5) {
                album = null;
            } else {
                album = new Album(id2);
            }
            if (album == null) {
                return null;
            }
            album.getId();
            MediaApiQueryCmd.Builder builderWithQueryResults = new MediaApiQueryCmd.Builder().forEntity(album).withMediaLibraryQueryParams(new C3918f(new C3918f.a())).withSources(C10060L.m14334q(new Integer(2))).withQueryResults(false);
            MediaApiRepository companion = MediaApiRepositoryHolder.INSTANCE.getInstance();
            C19964F c19964f2 = new C19964F();
            InterfaceC4864g<MediaApiResponse> interfaceC4864gQueryEntityWithFlow = companion.queryEntityWithFlow(builderWithQueryResults.build());
            C11488e c11488e = new C11488e(c19964f2);
            c11487d.f41577a = c19964f2;
            c11487d.f41580d = 1;
            if (interfaceC4864gQueryEntityWithFlow.collect(c11488e, c11487d) == enumC18475a) {
                return enumC18475a;
            }
            c19964f = c19964f2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c19964f = c11487d.f41577a;
            C8541r.m11034b(obj);
        }
        return c19964f.f64587a;
    }

    public final void setAndNotifyActivityAttributeChange(int code, Object payload) {
        InterfaceC15616c interfaceC15616c = this.notifyActivityOfChanges;
        if (interfaceC15616c != null) {
            interfaceC15616c.setAndNotifyAttributeChange(code, payload);
        }
    }

    public final void setCatalogSubmitted(AtomicBoolean atomicBoolean) {
        C19981l.m26525g(atomicBoolean, "<set-?>");
        this.isCatalogSubmitted = atomicBoolean;
    }

    public final void updateLibraryAttributesForItem(MediaEntity mediaEntity) {
        if (mediaEntity != null) {
            mediaEntity.getTitle();
        }
        if (mediaEntity != null) {
            mediaEntity.getId();
        }
        if (C4054H.m6148g(C9161c0.m12808a(this))) {
            C4101g.m6221c(C9161c0.m12808a(this), null, null, new C11489f(mediaEntity, null), 3);
        }
    }

    public final void updateNetworkConnectionStatus() {
        this.hasNetworkConnection = canLoadContent();
    }

    public BaseViewModel(InterfaceC15614a interfaceC15614a) {
        this(interfaceC15614a, null, null, null, 14, null);
    }

    public BaseViewModel(InterfaceC15614a interfaceC15614a, InterfaceC15614a interfaceC15614a2) {
        this(interfaceC15614a, interfaceC15614a2, null, null, 12, null);
    }

    public BaseViewModel(InterfaceC15614a interfaceC15614a, InterfaceC15614a interfaceC15614a2, LibraryViewModel libraryViewModel) {
        this(interfaceC15614a, interfaceC15614a2, libraryViewModel, null, 8, null);
    }

    public /* synthetic */ BaseViewModel(InterfaceC15614a interfaceC15614a, InterfaceC15614a interfaceC15614a2, LibraryViewModel libraryViewModel, InterfaceC15616c interfaceC15616c, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : interfaceC15614a, (i10 & 2) != 0 ? null : interfaceC15614a2, (i10 & 4) != 0 ? null : libraryViewModel, (i10 & 8) != 0 ? null : interfaceC15616c);
    }

    public BaseViewModel(InterfaceC15614a interfaceC15614a, InterfaceC15614a interfaceC15614a2, LibraryViewModel libraryViewModel, InterfaceC15616c interfaceC15616c) {
        this.activityLevelAttributesReaderInterface = interfaceC15614a;
        this.playerLevelAttributesReaderInterface = interfaceC15614a2;
        this.libraryViewModel = libraryViewModel;
        this.notifyActivityOfChanges = interfaceC15616c;
        this.isCatalogSubmitted = new AtomicBoolean(false);
        this.hasNetworkConnection = canLoadContent();
        this.cloudServiceEventsListener = new C11422B();
        startListeningCloudServiceEvents();
    }

    public void reloadFromCloudServiceEvent() {
    }
}
