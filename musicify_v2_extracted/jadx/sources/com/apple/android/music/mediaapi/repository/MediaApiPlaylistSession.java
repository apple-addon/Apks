package com.apple.android.music.mediaapi.repository;

import C9.C1012e;
import J3.C1367y;
import J6.d;
import J6.f;
import J6.q;
import Nj.G;
import Nj.K;
import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.H;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.medialibrary.results.l;
import com.apple.android.music.connect.activity.ReportConcernViewModel;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.model.CollectionItemView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.F;
import p020ai.InterfaceC2824d;
import p020ai.n;
import p020ai.r;
import p042bi.x;
import p150gi.e;
import p515z9.j;
import p522zh.i;
import p522zh.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC2824d
@Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0014\n\u0002\u0010#\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ7\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0014\u0010\u0015J7\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0016\u0010\u0015J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0086@¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u0004\u0018\u00010\r2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0006H\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b%\u0010&J\u0011\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u001aH\u0016¢\u0006\u0004\b*\u0010\u001fJ\u000f\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020+H\u0016¢\u0006\u0004\b.\u0010-J\u0011\u0010\u0003\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0004\b\u0003\u00100J\u000f\u00101\u001a\u00020\u0013H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0013H\u0016¢\u0006\u0004\b3\u00102J!\u00106\u001a\u0002052\u0006\u0010#\u001a\u00020\"2\b\u00104\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u00020\u00132\u0006\u00108\u001a\u00020+H\u0016¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020+H\u0016¢\u0006\u0004\b;\u0010-J\u001f\u0010>\u001a\u0002052\u0006\u0010<\u001a\u00020\u001a2\u0006\u0010=\u001a\u00020\u001aH\u0016¢\u0006\u0004\b>\u0010?J\u0017\u0010A\u001a\u0002052\u0006\u0010@\u001a\u00020\u001aH\u0016¢\u0006\u0004\bA\u0010BJ\u0019\u0010E\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010D\u0018\u00010CH\u0016¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\u0013H\u0016¢\u0006\u0004\bG\u00102J\u000f\u0010H\u001a\u00020\u001aH\u0016¢\u0006\u0004\bH\u0010\u001fJ\u0015\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00060IH\u0016¢\u0006\u0004\bJ\u0010KJ!\u0010\u0014\u001a\u00020\u00132\u0006\u0010M\u001a\u00020L2\b\u0010N\u001a\u0004\u0018\u00010LH\u0016¢\u0006\u0004\b\u0014\u0010OJ!\u0010\u0016\u001a\u00020\u00132\u0006\u0010M\u001a\u00020L2\b\u0010N\u001a\u0004\u0018\u00010LH\u0016¢\u0006\u0004\b\u0016\u0010OJ'\u0010Q\u001a\u00020\u00132\f\u0010P\u001a\b\u0012\u0004\u0012\u00020L0I2\b\u0010N\u001a\u0004\u0018\u00010LH\u0016¢\u0006\u0004\bQ\u0010RJ!\u0010Q\u001a\u00020\u00132\u0006\u0010S\u001a\u00020\b2\b\u0010T\u001a\u0004\u0018\u00010LH\u0016¢\u0006\u0004\bQ\u0010UJ'\u0010V\u001a\u00020\u00132\f\u0010P\u001a\b\u0012\u0004\u0012\u00020L0I2\b\u0010T\u001a\u0004\u0018\u00010LH\u0016¢\u0006\u0004\bV\u0010RJ!\u0010V\u001a\u00020\u00132\u0006\u0010S\u001a\u00020\b2\b\u0010T\u001a\u0004\u0018\u00010LH\u0016¢\u0006\u0004\bV\u0010UJ\u001f\u0010X\u001a\u00020\u00132\u0006\u0010W\u001a\u00020\r2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\bX\u0010YJ\u001f\u0010Z\u001a\u00020\u00132\u0006\u0010W\u001a\u00020\r2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\bZ\u0010YJ\u0015\u0010\\\u001a\u00020+2\u0006\u0010[\u001a\u00020$¢\u0006\u0004\b\\\u0010]J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010_\u001a\u00020^2\u0006\u0010a\u001a\u00020`H\u0016¢\u0006\u0004\b\u0014\u0010bJ\u0015\u0010d\u001a\b\u0012\u0004\u0012\u00020D0cH\u0016¢\u0006\u0004\bd\u0010eJ\u0017\u0010g\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010fH\u0017¢\u0006\u0004\bg\u0010hJ\u0019\u0010i\u001a\u0004\u0018\u00010L2\u0006\u0010\u001b\u001a\u00020\u001aH\u0017¢\u0006\u0004\bi\u0010jJ'\u0010Q\u001a\u00020\u00132\u000e\u0010l\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010k2\u0006\u0010m\u001a\u00020\rH\u0002¢\u0006\u0004\bQ\u0010nJ'\u0010V\u001a\u00020\u00132\u000e\u0010l\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010k2\u0006\u0010m\u001a\u00020\rH\u0002¢\u0006\u0004\bV\u0010nJ\u0017\u0010o\u001a\u00020\u00132\u0006\u0010[\u001a\u00020$H\u0002¢\u0006\u0004\bo\u0010pJ\u0017\u0010q\u001a\u00020\u00132\u0006\u0010[\u001a\u00020$H\u0002¢\u0006\u0004\bq\u0010pJ\u000f\u0010r\u001a\u00020\u0013H\u0002¢\u0006\u0004\br\u00102R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010s\u001a\u0004\bt\u0010u\"\u0004\bv\u0010wR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010x\u001a\u0004\by\u0010zR\u0018\u0010{\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010|R\u001c\u0010~\u001a\n }*\u0004\u0018\u00010$0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u001e\u0010\u0081\u0001\u001a\t\u0012\u0004\u0012\u00020$0\u0080\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001¨\u0006\u0083\u0001"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;", "LJ6/f;", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$PlaylistEditSessionType;", "sessionType", "LNj/G;", "scope", "", "playlistPid", "Lcom/apple/android/medialibrary/results/l;", "svQueryResults", "parentPid", "<init>", "(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$PlaylistEditSessionType;LNj/G;JLcom/apple/android/medialibrary/results/l;J)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "mediaEntity", "mediaEntitySource", "Landroid/os/Bundle;", "mediaEntityBundle", "mediaEntitySourceBundle", "", "addEntity", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;Landroid/os/Bundle;)V", "removeEntity", "Lcom/apple/android/medialibrary/results/c;", "savePlaylist", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "index", "getMediaEntityAtIndex", "(I)Lcom/apple/android/music/mediaapi/models/MediaEntity;", ReportConcernViewModel.RAC_REQUEST_PARAM_SESSION_ID, "()I", "playlistPersistentID", "()J", "LJ6/f$a;", "propertyType", "", "getPlaylistProperty", "(LJ6/f$a;)Ljava/lang/String;", "LJ6/e;", "sessionRegistry", "()LJ6/e;", "numOfItems", "", "wasChanged", "()Z", "isSaved", "LJ6/f$b;", "()LJ6/f$b;", "saveActiveSession", "()V", "discardActiveSession", "propertyValue", "Lcom/apple/android/medialibrary/results/SVMediaError;", "setPlaylistProperty", "(LJ6/f$a;Ljava/lang/String;)Lcom/apple/android/medialibrary/results/SVMediaError;", "visible", "makePlaylistVisible", "(Z)V", "isPlaylistVisible", "itemIdx", "destinyIdx", "moveItemToIdx", "(II)Lcom/apple/android/medialibrary/results/SVMediaError;", "idx", "removeItemAtIdx", "(I)Lcom/apple/android/medialibrary/results/SVMediaError;", "Landroidx/lifecycle/H;", "Lcom/apple/android/medialibrary/playlist/events/f;", "sessionLiveData", "()Landroidx/lifecycle/H;", "release", "getItemsSizeFromCurrentSession", "", "getPlaylistItemsIdsToSave", "()Ljava/util/List;", "Lcom/apple/android/music/model/CollectionItemView;", "collectionItemView", "sourceCollectionItemView", "(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;)V", "collectionItemViewList", "addEntities", "(Ljava/util/List;Lcom/apple/android/music/model/CollectionItemView;)V", "entitySvQueryResults", "sourceCollection", "(Lcom/apple/android/medialibrary/results/l;Lcom/apple/android/music/model/CollectionItemView;)V", "removeEntities", "containerMediaEntity", "addCollectionEntity", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/medialibrary/results/l;)V", "removeCollectionEntity", "id", "isCollectionFullySelected", "(Ljava/lang/String;)Z", "LM6/d;", "itemInfo", "Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/LookupItem$LookupItemPtr;", "lookupItem", "(LM6/d;Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/LookupItem$LookupItemPtr;)V", "Lzh/i;", "sessionObservable", "()Lzh/i;", "Lzh/m;", "save", "()Lzh/m;", "getItemAtIndex", "(I)Lcom/apple/android/music/model/CollectionItemView;", "", "mediaEntityArray", "sourceItem", "([Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "addCollectionFullySelected", "(Ljava/lang/String;)V", "removeCollectionFullySelected", "throwDeprecatedException", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$PlaylistEditSessionType;", "getSessionType", "()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$PlaylistEditSessionType;", "setSessionType", "(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$PlaylistEditSessionType;)V", "Lcom/apple/android/medialibrary/results/l;", "getSvQueryResults", "()Lcom/apple/android/medialibrary/results/l;", "svPlaylistSession", "LJ6/f;", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "", "collectionsFullySelected", "Ljava/util/Set;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MediaApiPlaylistSession implements f {
    private final String TAG;
    private final Set<String> collectionsFullySelected;
    private MediaApiRepository.PlaylistEditSessionType sessionType;
    private f svPlaylistSession;
    private final l svQueryResults;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MediaApiRepository.PlaylistEditSessionType.values().length];
            try {
                iArr[MediaApiRepository.PlaylistEditSessionType.NEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MediaApiRepository.PlaylistEditSessionType.EXISTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiPlaylistSession$savePlaylist$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.mediaapi.repository.MediaApiPlaylistSession", f = "MediaApiPlaylistSession.kt", l = {73}, m = "savePlaylist")
    public static final class AnonymousClass1 extends p150gi.c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaApiPlaylistSession.this.savePlaylist(this);
        }
    }

    public MediaApiPlaylistSession(MediaApiRepository.PlaylistEditSessionType sessionType, G scope, long j10, l collectionQueryResults, long j11) throws A6.b {
        A6.b bVar;
        kotlin.jvm.internal.l.g(sessionType, "sessionType");
        kotlin.jvm.internal.l.g(scope, "scope");
        this.sessionType = sessionType;
        this.svQueryResults = collectionQueryResults;
        this.TAG = "MediaApiPlaylistSession";
        this.collectionsFullySelected = new LinkedHashSet();
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 != null) {
            int i10 = WhenMappings.$EnumSwitchMapping$0[this.sessionType.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new n();
                }
                com.apple.android.medialibrary.library.a aVar = (com.apple.android.medialibrary.library.a) mediaLibraryD0;
                q qVar = null;
                if (aVar.isReady()) {
                    HashMap<Integer, f> map = aVar.f37780i;
                    int size = map.size();
                    try {
                        SVMediaLibrary.SVMediaLibraryPtr library = aVar.f37778g;
                        E6.a operationManager = aVar.f37775d;
                        E5.b idGenerator = aVar.f37776e;
                        kotlin.jvm.internal.l.g(library, "library");
                        kotlin.jvm.internal.l.g(collectionQueryResults, "collectionQueryResults");
                        kotlin.jvm.internal.l.g(operationManager, "operationManager");
                        kotlin.jvm.internal.l.g(idGenerator, "idGenerator");
                        q qVar2 = new q(library, collectionQueryResults, size, aVar, operationManager, idGenerator);
                        try {
                            map.put(Integer.valueOf(size), qVar2);
                            qVar = qVar2;
                        } catch (A6.b e10) {
                            bVar = e10;
                            qVar = qVar2;
                            bVar.getMessage();
                        }
                    } catch (A6.b e11) {
                        bVar = e11;
                    }
                }
                this.svPlaylistSession = qVar;
                return;
            }
            com.apple.android.medialibrary.library.a aVar2 = (com.apple.android.medialibrary.library.a) mediaLibraryD0;
            if (!aVar2.isReady()) {
                throw new A6.b("createPlaylistSession error, state = " + aVar2.f37779h);
            }
            HashMap<Integer, f> map2 = aVar2.f37780i;
            int size2 = map2.size();
            SVMediaLibrary.SVMediaLibraryPtr library2 = aVar2.f37778g;
            kotlin.jvm.internal.l.g(library2, "library");
            E6.a operationManager2 = aVar2.f37775d;
            kotlin.jvm.internal.l.g(operationManager2, "operationManager");
            E5.b idGenerator2 = aVar2.f37776e;
            kotlin.jvm.internal.l.g(idGenerator2, "idGenerator");
            q qVar3 = new q();
            qVar3.f9225f = new J6.e();
            ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
            kotlin.jvm.internal.l.f(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
            qVar3.f9228i = executorServiceNewSingleThreadExecutor;
            ExecutorService executorServiceNewSingleThreadExecutor2 = Executors.newSingleThreadExecutor();
            kotlin.jvm.internal.l.f(executorServiceNewSingleThreadExecutor2, "newSingleThreadExecutor(...)");
            qVar3.f9229j = executorServiceNewSingleThreadExecutor2;
            qVar3.f9230k = new MutableLiveData<>();
            qVar3.l = new ArrayList<>();
            qVar3.f9231m = new d(0);
            qVar3.f9220a = size2;
            qVar3.f9222c = aVar2;
            qVar3.f9223d = operationManager2;
            qVar3.f9224e = idGenerator2;
            qVar3.f9225f = new J6.e();
            qVar3.f9227h = new Xh.b();
            SVPlaylistSessionNative.SVPlaylistSessionSRef sVPlaylistSessionSRefCreate = SVPlaylistSessionNative.SVPlaylistCreateSession.create(library2, j11, false);
            qVar3.f9226g = sVPlaylistSessionSRefCreate;
            sVPlaylistSessionSRefCreate.get().init();
            q.f9219o = false;
            map2.put(Integer.valueOf(size2), qVar3);
            this.svPlaylistSession = qVar3;
        }
    }

    private final void addCollectionFullySelected(String id2) {
        this.collectionsFullySelected.add(id2);
    }

    public static /* synthetic */ void addEntity$default(MediaApiPlaylistSession mediaApiPlaylistSession, MediaEntity mediaEntity, MediaEntity mediaEntity2, Bundle bundle, Bundle bundle2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            bundle = null;
        }
        if ((i10 & 8) != 0) {
            bundle2 = null;
        }
        mediaApiPlaylistSession.addEntity(mediaEntity, mediaEntity2, bundle, bundle2);
    }

    private final void removeCollectionFullySelected(String id2) {
        this.collectionsFullySelected.remove(id2);
    }

    public static /* synthetic */ void removeEntity$default(MediaApiPlaylistSession mediaApiPlaylistSession, MediaEntity mediaEntity, MediaEntity mediaEntity2, Bundle bundle, Bundle bundle2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            bundle = null;
        }
        if ((i10 & 8) != 0) {
            bundle2 = null;
        }
        mediaApiPlaylistSession.removeEntity(mediaEntity, mediaEntity2, bundle, bundle2);
    }

    private final void throwDeprecatedException() {
        throw new RuntimeException("Deprecated");
    }

    public final void addCollectionEntity(MediaEntity containerMediaEntity, l svQueryResults) {
        MediaEntity[] entities;
        kotlin.jvm.internal.l.g(containerMediaEntity, "containerMediaEntity");
        String id2 = containerMediaEntity.getId();
        kotlin.jvm.internal.l.d(id2);
        addCollectionFullySelected(id2);
        if (svQueryResults != null && svQueryResults.getItemCount() > 0) {
            f fVar = this.svPlaylistSession;
            if (fVar != null) {
                fVar.addEntities(svQueryResults, containerMediaEntity.toCollectionItemView(null));
                return;
            }
            return;
        }
        Map<String, Relationship> relationships = containerMediaEntity.getRelationships();
        Relationship relationship = relationships != null ? relationships.get("tracks") : null;
        if (((relationship == null || (entities = relationship.getEntities()) == null) ? 0 : entities.length) > 0) {
            addEntities(relationship != null ? relationship.getEntities() : null, containerMediaEntity);
        }
    }

    @Override // J6.f
    public void addEntities(List<? extends CollectionItemView> collectionItemViewList, CollectionItemView sourceCollectionItemView) {
        kotlin.jvm.internal.l.g(collectionItemViewList, "collectionItemViewList");
        f fVar = this.svPlaylistSession;
        if (fVar != null) {
            fVar.addEntities(collectionItemViewList, sourceCollectionItemView);
        }
    }

    public final void addEntity(MediaEntity mediaEntity, MediaEntity mediaEntitySource, Bundle mediaEntityBundle, Bundle mediaEntitySourceBundle) {
        f fVar;
        kotlin.jvm.internal.l.g(mediaEntity, "mediaEntity");
        CollectionItemView collectionItemView = mediaEntity.toCollectionItemView(mediaEntityBundle);
        if (collectionItemView == null || (fVar = this.svPlaylistSession) == null) {
            return;
        }
        fVar.addEntity(collectionItemView, mediaEntitySource != null ? mediaEntitySource.toCollectionItemView(mediaEntitySourceBundle) : null);
    }

    @Override // J6.f
    public void discardActiveSession() {
        this.collectionsFullySelected.clear();
        f fVar = this.svPlaylistSession;
        if (fVar != null) {
            fVar.discardActiveSession();
        }
    }

    @Override // J6.f
    @InterfaceC2824d
    public CollectionItemView getItemAtIndex(int index) {
        throw new RuntimeException("Deprecated Use getMediaEntityAtIndex");
    }

    @Override // J6.f
    public int getItemsSizeFromCurrentSession() {
        f fVar = this.svPlaylistSession;
        if (fVar != null) {
            return fVar.getItemsSizeFromCurrentSession();
        }
        return 0;
    }

    public final MediaEntity getMediaEntityAtIndex(int index) {
        f fVar = this.svPlaylistSession;
        return C1012e.i(fVar != null ? fVar.getItemAtIndex(index) : null);
    }

    @Override // J6.f
    public List<Long> getPlaylistItemsIdsToSave() {
        List<Long> playlistItemsIdsToSave;
        f fVar = this.svPlaylistSession;
        return (fVar == null || (playlistItemsIdsToSave = fVar.getPlaylistItemsIdsToSave()) == null) ? x.f36258a : playlistItemsIdsToSave;
    }

    @Override // J6.f
    public String getPlaylistProperty(f.a propertyType) {
        String playlistProperty;
        kotlin.jvm.internal.l.g(propertyType, "propertyType");
        f fVar = this.svPlaylistSession;
        return (fVar == null || (playlistProperty = fVar.getPlaylistProperty(propertyType)) == null) ? "" : playlistProperty;
    }

    public final MediaApiRepository.PlaylistEditSessionType getSessionType() {
        return this.sessionType;
    }

    public final l getSvQueryResults() {
        return this.svQueryResults;
    }

    public final boolean isCollectionFullySelected(String id2) {
        kotlin.jvm.internal.l.g(id2, "id");
        return this.collectionsFullySelected.contains(id2);
    }

    @Override // J6.f
    public boolean isPlaylistVisible() {
        f fVar = this.svPlaylistSession;
        if (fVar != null) {
            return fVar.isPlaylistVisible();
        }
        return false;
    }

    @Override // J6.f
    public boolean isSaved() {
        f fVar = this.svPlaylistSession;
        if (fVar != null) {
            return fVar.isSaved();
        }
        return false;
    }

    @Override // J6.f
    public void makePlaylistVisible(boolean visible) {
        f fVar = this.svPlaylistSession;
        if (fVar != null) {
            fVar.makePlaylistVisible(visible);
        }
    }

    @Override // J6.f
    public SVMediaError moveItemToIdx(int itemIdx, int destinyIdx) {
        SVMediaError sVMediaErrorMoveItemToIdx;
        f fVar = this.svPlaylistSession;
        return (fVar == null || (sVMediaErrorMoveItemToIdx = fVar.moveItemToIdx(itemIdx, destinyIdx)) == null) ? new SVMediaError(SVMediaError.a.InvalidEntity) : sVMediaErrorMoveItemToIdx;
    }

    @Override // J6.f
    public int numOfItems() {
        f fVar = this.svPlaylistSession;
        if (fVar != null) {
            return fVar.numOfItems();
        }
        return 0;
    }

    @Override // J6.f
    public long playlistPersistentID() {
        f fVar = this.svPlaylistSession;
        if (fVar != null) {
            return fVar.playlistPersistentID();
        }
        return 0L;
    }

    @Override // J6.f
    public void release() {
        this.collectionsFullySelected.clear();
        f fVar = this.svPlaylistSession;
        if (fVar != null) {
            fVar.release();
        }
        this.svPlaylistSession = null;
    }

    public final void removeCollectionEntity(MediaEntity containerMediaEntity, l svQueryResults) {
        MediaEntity[] entities;
        kotlin.jvm.internal.l.g(containerMediaEntity, "containerMediaEntity");
        String id2 = containerMediaEntity.getId();
        kotlin.jvm.internal.l.d(id2);
        removeCollectionFullySelected(id2);
        if (svQueryResults != null && svQueryResults.getItemCount() > 0) {
            f fVar = this.svPlaylistSession;
            if (fVar != null) {
                fVar.removeEntities(svQueryResults, containerMediaEntity.toCollectionItemView(null));
                return;
            }
            return;
        }
        Map<String, Relationship> relationships = containerMediaEntity.getRelationships();
        Relationship relationship = relationships != null ? relationships.get("tracks") : null;
        if (((relationship == null || (entities = relationship.getEntities()) == null) ? 0 : entities.length) > 0) {
            removeEntities(relationship != null ? relationship.getEntities() : null, containerMediaEntity);
        }
    }

    @Override // J6.f
    public void removeEntities(List<? extends CollectionItemView> collectionItemViewList, CollectionItemView sourceCollection) {
        kotlin.jvm.internal.l.g(collectionItemViewList, "collectionItemViewList");
        f fVar = this.svPlaylistSession;
        if (fVar != null) {
            fVar.removeEntities(collectionItemViewList, sourceCollection);
        }
    }

    public final void removeEntity(MediaEntity mediaEntity, MediaEntity mediaEntitySource, Bundle mediaEntityBundle, Bundle mediaEntitySourceBundle) {
        f fVar;
        kotlin.jvm.internal.l.g(mediaEntity, "mediaEntity");
        CollectionItemView collectionItemView = mediaEntity.toCollectionItemView(mediaEntityBundle);
        if (collectionItemView == null || (fVar = this.svPlaylistSession) == null) {
            return;
        }
        fVar.removeEntity(collectionItemView, mediaEntitySource != null ? mediaEntitySource.toCollectionItemView(mediaEntitySourceBundle) : null);
    }

    @Override // J6.f
    public SVMediaError removeItemAtIdx(int idx) {
        SVMediaError sVMediaErrorRemoveItemAtIdx;
        f fVar = this.svPlaylistSession;
        return (fVar == null || (sVMediaErrorRemoveItemAtIdx = fVar.removeItemAtIdx(idx)) == null) ? new SVMediaError(SVMediaError.a.InvalidEntity) : sVMediaErrorRemoveItemAtIdx;
    }

    @Override // J6.f
    @InterfaceC2824d
    public m<com.apple.android.medialibrary.results.c> save() {
        throw new RuntimeException("Deprecated Use savePlaylist");
    }

    @Override // J6.f
    public void saveActiveSession() {
        this.collectionsFullySelected.clear();
        f fVar = this.svPlaylistSession;
        if (fVar != null) {
            fVar.saveActiveSession();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r6v9, types: [T, com.apple.android.medialibrary.results.c] */
    public final Object savePlaylist(Continuation<? super com.apple.android.medialibrary.results.c> continuation) {
        AnonymousClass1 anonymousClass1;
        F fA;
        m<com.apple.android.medialibrary.results.c> mVarSave;
        MediaApiPlaylistSession mediaApiPlaylistSession;
        F f10;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i10 = anonymousClass1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = anonymousClass1.label;
        if (i11 == 0) {
            fA = C1367y.a(obj);
            f fVar = this.svPlaylistSession;
            if (fVar != null && (mVarSave = fVar.save()) != null) {
                try {
                    anonymousClass1.L$0 = this;
                    anonymousClass1.L$1 = fA;
                    anonymousClass1.label = 1;
                    Object objB = j.b(mVarSave, anonymousClass1);
                    if (objB == aVar) {
                        return aVar;
                    }
                    mediaApiPlaylistSession = this;
                    f10 = fA;
                    obj = objB;
                } catch (Exception e10) {
                    e = e10;
                    K.c(Log.d(this.TAG, " Throwing exception while saving playlist " + e));
                }
            }
            return fA.f62969a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f10 = (F) anonymousClass1.L$1;
        mediaApiPlaylistSession = (MediaApiPlaylistSession) anonymousClass1.L$0;
        try {
            r.b(obj);
        } catch (Exception e11) {
            fA = f10;
            this = mediaApiPlaylistSession;
            e = e11;
            K.c(Log.d(this.TAG, " Throwing exception while saving playlist " + e));
        }
        f10.f62969a = (com.apple.android.medialibrary.results.c) obj;
        Unit unit = Unit.f62964a;
        fA = f10;
        return fA.f62969a;
    }

    @Override // J6.f
    public int sessionID() {
        f fVar = this.svPlaylistSession;
        if (fVar != null) {
            return fVar.sessionID();
        }
        return -1;
    }

    @Override // J6.f
    public H<com.apple.android.medialibrary.playlist.events.f> sessionLiveData() {
        f fVar = this.svPlaylistSession;
        if (fVar != null) {
            return fVar.sessionLiveData();
        }
        return null;
    }

    public i<com.apple.android.medialibrary.playlist.events.f> sessionObservable() {
        throw new RuntimeException("Deprecated Use Session Live Data");
    }

    @Override // J6.f
    public J6.e sessionRegistry() {
        f fVar = this.svPlaylistSession;
        if (fVar != null) {
            return fVar.sessionRegistry();
        }
        return null;
    }

    @Override // J6.f
    public f.b sessionType() {
        f fVar = this.svPlaylistSession;
        if (fVar != null) {
            return fVar.sessionType();
        }
        return null;
    }

    @Override // J6.f
    public SVMediaError setPlaylistProperty(f.a propertyType, String propertyValue) {
        SVMediaError playlistProperty;
        kotlin.jvm.internal.l.g(propertyType, "propertyType");
        f fVar = this.svPlaylistSession;
        return (fVar == null || (playlistProperty = fVar.setPlaylistProperty(propertyType, propertyValue)) == null) ? new SVMediaError(SVMediaError.a.InvalidEntity) : playlistProperty;
    }

    public final void setSessionType(MediaApiRepository.PlaylistEditSessionType playlistEditSessionType) {
        kotlin.jvm.internal.l.g(playlistEditSessionType, "<set-?>");
        this.sessionType = playlistEditSessionType;
    }

    @Override // J6.f
    public boolean wasChanged() {
        f fVar = this.svPlaylistSession;
        if (fVar != null) {
            return fVar.wasChanged();
        }
        return false;
    }

    @Override // J6.f
    public void addEntities(l entitySvQueryResults, CollectionItemView sourceCollection) {
        kotlin.jvm.internal.l.g(entitySvQueryResults, "entitySvQueryResults");
        f fVar = this.svPlaylistSession;
        if (fVar != null) {
            fVar.addEntities(entitySvQueryResults, sourceCollection);
        }
    }

    @Override // J6.f
    public void addEntity(CollectionItemView collectionItemView, CollectionItemView sourceCollectionItemView) {
        kotlin.jvm.internal.l.g(collectionItemView, "collectionItemView");
        f fVar = this.svPlaylistSession;
        if (fVar != null) {
            fVar.addEntity(collectionItemView, sourceCollectionItemView);
        }
    }

    @Override // J6.f
    public void removeEntities(l entitySvQueryResults, CollectionItemView sourceCollection) {
        kotlin.jvm.internal.l.g(entitySvQueryResults, "entitySvQueryResults");
        f fVar = this.svPlaylistSession;
        if (fVar != null) {
            fVar.removeEntities(entitySvQueryResults, sourceCollection);
        }
    }

    @Override // J6.f
    public void removeEntity(CollectionItemView collectionItemView, CollectionItemView sourceCollectionItemView) {
        kotlin.jvm.internal.l.g(collectionItemView, "collectionItemView");
        f fVar = this.svPlaylistSession;
        if (fVar != null) {
            fVar.removeEntity(collectionItemView, sourceCollectionItemView);
        }
    }

    private final void addEntities(MediaEntity[] mediaEntityArray, MediaEntity sourceItem) {
        ArrayList arrayList = new ArrayList();
        if (mediaEntityArray != null) {
            for (MediaEntity mediaEntity : mediaEntityArray) {
                CollectionItemView collectionItemView = mediaEntity.toCollectionItemView(null);
                if (collectionItemView != null) {
                    arrayList.add(collectionItemView);
                }
            }
        }
        addEntities(arrayList, MediaEntity.toCollectionItemView$default(sourceItem, null, 1, null));
    }

    private final void removeEntities(MediaEntity[] mediaEntityArray, MediaEntity sourceItem) {
        ArrayList arrayList = new ArrayList();
        if (mediaEntityArray != null) {
            for (MediaEntity mediaEntity : mediaEntityArray) {
                CollectionItemView collectionItemView = mediaEntity.toCollectionItemView(null);
                if (collectionItemView != null) {
                    arrayList.add(collectionItemView);
                }
            }
        }
        removeEntities(arrayList, MediaEntity.toCollectionItemView$default(sourceItem, null, 1, null));
    }

    @Override // J6.f
    public void addEntity(M6.d itemInfo, LookupItem.LookupItemPtr lookupItem) {
        kotlin.jvm.internal.l.g(itemInfo, "itemInfo");
        kotlin.jvm.internal.l.g(lookupItem, "lookupItem");
        f fVar = this.svPlaylistSession;
        if (fVar != null) {
            fVar.addEntity(itemInfo, lookupItem);
        }
    }

    public /* synthetic */ MediaApiPlaylistSession(MediaApiRepository.PlaylistEditSessionType playlistEditSessionType, G g10, long j10, l lVar, long j11, int i10, C5263g c5263g) {
        this(playlistEditSessionType, g10, (i10 & 4) != 0 ? 0L : j10, (i10 & 8) != 0 ? null : lVar, (i10 & 16) != 0 ? 0L : j11);
    }
}
