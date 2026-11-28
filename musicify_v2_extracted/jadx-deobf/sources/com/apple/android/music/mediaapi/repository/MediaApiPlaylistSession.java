package com.apple.android.music.mediaapi.repository;

import ai.C8537n;
import ai.C8541r;
import ai.InterfaceC8527d;
import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.MutableLiveData;
import bi.C10085x;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.playlist.events.C10512f;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.medialibrary.results.C10516c;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.connect.activity.ReportConcernViewModel;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.model.CollectionItemView;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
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
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p006A6.C0076b;
import p053C9.C0589e;
import p093E5.C1000b;
import p094E6.C1002a;
import p1000zh.AbstractC25923i;
import p1000zh.AbstractC25927m;
import p195J3.C2535y;
import p198J6.C2834d;
import p198J6.C2835e;
import p198J6.C2847q;
import p198J6.InterfaceC2836f;
import p259M6.C3651d;
import p292Nj.C4060K;
import p292Nj.InterfaceC4052G;
import p494Xh.C7846b;
import p993z9.C25772j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC8527d
@Metadata(m26486d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0014\n\u0002\u0010#\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ7\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0014\u0010\u0015J7\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0016\u0010\u0015J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0086@¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u0004\u0018\u00010\r2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0006H\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b%\u0010&J\u0011\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u001aH\u0016¢\u0006\u0004\b*\u0010\u001fJ\u000f\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020+H\u0016¢\u0006\u0004\b.\u0010-J\u0011\u0010\u0003\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0004\b\u0003\u00100J\u000f\u00101\u001a\u00020\u0013H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0013H\u0016¢\u0006\u0004\b3\u00102J!\u00106\u001a\u0002052\u0006\u0010#\u001a\u00020\"2\b\u00104\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u00020\u00132\u0006\u00108\u001a\u00020+H\u0016¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020+H\u0016¢\u0006\u0004\b;\u0010-J\u001f\u0010>\u001a\u0002052\u0006\u0010<\u001a\u00020\u001a2\u0006\u0010=\u001a\u00020\u001aH\u0016¢\u0006\u0004\b>\u0010?J\u0017\u0010A\u001a\u0002052\u0006\u0010@\u001a\u00020\u001aH\u0016¢\u0006\u0004\bA\u0010BJ\u0019\u0010E\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010D\u0018\u00010CH\u0016¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\u0013H\u0016¢\u0006\u0004\bG\u00102J\u000f\u0010H\u001a\u00020\u001aH\u0016¢\u0006\u0004\bH\u0010\u001fJ\u0015\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00060IH\u0016¢\u0006\u0004\bJ\u0010KJ!\u0010\u0014\u001a\u00020\u00132\u0006\u0010M\u001a\u00020L2\b\u0010N\u001a\u0004\u0018\u00010LH\u0016¢\u0006\u0004\b\u0014\u0010OJ!\u0010\u0016\u001a\u00020\u00132\u0006\u0010M\u001a\u00020L2\b\u0010N\u001a\u0004\u0018\u00010LH\u0016¢\u0006\u0004\b\u0016\u0010OJ'\u0010Q\u001a\u00020\u00132\f\u0010P\u001a\b\u0012\u0004\u0012\u00020L0I2\b\u0010N\u001a\u0004\u0018\u00010LH\u0016¢\u0006\u0004\bQ\u0010RJ!\u0010Q\u001a\u00020\u00132\u0006\u0010S\u001a\u00020\b2\b\u0010T\u001a\u0004\u0018\u00010LH\u0016¢\u0006\u0004\bQ\u0010UJ'\u0010V\u001a\u00020\u00132\f\u0010P\u001a\b\u0012\u0004\u0012\u00020L0I2\b\u0010T\u001a\u0004\u0018\u00010LH\u0016¢\u0006\u0004\bV\u0010RJ!\u0010V\u001a\u00020\u00132\u0006\u0010S\u001a\u00020\b2\b\u0010T\u001a\u0004\u0018\u00010LH\u0016¢\u0006\u0004\bV\u0010UJ\u001f\u0010X\u001a\u00020\u00132\u0006\u0010W\u001a\u00020\r2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\bX\u0010YJ\u001f\u0010Z\u001a\u00020\u00132\u0006\u0010W\u001a\u00020\r2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\bZ\u0010YJ\u0015\u0010\\\u001a\u00020+2\u0006\u0010[\u001a\u00020$¢\u0006\u0004\b\\\u0010]J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010_\u001a\u00020^2\u0006\u0010a\u001a\u00020`H\u0016¢\u0006\u0004\b\u0014\u0010bJ\u0015\u0010d\u001a\b\u0012\u0004\u0012\u00020D0cH\u0016¢\u0006\u0004\bd\u0010eJ\u0017\u0010g\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010fH\u0017¢\u0006\u0004\bg\u0010hJ\u0019\u0010i\u001a\u0004\u0018\u00010L2\u0006\u0010\u001b\u001a\u00020\u001aH\u0017¢\u0006\u0004\bi\u0010jJ'\u0010Q\u001a\u00020\u00132\u000e\u0010l\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010k2\u0006\u0010m\u001a\u00020\rH\u0002¢\u0006\u0004\bQ\u0010nJ'\u0010V\u001a\u00020\u00132\u000e\u0010l\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010k2\u0006\u0010m\u001a\u00020\rH\u0002¢\u0006\u0004\bV\u0010nJ\u0017\u0010o\u001a\u00020\u00132\u0006\u0010[\u001a\u00020$H\u0002¢\u0006\u0004\bo\u0010pJ\u0017\u0010q\u001a\u00020\u00132\u0006\u0010[\u001a\u00020$H\u0002¢\u0006\u0004\bq\u0010pJ\u000f\u0010r\u001a\u00020\u0013H\u0002¢\u0006\u0004\br\u00102R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010s\u001a\u0004\bt\u0010u\"\u0004\bv\u0010wR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010x\u001a\u0004\by\u0010zR\u0018\u0010{\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010|R\u001c\u0010~\u001a\n }*\u0004\u0018\u00010$0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u001e\u0010\u0081\u0001\u001a\t\u0012\u0004\u0012\u00020$0\u0080\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001¨\u0006\u0083\u0001"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;", "LJ6/f;", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$PlaylistEditSessionType;", "sessionType", "LNj/G;", "scope", "", "playlistPid", "Lcom/apple/android/medialibrary/results/l;", "svQueryResults", "parentPid", "<init>", "(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$PlaylistEditSessionType;LNj/G;JLcom/apple/android/medialibrary/results/l;J)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "mediaEntity", "mediaEntitySource", "Landroid/os/Bundle;", "mediaEntityBundle", "mediaEntitySourceBundle", "", "addEntity", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;Landroid/os/Bundle;)V", "removeEntity", "Lcom/apple/android/medialibrary/results/c;", "savePlaylist", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "index", "getMediaEntityAtIndex", "(I)Lcom/apple/android/music/mediaapi/models/MediaEntity;", ReportConcernViewModel.RAC_REQUEST_PARAM_SESSION_ID, "()I", "playlistPersistentID", "()J", "LJ6/f$a;", "propertyType", "", "getPlaylistProperty", "(LJ6/f$a;)Ljava/lang/String;", "LJ6/e;", "sessionRegistry", "()LJ6/e;", "numOfItems", "", "wasChanged", "()Z", "isSaved", "LJ6/f$b;", "()LJ6/f$b;", "saveActiveSession", "()V", "discardActiveSession", "propertyValue", "Lcom/apple/android/medialibrary/results/SVMediaError;", "setPlaylistProperty", "(LJ6/f$a;Ljava/lang/String;)Lcom/apple/android/medialibrary/results/SVMediaError;", "visible", "makePlaylistVisible", "(Z)V", "isPlaylistVisible", "itemIdx", "destinyIdx", "moveItemToIdx", "(II)Lcom/apple/android/medialibrary/results/SVMediaError;", "idx", "removeItemAtIdx", "(I)Lcom/apple/android/medialibrary/results/SVMediaError;", "Landroidx/lifecycle/H;", "Lcom/apple/android/medialibrary/playlist/events/f;", "sessionLiveData", "()Landroidx/lifecycle/H;", "release", "getItemsSizeFromCurrentSession", "", "getPlaylistItemsIdsToSave", "()Ljava/util/List;", "Lcom/apple/android/music/model/CollectionItemView;", "collectionItemView", "sourceCollectionItemView", "(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;)V", "collectionItemViewList", "addEntities", "(Ljava/util/List;Lcom/apple/android/music/model/CollectionItemView;)V", "entitySvQueryResults", "sourceCollection", "(Lcom/apple/android/medialibrary/results/l;Lcom/apple/android/music/model/CollectionItemView;)V", "removeEntities", "containerMediaEntity", "addCollectionEntity", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/medialibrary/results/l;)V", "removeCollectionEntity", "id", "isCollectionFullySelected", "(Ljava/lang/String;)Z", "LM6/d;", "itemInfo", "Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/LookupItem$LookupItemPtr;", "lookupItem", "(LM6/d;Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/LookupItem$LookupItemPtr;)V", "Lzh/i;", "sessionObservable", "()Lzh/i;", "Lzh/m;", "save", "()Lzh/m;", "getItemAtIndex", "(I)Lcom/apple/android/music/model/CollectionItemView;", "", "mediaEntityArray", "sourceItem", "([Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "addCollectionFullySelected", "(Ljava/lang/String;)V", "removeCollectionFullySelected", "throwDeprecatedException", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$PlaylistEditSessionType;", "getSessionType", "()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$PlaylistEditSessionType;", "setSessionType", "(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$PlaylistEditSessionType;)V", "Lcom/apple/android/medialibrary/results/l;", "getSvQueryResults", "()Lcom/apple/android/medialibrary/results/l;", "svPlaylistSession", "LJ6/f;", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "", "collectionsFullySelected", "Ljava/util/Set;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class MediaApiPlaylistSession implements InterfaceC2836f {
    private final String TAG;
    private final Set<String> collectionsFullySelected;
    private MediaApiRepository.PlaylistEditSessionType sessionType;
    private InterfaceC2836f svPlaylistSession;
    private final AbstractC10525l svQueryResults;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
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

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiPlaylistSession$savePlaylist$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiPlaylistSession", m24904f = "MediaApiPlaylistSession.kt", m24905l = {73}, m24906m = "savePlaylist")
    public static final class C132281 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C132281(Continuation<? super C132281> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaApiPlaylistSession.this.savePlaylist(this);
        }
    }

    public MediaApiPlaylistSession(MediaApiRepository.PlaylistEditSessionType sessionType, InterfaceC4052G scope, long j10, AbstractC10525l collectionQueryResults, long j11) throws C0076b {
        C0076b c0076b;
        C19981l.m26525g(sessionType, "sessionType");
        C19981l.m26525g(scope, "scope");
        this.sessionType = sessionType;
        this.svQueryResults = collectionQueryResults;
        this.TAG = "MediaApiPlaylistSession";
        this.collectionsFullySelected = new LinkedHashSet();
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 != null) {
            int i10 = WhenMappings.$EnumSwitchMapping$0[this.sessionType.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new C8537n();
                }
                C10503a c10503a = (C10503a) mediaLibraryM15114d0;
                C2847q c2847q = null;
                if (c10503a.isReady()) {
                    HashMap<Integer, InterfaceC2836f> map = c10503a.f38373i;
                    int size = map.size();
                    try {
                        SVMediaLibrary.SVMediaLibraryPtr library = c10503a.f38371g;
                        C1002a operationManager = c10503a.f38368d;
                        C1000b idGenerator = c10503a.f38369e;
                        C19981l.m26525g(library, "library");
                        C19981l.m26525g(collectionQueryResults, "collectionQueryResults");
                        C19981l.m26525g(operationManager, "operationManager");
                        C19981l.m26525g(idGenerator, "idGenerator");
                        C2847q c2847q2 = new C2847q(library, collectionQueryResults, size, c10503a, operationManager, idGenerator);
                        try {
                            map.put(Integer.valueOf(size), c2847q2);
                            c2847q = c2847q2;
                        } catch (C0076b e10) {
                            c0076b = e10;
                            c2847q = c2847q2;
                            c0076b.getMessage();
                        }
                    } catch (C0076b e11) {
                        c0076b = e11;
                    }
                }
                this.svPlaylistSession = c2847q;
                return;
            }
            C10503a c10503a2 = (C10503a) mediaLibraryM15114d0;
            if (!c10503a2.isReady()) {
                throw new C0076b("createPlaylistSession error, state = " + c10503a2.f38372h);
            }
            HashMap<Integer, InterfaceC2836f> map2 = c10503a2.f38373i;
            int size2 = map2.size();
            SVMediaLibrary.SVMediaLibraryPtr library2 = c10503a2.f38371g;
            C19981l.m26525g(library2, "library");
            C1002a operationManager2 = c10503a2.f38368d;
            C19981l.m26525g(operationManager2, "operationManager");
            C1000b idGenerator2 = c10503a2.f38369e;
            C19981l.m26525g(idGenerator2, "idGenerator");
            C2847q c2847q3 = new C2847q();
            c2847q3.f9336f = new C2835e();
            ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
            C19981l.m26524f(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
            c2847q3.f9339i = executorServiceNewSingleThreadExecutor;
            ExecutorService executorServiceNewSingleThreadExecutor2 = Executors.newSingleThreadExecutor();
            C19981l.m26524f(executorServiceNewSingleThreadExecutor2, "newSingleThreadExecutor(...)");
            c2847q3.f9340j = executorServiceNewSingleThreadExecutor2;
            c2847q3.f9341k = new MutableLiveData<>();
            c2847q3.f9342l = new ArrayList<>();
            c2847q3.f9343m = new C2834d(0);
            c2847q3.f9331a = size2;
            c2847q3.f9333c = c10503a2;
            c2847q3.f9334d = operationManager2;
            c2847q3.f9335e = idGenerator2;
            c2847q3.f9336f = new C2835e();
            c2847q3.f9338h = new C7846b();
            SVPlaylistSessionNative.SVPlaylistSessionSRef sVPlaylistSessionSRefCreate = SVPlaylistSessionNative.SVPlaylistCreateSession.create(library2, j11, false);
            c2847q3.f9337g = sVPlaylistSessionSRefCreate;
            sVPlaylistSessionSRefCreate.get().init();
            C2847q.f9330o = false;
            map2.put(Integer.valueOf(size2), c2847q3);
            this.svPlaylistSession = c2847q3;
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

    public final void addCollectionEntity(MediaEntity containerMediaEntity, AbstractC10525l svQueryResults) {
        MediaEntity[] entities;
        C19981l.m26525g(containerMediaEntity, "containerMediaEntity");
        String id2 = containerMediaEntity.getId();
        C19981l.m26522d(id2);
        addCollectionFullySelected(id2);
        if (svQueryResults != null && svQueryResults.getItemCount() > 0) {
            InterfaceC2836f interfaceC2836f = this.svPlaylistSession;
            if (interfaceC2836f != null) {
                interfaceC2836f.addEntities(svQueryResults, containerMediaEntity.toCollectionItemView(null));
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

    @Override // p198J6.InterfaceC2836f
    public void addEntities(List<? extends CollectionItemView> collectionItemViewList, CollectionItemView sourceCollectionItemView) {
        C19981l.m26525g(collectionItemViewList, "collectionItemViewList");
        InterfaceC2836f interfaceC2836f = this.svPlaylistSession;
        if (interfaceC2836f != null) {
            interfaceC2836f.addEntities(collectionItemViewList, sourceCollectionItemView);
        }
    }

    public final void addEntity(MediaEntity mediaEntity, MediaEntity mediaEntitySource, Bundle mediaEntityBundle, Bundle mediaEntitySourceBundle) {
        InterfaceC2836f interfaceC2836f;
        C19981l.m26525g(mediaEntity, "mediaEntity");
        CollectionItemView collectionItemView = mediaEntity.toCollectionItemView(mediaEntityBundle);
        if (collectionItemView == null || (interfaceC2836f = this.svPlaylistSession) == null) {
            return;
        }
        interfaceC2836f.addEntity(collectionItemView, mediaEntitySource != null ? mediaEntitySource.toCollectionItemView(mediaEntitySourceBundle) : null);
    }

    @Override // p198J6.InterfaceC2836f
    public void discardActiveSession() {
        this.collectionsFullySelected.clear();
        InterfaceC2836f interfaceC2836f = this.svPlaylistSession;
        if (interfaceC2836f != null) {
            interfaceC2836f.discardActiveSession();
        }
    }

    @Override // p198J6.InterfaceC2836f
    @InterfaceC8527d
    public CollectionItemView getItemAtIndex(int index) {
        throw new RuntimeException("Deprecated Use getMediaEntityAtIndex");
    }

    @Override // p198J6.InterfaceC2836f
    public int getItemsSizeFromCurrentSession() {
        InterfaceC2836f interfaceC2836f = this.svPlaylistSession;
        if (interfaceC2836f != null) {
            return interfaceC2836f.getItemsSizeFromCurrentSession();
        }
        return 0;
    }

    public final MediaEntity getMediaEntityAtIndex(int index) {
        InterfaceC2836f interfaceC2836f = this.svPlaylistSession;
        return C0589e.m1173i(interfaceC2836f != null ? interfaceC2836f.getItemAtIndex(index) : null);
    }

    @Override // p198J6.InterfaceC2836f
    public List<Long> getPlaylistItemsIdsToSave() {
        List<Long> playlistItemsIdsToSave;
        InterfaceC2836f interfaceC2836f = this.svPlaylistSession;
        return (interfaceC2836f == null || (playlistItemsIdsToSave = interfaceC2836f.getPlaylistItemsIdsToSave()) == null) ? C10085x.f36819a : playlistItemsIdsToSave;
    }

    @Override // p198J6.InterfaceC2836f
    public String getPlaylistProperty(InterfaceC2836f.a propertyType) {
        String playlistProperty;
        C19981l.m26525g(propertyType, "propertyType");
        InterfaceC2836f interfaceC2836f = this.svPlaylistSession;
        return (interfaceC2836f == null || (playlistProperty = interfaceC2836f.getPlaylistProperty(propertyType)) == null) ? "" : playlistProperty;
    }

    public final MediaApiRepository.PlaylistEditSessionType getSessionType() {
        return this.sessionType;
    }

    public final AbstractC10525l getSvQueryResults() {
        return this.svQueryResults;
    }

    public final boolean isCollectionFullySelected(String id2) {
        C19981l.m26525g(id2, "id");
        return this.collectionsFullySelected.contains(id2);
    }

    @Override // p198J6.InterfaceC2836f
    public boolean isPlaylistVisible() {
        InterfaceC2836f interfaceC2836f = this.svPlaylistSession;
        if (interfaceC2836f != null) {
            return interfaceC2836f.isPlaylistVisible();
        }
        return false;
    }

    @Override // p198J6.InterfaceC2836f
    public boolean isSaved() {
        InterfaceC2836f interfaceC2836f = this.svPlaylistSession;
        if (interfaceC2836f != null) {
            return interfaceC2836f.isSaved();
        }
        return false;
    }

    @Override // p198J6.InterfaceC2836f
    public void makePlaylistVisible(boolean visible) {
        InterfaceC2836f interfaceC2836f = this.svPlaylistSession;
        if (interfaceC2836f != null) {
            interfaceC2836f.makePlaylistVisible(visible);
        }
    }

    @Override // p198J6.InterfaceC2836f
    public SVMediaError moveItemToIdx(int itemIdx, int destinyIdx) {
        SVMediaError sVMediaErrorMoveItemToIdx;
        InterfaceC2836f interfaceC2836f = this.svPlaylistSession;
        return (interfaceC2836f == null || (sVMediaErrorMoveItemToIdx = interfaceC2836f.moveItemToIdx(itemIdx, destinyIdx)) == null) ? new SVMediaError(SVMediaError.EnumC10513a.InvalidEntity) : sVMediaErrorMoveItemToIdx;
    }

    @Override // p198J6.InterfaceC2836f
    public int numOfItems() {
        InterfaceC2836f interfaceC2836f = this.svPlaylistSession;
        if (interfaceC2836f != null) {
            return interfaceC2836f.numOfItems();
        }
        return 0;
    }

    @Override // p198J6.InterfaceC2836f
    public long playlistPersistentID() {
        InterfaceC2836f interfaceC2836f = this.svPlaylistSession;
        if (interfaceC2836f != null) {
            return interfaceC2836f.playlistPersistentID();
        }
        return 0L;
    }

    @Override // p198J6.InterfaceC2836f
    public void release() {
        this.collectionsFullySelected.clear();
        InterfaceC2836f interfaceC2836f = this.svPlaylistSession;
        if (interfaceC2836f != null) {
            interfaceC2836f.release();
        }
        this.svPlaylistSession = null;
    }

    public final void removeCollectionEntity(MediaEntity containerMediaEntity, AbstractC10525l svQueryResults) {
        MediaEntity[] entities;
        C19981l.m26525g(containerMediaEntity, "containerMediaEntity");
        String id2 = containerMediaEntity.getId();
        C19981l.m26522d(id2);
        removeCollectionFullySelected(id2);
        if (svQueryResults != null && svQueryResults.getItemCount() > 0) {
            InterfaceC2836f interfaceC2836f = this.svPlaylistSession;
            if (interfaceC2836f != null) {
                interfaceC2836f.removeEntities(svQueryResults, containerMediaEntity.toCollectionItemView(null));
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

    @Override // p198J6.InterfaceC2836f
    public void removeEntities(List<? extends CollectionItemView> collectionItemViewList, CollectionItemView sourceCollection) {
        C19981l.m26525g(collectionItemViewList, "collectionItemViewList");
        InterfaceC2836f interfaceC2836f = this.svPlaylistSession;
        if (interfaceC2836f != null) {
            interfaceC2836f.removeEntities(collectionItemViewList, sourceCollection);
        }
    }

    public final void removeEntity(MediaEntity mediaEntity, MediaEntity mediaEntitySource, Bundle mediaEntityBundle, Bundle mediaEntitySourceBundle) {
        InterfaceC2836f interfaceC2836f;
        C19981l.m26525g(mediaEntity, "mediaEntity");
        CollectionItemView collectionItemView = mediaEntity.toCollectionItemView(mediaEntityBundle);
        if (collectionItemView == null || (interfaceC2836f = this.svPlaylistSession) == null) {
            return;
        }
        interfaceC2836f.removeEntity(collectionItemView, mediaEntitySource != null ? mediaEntitySource.toCollectionItemView(mediaEntitySourceBundle) : null);
    }

    @Override // p198J6.InterfaceC2836f
    public SVMediaError removeItemAtIdx(int idx) {
        SVMediaError sVMediaErrorRemoveItemAtIdx;
        InterfaceC2836f interfaceC2836f = this.svPlaylistSession;
        return (interfaceC2836f == null || (sVMediaErrorRemoveItemAtIdx = interfaceC2836f.removeItemAtIdx(idx)) == null) ? new SVMediaError(SVMediaError.EnumC10513a.InvalidEntity) : sVMediaErrorRemoveItemAtIdx;
    }

    @Override // p198J6.InterfaceC2836f
    @InterfaceC8527d
    public AbstractC25927m<C10516c> save() {
        throw new RuntimeException("Deprecated Use savePlaylist");
    }

    @Override // p198J6.InterfaceC2836f
    public void saveActiveSession() {
        this.collectionsFullySelected.clear();
        InterfaceC2836f interfaceC2836f = this.svPlaylistSession;
        if (interfaceC2836f != null) {
            interfaceC2836f.saveActiveSession();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r6v9, types: [T, com.apple.android.medialibrary.results.c] */
    public final Object savePlaylist(Continuation<? super C10516c> continuation) {
        C132281 c132281;
        C19964F c19964fM4050a;
        AbstractC25927m<C10516c> abstractC25927mSave;
        MediaApiPlaylistSession mediaApiPlaylistSession;
        C19964F c19964f;
        if (continuation instanceof C132281) {
            c132281 = (C132281) continuation;
            int i10 = c132281.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c132281.label = i10 - Integer.MIN_VALUE;
            } else {
                c132281 = new C132281(continuation);
            }
        } else {
            c132281 = new C132281(continuation);
        }
        Object obj = c132281.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c132281.label;
        if (i11 == 0) {
            c19964fM4050a = C2535y.m4050a(obj);
            InterfaceC2836f interfaceC2836f = this.svPlaylistSession;
            if (interfaceC2836f != null && (abstractC25927mSave = interfaceC2836f.save()) != null) {
                try {
                    c132281.L$0 = this;
                    c132281.L$1 = c19964fM4050a;
                    c132281.label = 1;
                    Object objM32194b = C25772j.m32194b(abstractC25927mSave, c132281);
                    if (objM32194b == enumC18475a) {
                        return enumC18475a;
                    }
                    mediaApiPlaylistSession = this;
                    c19964f = c19964fM4050a;
                    obj = objM32194b;
                } catch (Exception e10) {
                    e = e10;
                    C4060K.m6151c(Log.d(this.TAG, " Throwing exception while saving playlist " + e));
                }
            }
            return c19964fM4050a.f64587a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c19964f = (C19964F) c132281.L$1;
        mediaApiPlaylistSession = (MediaApiPlaylistSession) c132281.L$0;
        try {
            C8541r.m11034b(obj);
        } catch (Exception e11) {
            c19964fM4050a = c19964f;
            this = mediaApiPlaylistSession;
            e = e11;
            C4060K.m6151c(Log.d(this.TAG, " Throwing exception while saving playlist " + e));
        }
        c19964f.f64587a = (C10516c) obj;
        Unit unit = Unit.f64582a;
        c19964fM4050a = c19964f;
        return c19964fM4050a.f64587a;
    }

    @Override // p198J6.InterfaceC2836f
    public int sessionID() {
        InterfaceC2836f interfaceC2836f = this.svPlaylistSession;
        if (interfaceC2836f != null) {
            return interfaceC2836f.sessionID();
        }
        return -1;
    }

    @Override // p198J6.InterfaceC2836f
    public AbstractC9138H<C10512f> sessionLiveData() {
        InterfaceC2836f interfaceC2836f = this.svPlaylistSession;
        if (interfaceC2836f != null) {
            return interfaceC2836f.sessionLiveData();
        }
        return null;
    }

    public AbstractC25923i<C10512f> sessionObservable() {
        throw new RuntimeException("Deprecated Use Session Live Data");
    }

    @Override // p198J6.InterfaceC2836f
    public C2835e sessionRegistry() {
        InterfaceC2836f interfaceC2836f = this.svPlaylistSession;
        if (interfaceC2836f != null) {
            return interfaceC2836f.sessionRegistry();
        }
        return null;
    }

    @Override // p198J6.InterfaceC2836f
    public InterfaceC2836f.b sessionType() {
        InterfaceC2836f interfaceC2836f = this.svPlaylistSession;
        if (interfaceC2836f != null) {
            return interfaceC2836f.sessionType();
        }
        return null;
    }

    @Override // p198J6.InterfaceC2836f
    public SVMediaError setPlaylistProperty(InterfaceC2836f.a propertyType, String propertyValue) {
        SVMediaError playlistProperty;
        C19981l.m26525g(propertyType, "propertyType");
        InterfaceC2836f interfaceC2836f = this.svPlaylistSession;
        return (interfaceC2836f == null || (playlistProperty = interfaceC2836f.setPlaylistProperty(propertyType, propertyValue)) == null) ? new SVMediaError(SVMediaError.EnumC10513a.InvalidEntity) : playlistProperty;
    }

    public final void setSessionType(MediaApiRepository.PlaylistEditSessionType playlistEditSessionType) {
        C19981l.m26525g(playlistEditSessionType, "<set-?>");
        this.sessionType = playlistEditSessionType;
    }

    @Override // p198J6.InterfaceC2836f
    public boolean wasChanged() {
        InterfaceC2836f interfaceC2836f = this.svPlaylistSession;
        if (interfaceC2836f != null) {
            return interfaceC2836f.wasChanged();
        }
        return false;
    }

    @Override // p198J6.InterfaceC2836f
    public void addEntities(AbstractC10525l entitySvQueryResults, CollectionItemView sourceCollection) {
        C19981l.m26525g(entitySvQueryResults, "entitySvQueryResults");
        InterfaceC2836f interfaceC2836f = this.svPlaylistSession;
        if (interfaceC2836f != null) {
            interfaceC2836f.addEntities(entitySvQueryResults, sourceCollection);
        }
    }

    @Override // p198J6.InterfaceC2836f
    public void addEntity(CollectionItemView collectionItemView, CollectionItemView sourceCollectionItemView) {
        C19981l.m26525g(collectionItemView, "collectionItemView");
        InterfaceC2836f interfaceC2836f = this.svPlaylistSession;
        if (interfaceC2836f != null) {
            interfaceC2836f.addEntity(collectionItemView, sourceCollectionItemView);
        }
    }

    @Override // p198J6.InterfaceC2836f
    public void removeEntities(AbstractC10525l entitySvQueryResults, CollectionItemView sourceCollection) {
        C19981l.m26525g(entitySvQueryResults, "entitySvQueryResults");
        InterfaceC2836f interfaceC2836f = this.svPlaylistSession;
        if (interfaceC2836f != null) {
            interfaceC2836f.removeEntities(entitySvQueryResults, sourceCollection);
        }
    }

    @Override // p198J6.InterfaceC2836f
    public void removeEntity(CollectionItemView collectionItemView, CollectionItemView sourceCollectionItemView) {
        C19981l.m26525g(collectionItemView, "collectionItemView");
        InterfaceC2836f interfaceC2836f = this.svPlaylistSession;
        if (interfaceC2836f != null) {
            interfaceC2836f.removeEntity(collectionItemView, sourceCollectionItemView);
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

    @Override // p198J6.InterfaceC2836f
    public void addEntity(C3651d itemInfo, LookupItem.LookupItemPtr lookupItem) {
        C19981l.m26525g(itemInfo, "itemInfo");
        C19981l.m26525g(lookupItem, "lookupItem");
        InterfaceC2836f interfaceC2836f = this.svPlaylistSession;
        if (interfaceC2836f != null) {
            interfaceC2836f.addEntity(itemInfo, lookupItem);
        }
    }

    public /* synthetic */ MediaApiPlaylistSession(MediaApiRepository.PlaylistEditSessionType playlistEditSessionType, InterfaceC4052G interfaceC4052G, long j10, AbstractC10525l abstractC10525l, long j11, int i10, C19976g c19976g) {
        this(playlistEditSessionType, interfaceC4052G, (i10 & 4) != 0 ? 0L : j10, (i10 & 8) != 0 ? null : abstractC10525l, (i10 & 16) != 0 ? 0L : j11);
    }
}
