package com.apple.android.music.player.mediarouter.cast;

import ai.C8541r;
import be.C10004n;
import bi.C10075n;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.playback.util.PlayerConstants;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.internal.measurement.C17167h0;
import de.C18123d;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import ne.C20856m;
import org.json.JSONException;
import org.json.JSONObject;
import p149Gj.C1727r;
import p292Nj.C4054H;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p436Uj.C6890q;
import p496Xj.C7858c;
import p660gk.C18823r;
import p679hi.InterfaceC18961a;
import p803oi.InterfaceC21237p;
import p950x9.C25000a2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0003cdeB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\b¢\u0006\u0004\b\u001a\u0010\u0019J\r\u0010\u001b\u001a\u00020\b¢\u0006\u0004\b\u001b\u0010\u0019J\u0015\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\f¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001f\u0010\u0019J\u000f\u0010 \u001a\u00020\bH\u0016¢\u0006\u0004\b \u0010\u0019J\u000f\u0010!\u001a\u00020\bH\u0016¢\u0006\u0004\b!\u0010\u0019J\u001f\u0010%\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\b2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\b2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b+\u0010*J\u0019\u0010-\u001a\u00020\b2\b\b\u0002\u0010,\u001a\u00020\"H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\bH\u0002¢\u0006\u0004\b/\u0010\u0019J\u000f\u00100\u001a\u00020\bH\u0002¢\u0006\u0004\b0\u0010\u0019J\u000f\u00101\u001a\u00020\fH\u0002¢\u0006\u0004\b1\u0010\u000eJ\u000f\u00102\u001a\u00020\bH\u0002¢\u0006\u0004\b2\u0010\u0019J\u0019\u00105\u001a\u00020\b2\b\b\u0002\u00104\u001a\u000203H\u0002¢\u0006\u0004\b5\u00106J\u0019\u00107\u001a\u00020\b2\b\u0010(\u001a\u0004\u0018\u00010'H\u0002¢\u0006\u0004\b7\u0010*J\u0019\u00108\u001a\u00020\b2\b\u0010(\u001a\u0004\u0018\u00010'H\u0002¢\u0006\u0004\b8\u0010*J\u000f\u0010:\u001a\u000209H\u0002¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\fH\u0002¢\u0006\u0004\b<\u0010\u000eJ\u000f\u0010=\u001a\u00020\"H\u0002¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\bH\u0002¢\u0006\u0004\b?\u0010\u0019J\u000f\u0010@\u001a\u00020\bH\u0002¢\u0006\u0004\b@\u0010\u0019J\u000f\u0010A\u001a\u00020\bH\u0002¢\u0006\u0004\bA\u0010\u0019J\u000f\u0010B\u001a\u00020\bH\u0002¢\u0006\u0004\bB\u0010\u0019J\u000f\u0010C\u001a\u00020\bH\u0002¢\u0006\u0004\bC\u0010\u0019J\u000f\u0010D\u001a\u00020\bH\u0002¢\u0006\u0004\bD\u0010\u0019J\u0017\u0010E\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\fH\u0002¢\u0006\u0004\bE\u0010\u001eJ\u0017\u0010F\u001a\u00020\b2\u0006\u0010$\u001a\u00020\"H\u0002¢\u0006\u0004\bF\u0010.R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010GR\u0014\u0010I\u001a\u00020H8\u0002X\u0082D¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010K\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0018\u0010M\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010OR \u0010P\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010S\u001a\u00020R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0018\u0010V\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010X\u001a\u00020\"8\u0002X\u0082D¢\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010[\u001a\u00020Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0018\u0010]\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010JR\u0016\u0010^\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010YR\u0016\u0010_\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010YR\u001a\u0010a\u001a\b\u0012\u0004\u0012\u00020\u00060`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010b¨\u0006f"}, m26487d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;", "Lde/d$a;", "Lde/d;", "mediaQueue", "<init>", "(Lde/d;)V", "Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$Listener;", "listener", "", "addListener", "(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$Listener;)V", "removeListener", "", "isLoadingInProgress", "()Z", "Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;", "loadState", "()Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;", "", "Lcom/apple/android/music/model/CollectionItemView;", "queueItems", "()[Lcom/apple/android/music/model/CollectionItemView;", "container", "()Lcom/apple/android/music/model/CollectionItemView;", "startLoading", "()V", "stopLoading", "reset", "enabled", "onContinuousPlaybackChanged", "(Z)V", "mediaQueueWillChange", "mediaQueueChanged", "itemsReloaded", "", "insertIndex", "insertCount", "itemsInsertedInRange", "(II)V", "", "indexes", "itemsUpdatedAtIndexes", "([I)V", "itemsRemovedAtIndexes", "initialIndex", "loadInitialPage", "(I)V", "handleCurrentPageLoadResult", "loadNextPageIfNeeded", "canLoadMorePages", "appendPageToItems", "Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage$Reason;", "reason", "loadNextPage", "(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage$Reason;)V", "loadResourcesFromIndexes", "removeResourcesAtIndexes", "LNj/r0;", "handlePageChanges", "()LNj/r0;", "isMediaQueueReady", "getRemoteQueueItemCount", "()I", "resetInternalState", "notifyMediaQueueLoadFailed", "notifyMediaQueueLoadCompleted", "notifyQueueItemsInserted", "notifyMediaQueueWasCleared", "notifyMediaQueueContainsAutoplay", "notifyContinuousPlaybackChanged", "adjustQueueToInsertedItems", "Lde/d;", "", "TAG", "Ljava/lang/String;", "state", "Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;", "mediaQueueIds", "[I", "Lcom/apple/android/music/model/CollectionItemView;", "items", "[Lcom/apple/android/music/model/CollectionItemView;", "LNj/G;", "scope", "LNj/G;", "Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;", "currentPage", "Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;", "PAGE_SIZE", "I", "Ljava/util/concurrent/atomic/AtomicBoolean;", "loadInProgress", "Ljava/util/concurrent/atomic/AtomicBoolean;", "deviceSessionId", "numOfItemsLoaded", "numOfItemsToBeLoaded", "", "listeners", "Ljava/util/Set;", "State", "Listener", "CastRemoteItemPage", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class CastRemoteQueueLoader extends C18123d.a {
    public static final int $stable = 8;
    private final int PAGE_SIZE;
    private final String TAG;
    private CollectionItemView container;
    private CastRemoteItemPage currentPage;
    private String deviceSessionId;
    private CollectionItemView[] items;
    private final Set<Listener> listeners;
    private AtomicBoolean loadInProgress;
    private final C18123d mediaQueue;
    private int[] mediaQueueIds;
    private int numOfItemsLoaded;
    private int numOfItemsToBeLoaded;
    private InterfaceC4052G scope;
    private State state;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J)\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0007H&¢\u0006\u0002\u0010\bJ\u001f\u0010\t\u001a\u00020\u00032\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0007H&¢\u0006\u0002\u0010\nJ\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH&J\b\u0010\u0010\u001a\u00020\u0003H&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0013H&¨\u0006\u0014À\u0006\u0003"}, m26487d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$Listener;", "", "onRemoteQueueLoadComplete", "", "container", "Lcom/apple/android/music/model/CollectionItemView;", "queueItems", "", "(Lcom/apple/android/music/model/CollectionItemView;[Lcom/apple/android/music/model/CollectionItemView;)V", "onRemoteQueueItemsInserted", "([Lcom/apple/android/music/model/CollectionItemView;)V", "onRemoteQueueWasCleared", "onRemoteQueueLoadFailed", "onRemoteQueueDeviceSessionId", "deviceSessionId", "", "onAutoplayItemsInserted", "onContinuousPlaybackChanged", "enabled", "", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public interface Listener {
        void onAutoplayItemsInserted();

        void onContinuousPlaybackChanged(boolean enabled);

        void onRemoteQueueDeviceSessionId(String deviceSessionId);

        void onRemoteQueueItemsInserted(CollectionItemView[] queueItems);

        void onRemoteQueueLoadComplete(CollectionItemView container, CollectionItemView[] queueItems);

        void onRemoteQueueLoadFailed();

        void onRemoteQueueWasCleared();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;", "", "<init>", "(Ljava/lang/String;I)V", "IDLE", "LOADING_INITIAL_PAGE", "LOADING_SUBSEQUENT_PAGES", "LOAD_COMPLETE", "ABORT_LOAD", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum State {
        IDLE,
        LOADING_INITIAL_PAGE,
        LOADING_SUBSEQUENT_PAGES,
        LOAD_COMPLETE,
        ABORT_LOAD;

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());

        public static InterfaceC18961a<State> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[State.values().length];
            try {
                iArr[State.LOADING_INITIAL_PAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[State.LOADING_SUBSEQUENT_PAGES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$handlePageChanges$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$handlePageChanges$1", m24904f = "CastRemoteQueueLoader.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C138531 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$handlePageChanges$1$1, reason: invalid class name */
        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
        @InterfaceC18777e(m24903c = "com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$handlePageChanges$1$1", m24904f = "CastRemoteQueueLoader.kt", m24905l = {}, m24906m = "invokeSuspend")
        public static final class AnonymousClass1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ CastRemoteQueueLoader this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(CastRemoteQueueLoader castRemoteQueueLoader, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = castRemoteQueueLoader;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) throws JSONException {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                this.this$0.loadNextPageIfNeeded();
                return Unit.f64582a;
            }
        }

        public C138531(Continuation<? super C138531> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CastRemoteQueueLoader.this.new C138531(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C138531) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            String unused = CastRemoteQueueLoader.this.TAG;
            CastRemoteItemPage castRemoteItemPage = CastRemoteQueueLoader.this.currentPage;
            if (castRemoteItemPage != null) {
                castRemoteItemPage.isPageComplete();
            }
            CastRemoteItemPage castRemoteItemPage2 = CastRemoteQueueLoader.this.currentPage;
            if (castRemoteItemPage2 != null && castRemoteItemPage2.isPageComplete()) {
                CastRemoteQueueLoader.this.appendPageToItems();
            }
            InterfaceC4052G interfaceC4052G = CastRemoteQueueLoader.this.scope;
            C7858c c7858c = C4087Y.f13770a;
            C4101g.m6221c(interfaceC4052G, C6890q.f23247a, null, new AnonymousClass1(CastRemoteQueueLoader.this, null), 2);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$notifyContinuousPlaybackChanged$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$notifyContinuousPlaybackChanged$1", m24904f = "CastRemoteQueueLoader.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C138541 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $enabled;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C138541(boolean z10, Continuation<? super C138541> continuation) {
            super(2, continuation);
            this.$enabled = z10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CastRemoteQueueLoader.this.new C138541(this.$enabled, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C138541) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            CastRemoteQueueLoader castRemoteQueueLoader = CastRemoteQueueLoader.this;
            boolean z10 = this.$enabled;
            synchronized (castRemoteQueueLoader) {
                Iterator it = new CopyOnWriteArrayList(castRemoteQueueLoader.listeners).iterator();
                while (it.hasNext()) {
                    ((Listener) it.next()).onContinuousPlaybackChanged(z10);
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$notifyMediaQueueContainsAutoplay$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$notifyMediaQueueContainsAutoplay$1", m24904f = "CastRemoteQueueLoader.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C138551 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        int label;

        public C138551(Continuation<? super C138551> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CastRemoteQueueLoader.this.new C138551(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C138551) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            CastRemoteQueueLoader castRemoteQueueLoader = CastRemoteQueueLoader.this;
            synchronized (castRemoteQueueLoader) {
                Iterator it = new CopyOnWriteArrayList(castRemoteQueueLoader.listeners).iterator();
                while (it.hasNext()) {
                    ((Listener) it.next()).onAutoplayItemsInserted();
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$notifyMediaQueueLoadCompleted$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$notifyMediaQueueLoadCompleted$1", m24904f = "CastRemoteQueueLoader.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C138561 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        int label;

        public C138561(Continuation<? super C138561> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CastRemoteQueueLoader.this.new C138561(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C138561) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            CastRemoteQueueLoader castRemoteQueueLoader = CastRemoteQueueLoader.this;
            synchronized (castRemoteQueueLoader) {
                try {
                    for (Listener listener : new CopyOnWriteArrayList(castRemoteQueueLoader.listeners)) {
                        String str = castRemoteQueueLoader.deviceSessionId;
                        if (str != null) {
                            listener.onRemoteQueueDeviceSessionId(str);
                        }
                        listener.onRemoteQueueLoadComplete(castRemoteQueueLoader.container, castRemoteQueueLoader.items);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$notifyMediaQueueLoadFailed$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$notifyMediaQueueLoadFailed$1", m24904f = "CastRemoteQueueLoader.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C138571 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        int label;

        public C138571(Continuation<? super C138571> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CastRemoteQueueLoader.this.new C138571(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C138571) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            CastRemoteQueueLoader castRemoteQueueLoader = CastRemoteQueueLoader.this;
            synchronized (castRemoteQueueLoader) {
                Iterator it = new CopyOnWriteArrayList(castRemoteQueueLoader.listeners).iterator();
                while (it.hasNext()) {
                    ((Listener) it.next()).onRemoteQueueLoadFailed();
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$notifyMediaQueueWasCleared$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$notifyMediaQueueWasCleared$1", m24904f = "CastRemoteQueueLoader.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C138581 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        int label;

        public C138581(Continuation<? super C138581> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CastRemoteQueueLoader.this.new C138581(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C138581) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            CastRemoteQueueLoader castRemoteQueueLoader = CastRemoteQueueLoader.this;
            synchronized (castRemoteQueueLoader) {
                Iterator it = new CopyOnWriteArrayList(castRemoteQueueLoader.listeners).iterator();
                while (it.hasNext()) {
                    ((Listener) it.next()).onRemoteQueueWasCleared();
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$notifyQueueItemsInserted$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$notifyQueueItemsInserted$1", m24904f = "CastRemoteQueueLoader.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C138591 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ CollectionItemView[] $insertedItems;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C138591(CollectionItemView[] collectionItemViewArr, Continuation<? super C138591> continuation) {
            super(2, continuation);
            this.$insertedItems = collectionItemViewArr;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CastRemoteQueueLoader.this.new C138591(this.$insertedItems, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C138591) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            CastRemoteQueueLoader castRemoteQueueLoader = CastRemoteQueueLoader.this;
            CollectionItemView[] collectionItemViewArr = this.$insertedItems;
            synchronized (castRemoteQueueLoader) {
                Iterator it = new CopyOnWriteArrayList(castRemoteQueueLoader.listeners).iterator();
                while (it.hasNext()) {
                    ((Listener) it.next()).onRemoteQueueItemsInserted(collectionItemViewArr);
                }
            }
            return Unit.f64582a;
        }
    }

    public CastRemoteQueueLoader(C18123d mediaQueue) {
        C19981l.m26525g(mediaQueue, "mediaQueue");
        this.mediaQueue = mediaQueue;
        this.TAG = "CastRemoteQueueLoader";
        this.state = State.IDLE;
        this.scope = C4054H.m6142a(C1727r.m2958h("CastRemoteQueueLoader"));
        this.PAGE_SIZE = 15;
        this.loadInProgress = new AtomicBoolean(false);
        C20856m.m27423d("Must be called from the main thread.");
        mediaQueue.f58298n.add(this);
        this.listeners = new LinkedHashSet();
    }

    private final void adjustQueueToInsertedItems(int insertCount) {
        CollectionItemView[] collectionItemViewArr;
        this.mediaQueueIds = this.mediaQueue.m24092c();
        this.numOfItemsToBeLoaded += insertCount;
        CollectionItemView[] collectionItemViewArr2 = this.items;
        int length = (collectionItemViewArr2 != null ? collectionItemViewArr2.length : 0) + insertCount;
        if (collectionItemViewArr2 != null) {
            Object[] objArrCopyOf = Arrays.copyOf(collectionItemViewArr2, length);
            C19981l.m26524f(objArrCopyOf, "copyOf(...)");
            collectionItemViewArr = (CollectionItemView[]) objArrCopyOf;
        } else {
            collectionItemViewArr = null;
        }
        this.items = collectionItemViewArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void appendPageToItems() {
        JSONObject[] page;
        CollectionItemView[] collectionItemViewArr;
        MediaEntity entity;
        CastContainerResource containerResource;
        MediaEntity entity2;
        Attributes attributes;
        MediaEntity entity3;
        MediaEntity entity4;
        MediaEntity entity5;
        CastRemoteItemPage castRemoteItemPage = this.currentPage;
        if (castRemoteItemPage != null) {
            castRemoteItemPage.getStartIndex();
        }
        CastRemoteItemPage castRemoteItemPage2 = this.currentPage;
        if (castRemoteItemPage2 != null) {
            castRemoteItemPage2.getSize();
        }
        CastRemoteItemPage castRemoteItemPage3 = this.currentPage;
        if (castRemoteItemPage3 == null || (page = castRemoteItemPage3.getPage()) == null) {
            return;
        }
        int length = page.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            JSONObject jSONObject = page[i10];
            int i12 = i11 + 1;
            CastRemoteItemPage castRemoteItemPage4 = this.currentPage;
            Integer numValueOf = castRemoteItemPage4 != null ? Integer.valueOf(castRemoteItemPage4.getStartIndex()) : null;
            C19981l.m26522d(numValueOf);
            int iIntValue = numValueOf.intValue() + i11;
            C18823r c18823r = C25000a2.f85223a;
            String strValueOf = String.valueOf(jSONObject);
            c18823r.getClass();
            CastMediaQueueResource castMediaQueueResource = (CastMediaQueueResource) c18823r.m25051b(CastMediaQueueResource.INSTANCE.serializer(), strValueOf);
            Objects.toString(castMediaQueueResource);
            int[] iArr = this.mediaQueueIds;
            if (iArr != null) {
                int i13 = iArr[iIntValue];
            }
            if (castMediaQueueResource != null && (entity5 = castMediaQueueResource.getEntity()) != null) {
                entity5.getId();
            }
            if (castMediaQueueResource != null && (entity4 = castMediaQueueResource.getEntity()) != null) {
                entity4.getType();
            }
            if (castMediaQueueResource != null && (entity3 = castMediaQueueResource.getEntity()) != null) {
                entity3.getContinuousPlayback();
            }
            if (castMediaQueueResource != null && (entity2 = castMediaQueueResource.getEntity()) != null && (attributes = entity2.getAttributes()) != null) {
                attributes.getName();
            }
            if (this.container == null) {
                if (((castMediaQueueResource == null || (containerResource = castMediaQueueResource.getContainerResource()) == null) ? null : containerResource.getEntity()) != null) {
                    CastContainerResource containerResource2 = castMediaQueueResource.getContainerResource();
                    this.container = (containerResource2 == null || (entity = containerResource2.getEntity()) == null) ? null : MediaEntity.toCollectionItemView$default(entity, null, 1, null);
                }
            }
            String str = this.deviceSessionId;
            if (str == null || str.length() == 0) {
                this.deviceSessionId = castMediaQueueResource != null ? castMediaQueueResource.getDeviceId() : null;
            }
            if ((castMediaQueueResource != null ? castMediaQueueResource.getEntity() : null) != null) {
                MediaEntity entity6 = castMediaQueueResource.getEntity();
                if (entity6 != null && (collectionItemViewArr = this.items) != null) {
                    collectionItemViewArr[iIntValue] = MediaEntity.toCollectionItemView$default(entity6, null, 1, null);
                }
            } else {
                int[] iArr2 = this.mediaQueueIds;
                if (iArr2 != null) {
                    int i14 = iArr2[iIntValue];
                }
                this.state = State.ABORT_LOAD;
            }
            i10++;
            i11 = i12;
        }
    }

    private final boolean canLoadMorePages() {
        CastRemoteItemPage castRemoteItemPage = this.currentPage;
        boolean zIsPageComplete = castRemoteItemPage != null ? castRemoteItemPage.isPageComplete() : false;
        CastRemoteItemPage castRemoteItemPage2 = this.currentPage;
        int startIndex = castRemoteItemPage2 != null ? castRemoteItemPage2.getStartIndex() : -1;
        CastRemoteItemPage castRemoteItemPage3 = this.currentPage;
        boolean z10 = startIndex + (castRemoteItemPage3 != null ? castRemoteItemPage3.getSize() : 0) < this.numOfItemsToBeLoaded;
        int remoteQueueItemCount = getRemoteQueueItemCount();
        int i10 = this.numOfItemsToBeLoaded;
        boolean z11 = i10 < remoteQueueItemCount;
        if (z11) {
            int i11 = remoteQueueItemCount - i10;
            if (i11 < 0) {
                i11 = 0;
            }
            adjustQueueToInsertedItems(i11);
        }
        return zIsPageComplete && (z10 || z11);
    }

    private final int getRemoteQueueItemCount() {
        this.mediaQueue.m24091b();
        return this.mediaQueue.m24091b();
    }

    private final void handleCurrentPageLoadResult() throws JSONException {
        CastRemoteItemPage castRemoteItemPage = this.currentPage;
        if (castRemoteItemPage != null) {
            castRemoteItemPage.isPageComplete();
        }
        CastRemoteItemPage castRemoteItemPage2 = this.currentPage;
        if (castRemoteItemPage2 == null || !castRemoteItemPage2.isPageComplete()) {
            return;
        }
        appendPageToItems();
        loadNextPageIfNeeded();
    }

    private final InterfaceC4124r0 handlePageChanges() {
        return C4101g.m6221c(this.scope, null, null, new C138531(null), 3);
    }

    private final boolean isMediaQueueReady() {
        return getRemoteQueueItemCount() > 0;
    }

    private final void loadInitialPage(int initialIndex) {
        int[] iArr;
        int[] iArr2;
        int remoteQueueItemCount = getRemoteQueueItemCount() - initialIndex;
        int iMin = Math.min(remoteQueueItemCount, this.PAGE_SIZE + initialIndex) + initialIndex;
        if (iMin < 0) {
            notifyMediaQueueLoadFailed();
        }
        int i10 = iMin - initialIndex;
        if (i10 < 0) {
            notifyMediaQueueLoadFailed();
        }
        this.currentPage = new CastRemoteItemPage(initialIndex, i10, null, 4, null);
        this.mediaQueueIds = this.mediaQueue.m24092c();
        this.numOfItemsToBeLoaded = remoteQueueItemCount;
        if (remoteQueueItemCount < 0) {
            notifyMediaQueueLoadFailed();
        }
        this.items = new CollectionItemView[this.numOfItemsToBeLoaded];
        int i11 = 0;
        for (int i12 = initialIndex; i12 < iMin; i12++) {
            C10004n c10004nM24090a = this.mediaQueue.m24090a(i12);
            if (c10004nM24090a == null && (iArr2 = this.mediaQueueIds) != null) {
                int i13 = iArr2[i12];
            }
            MediaInfo mediaInfo = c10004nM24090a != null ? c10004nM24090a.f36600a : null;
            if (mediaInfo == null && (iArr = this.mediaQueueIds) != null) {
                int i14 = iArr[i12];
            }
            JSONObject jSONObject = mediaInfo != null ? mediaInfo.f54204T : null;
            if (jSONObject != null) {
                CastRemoteItemPage castRemoteItemPage = this.currentPage;
                if (castRemoteItemPage != null) {
                    castRemoteItemPage.addJSONAtIndex(i12, jSONObject);
                }
                i11++;
            } else {
                this.mediaQueue.m24093d(i12);
            }
        }
        this.numOfItemsLoaded += i11;
    }

    public static /* synthetic */ void loadInitialPage$default(CastRemoteQueueLoader castRemoteQueueLoader, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        castRemoteQueueLoader.loadInitialPage(i10);
    }

    private final void loadNextPage(CastRemoteItemPage.Reason reason) throws JSONException {
        MediaInfo mediaInfo;
        CastRemoteItemPage castRemoteItemPage = this.currentPage;
        if (castRemoteItemPage != null) {
            int iIntValue = Integer.valueOf(castRemoteItemPage.getStartIndex()).intValue();
            CastRemoteItemPage castRemoteItemPage2 = this.currentPage;
            Integer numValueOf = castRemoteItemPage2 != null ? Integer.valueOf(castRemoteItemPage2.getSize()) : null;
            C19981l.m26522d(numValueOf);
            int iIntValue2 = numValueOf.intValue() + iIntValue;
            int iMin = Math.min(this.numOfItemsToBeLoaded - iIntValue2, this.PAGE_SIZE) + iIntValue2;
            this.mediaQueue.m24091b();
            this.currentPage = new CastRemoteItemPage(iIntValue2, iMin - iIntValue2, reason);
            int i10 = 0;
            while (iIntValue2 < iMin) {
                C10004n c10004nM24090a = this.mediaQueue.m24090a(iIntValue2);
                if (c10004nM24090a != null && (mediaInfo = c10004nM24090a.f36600a) != null) {
                    JSONObject jSONObject = mediaInfo.f54204T;
                    if (jSONObject != null) {
                        jSONObject.toString(2);
                    }
                    if (jSONObject != null) {
                        this.mediaQueue.m24093d(iIntValue2);
                        CastRemoteItemPage castRemoteItemPage3 = this.currentPage;
                        if (castRemoteItemPage3 != null) {
                            castRemoteItemPage3.addJSONAtIndex(iIntValue2, jSONObject);
                        }
                        i10++;
                    } else {
                        this.mediaQueue.m24093d(iIntValue2);
                    }
                }
                iIntValue2++;
            }
            this.numOfItemsLoaded += i10;
        }
    }

    public static /* synthetic */ void loadNextPage$default(CastRemoteQueueLoader castRemoteQueueLoader, CastRemoteItemPage.Reason reason, int i10, Object obj) throws JSONException {
        if ((i10 & 1) != 0) {
            reason = CastRemoteItemPage.Reason.RemoteQueueLoad;
        }
        castRemoteQueueLoader.loadNextPage(reason);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadNextPageIfNeeded() throws JSONException {
        int[] iArr;
        if (this.state == State.ABORT_LOAD) {
            resetInternalState();
        }
        if (canLoadMorePages()) {
            this.state = State.LOADING_SUBSEQUENT_PAGES;
            loadNextPage$default(this, null, 1, null);
        } else {
            this.state = State.LOAD_COMPLETE;
            this.loadInProgress.set(false);
            int i10 = this.numOfItemsLoaded;
            if (i10 == this.numOfItemsToBeLoaded && (iArr = this.mediaQueueIds) != null && i10 == iArr.length) {
                CastRemoteItemPage castRemoteItemPage = this.currentPage;
                if ((castRemoteItemPage != null ? castRemoteItemPage.getType() : null) == CastRemoteItemPage.Reason.RemoteQueueLoad) {
                    notifyMediaQueueLoadCompleted();
                } else {
                    notifyQueueItemsInserted();
                }
            }
        }
        Objects.toString(this.state);
    }

    private final void loadResourcesFromIndexes(int[] indexes) throws JSONException {
        MediaInfo mediaInfo;
        CastRemoteItemPage castRemoteItemPage = this.currentPage;
        if (castRemoteItemPage != null) {
            int size = castRemoteItemPage.getSize();
            int i10 = 0;
            if (indexes != null) {
                int length = indexes.length;
                int i11 = 0;
                while (i10 < length) {
                    int i12 = indexes[i10];
                    C10004n c10004nM24090a = this.mediaQueue.m24090a(i12);
                    if (c10004nM24090a != null && (mediaInfo = c10004nM24090a.f36600a) != null) {
                        JSONObject jSONObject = mediaInfo.f54204T;
                        if (jSONObject != null) {
                            jSONObject.toString(2);
                        }
                        if (jSONObject != null) {
                            CastRemoteItemPage castRemoteItemPage2 = this.currentPage;
                            Integer numValueOf = castRemoteItemPage2 != null ? Integer.valueOf(castRemoteItemPage2.getStartIndex()) : null;
                            C19981l.m26522d(numValueOf);
                            int iIntValue = i12 - numValueOf.intValue();
                            if (iIntValue < 0 || iIntValue >= size) {
                                int i13 = this.mediaQueue.m24092c()[i12];
                            } else {
                                int i14 = this.mediaQueue.m24092c()[i12];
                                CastRemoteItemPage castRemoteItemPage3 = this.currentPage;
                                if (castRemoteItemPage3 != null) {
                                    castRemoteItemPage3.addJSONAtIndex(iIntValue, jSONObject);
                                }
                                i11++;
                            }
                        } else {
                            this.mediaQueue.m24093d(i12);
                        }
                    }
                    i10++;
                }
                i10 = i11;
            }
            this.numOfItemsLoaded += i10;
        }
    }

    private final void notifyContinuousPlaybackChanged(boolean enabled) {
        C4101g.m6221c(this.scope, null, null, new C138541(enabled, null), 3);
    }

    private final void notifyMediaQueueContainsAutoplay() {
        C4101g.m6221c(this.scope, null, null, new C138551(null), 3);
    }

    private final void notifyMediaQueueLoadCompleted() {
        C4101g.m6221c(this.scope, null, null, new C138561(null), 3);
    }

    private final void notifyMediaQueueLoadFailed() {
        reset();
        C4101g.m6221c(this.scope, null, null, new C138571(null), 3);
    }

    private final void notifyMediaQueueWasCleared() {
        C4101g.m6221c(this.scope, null, null, new C138581(null), 3);
    }

    private final void notifyQueueItemsInserted() {
        Boolean boolValueOf;
        CastRemoteItemPage castRemoteItemPage = this.currentPage;
        int startIndex = castRemoteItemPage != null ? castRemoteItemPage.getStartIndex() : -1;
        if (startIndex < 0) {
            notifyMediaQueueLoadFailed();
            return;
        }
        CastRemoteItemPage castRemoteItemPage2 = this.currentPage;
        int size = (castRemoteItemPage2 != null ? castRemoteItemPage2.getSize() : -1) + startIndex;
        if (size < startIndex) {
            notifyMediaQueueLoadFailed();
            return;
        }
        CollectionItemView[] collectionItemViewArr = this.items;
        CollectionItemView[] collectionItemViewArr2 = collectionItemViewArr != null ? (CollectionItemView[]) C20236f0.m26732n(collectionItemViewArr, startIndex, size) : null;
        if (collectionItemViewArr2 != null) {
            boolean z10 = false;
            for (CollectionItemView collectionItemView : collectionItemViewArr2) {
                if ((collectionItemView instanceof PlaybackItem) && ((PlaybackItem) collectionItemView).isContinuousPlayback()) {
                    z10 = true;
                    break;
                }
            }
            boolValueOf = Boolean.valueOf(z10);
        } else {
            boolValueOf = null;
        }
        if (C19981l.m26521c(boolValueOf, Boolean.TRUE)) {
            notifyMediaQueueContainsAutoplay();
        }
        C4101g.m6221c(this.scope, null, null, new C138591(collectionItemViewArr2, null), 3);
    }

    private final void removeResourcesAtIndexes(int[] indexes) {
        if (this.currentPage == null || indexes == null || this.mediaQueueIds == null) {
            return;
        }
        this.currentPage = new CastRemoteItemPage(getRemoteQueueItemCount(), 0, null, 4, null);
        int length = indexes.length;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (i10 >= length) {
                break;
            }
            int i12 = indexes[i10];
            int[] iArr = this.mediaQueueIds;
            Integer numValueOf = iArr != null ? Integer.valueOf(iArr.length) : null;
            C19981l.m26522d(numValueOf);
            if (i12 < numValueOf.intValue()) {
                i11++;
            }
            i10++;
        }
        int[] iArr2 = this.mediaQueueIds;
        C19981l.m26522d(iArr2 != null ? Integer.valueOf(iArr2.length) : null);
        this.mediaQueueIds = this.mediaQueue.m24092c();
        int i13 = this.numOfItemsToBeLoaded - i11;
        this.numOfItemsToBeLoaded = i13;
        this.numOfItemsLoaded -= i11;
        if (this.state == State.LOADING_SUBSEQUENT_PAGES) {
            this.numOfItemsLoaded = i13;
            this.state = State.LOAD_COMPLETE;
        }
    }

    private final void resetInternalState() {
        this.container = null;
        this.numOfItemsLoaded = 0;
        this.numOfItemsToBeLoaded = 0;
        this.currentPage = null;
        this.mediaQueueIds = null;
        this.items = null;
        this.state = State.IDLE;
        this.deviceSessionId = null;
    }

    public final void addListener(Listener listener) {
        C19981l.m26525g(listener, "listener");
        synchronized (this) {
            this.listeners.add(listener);
        }
    }

    /* JADX INFO: renamed from: container, reason: from getter */
    public final CollectionItemView getContainer() {
        return this.container;
    }

    public final boolean isLoadingInProgress() {
        return this.loadInProgress.get();
    }

    @Override // de.C18123d.a
    public void itemsInsertedInRange(int insertIndex, int insertCount) throws JSONException {
        Objects.toString(this.state);
        int i10 = insertIndex + insertCount;
        while (insertIndex < i10) {
            this.mediaQueue.m24093d(insertIndex);
            insertIndex++;
        }
        State state = this.state;
        if (state == State.LOAD_COMPLETE || state == State.IDLE) {
            adjustQueueToInsertedItems(insertCount);
            loadNextPage(CastRemoteItemPage.Reason.ItemsInserted);
            handleCurrentPageLoadResult();
            this.state = State.LOADING_SUBSEQUENT_PAGES;
        }
    }

    @Override // de.C18123d.a
    public void itemsReloaded() throws JSONException {
        this.mediaQueue.m24091b();
        this.mediaQueue.m24092c();
        Objects.toString(this.state);
        if (this.mediaQueue.m24091b() == 0 || this.mediaQueue.m24092c().length == 0) {
            resetInternalState();
            notifyMediaQueueWasCleared();
        } else if (this.state == State.IDLE) {
            loadInitialPage$default(this, 0, 1, null);
            handleCurrentPageLoadResult();
            this.state = State.LOADING_INITIAL_PAGE;
        }
    }

    @Override // de.C18123d.a
    public void itemsRemovedAtIndexes(int[] indexes) {
        C19981l.m26525g(indexes, "indexes");
        Objects.toString(this.state);
        for (int i10 : indexes) {
        }
        removeResourcesAtIndexes(indexes);
    }

    @Override // de.C18123d.a
    public void itemsUpdatedAtIndexes(int[] indexes) throws JSONException {
        C19981l.m26525g(indexes, "indexes");
        Objects.toString(this.state);
        int i10 = WhenMappings.$EnumSwitchMapping$0[this.state.ordinal()];
        if (i10 == 1 || i10 == 2) {
            loadResourcesFromIndexes(indexes);
            handlePageChanges();
        } else {
            new StringBuilder("MQCBK itemsUpdatedAtIndexes() state is not loading. state: ").append(this.state);
        }
    }

    /* JADX INFO: renamed from: loadState, reason: from getter */
    public final State getState() {
        return this.state;
    }

    @Override // de.C18123d.a
    public void mediaQueueChanged() {
        this.mediaQueue.m24091b();
        this.mediaQueue.m24092c();
        Objects.toString(this.state);
    }

    @Override // de.C18123d.a
    public void mediaQueueWillChange() {
        Objects.toString(this.state);
    }

    public final void onContinuousPlaybackChanged(boolean enabled) {
        notifyContinuousPlaybackChanged(enabled);
    }

    public final CollectionItemView[] queueItems() {
        CollectionItemView[] collectionItemViewArr = this.items;
        if (collectionItemViewArr != null) {
            return (CollectionItemView[]) collectionItemViewArr.clone();
        }
        return null;
    }

    public final void removeListener(Listener listener) {
        C19981l.m26525g(listener, "listener");
        synchronized (this) {
            this.listeners.remove(listener);
        }
    }

    public final void reset() {
        stopLoading();
        resetInternalState();
    }

    public final void startLoading() {
        if (this.loadInProgress.get()) {
            return;
        }
        this.mediaQueue.m24091b();
        int iM24091b = this.mediaQueue.m24091b() / this.PAGE_SIZE;
        this.loadInProgress.set(true);
        if (isMediaQueueReady()) {
            this.state = State.LOADING_INITIAL_PAGE;
            loadInitialPage$default(this, 0, 1, null);
            handleCurrentPageLoadResult();
        }
    }

    public final void stopLoading() {
        if (this.loadInProgress.get()) {
            Objects.toString(this.currentPage);
            C4054H.m6145d(this.scope, null);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0018B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u000bJ\u0013\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n¢\u0006\u0002\u0010\u0012J\u0006\u0010\u0013\u001a\u00020\u0014J\u0006\u0010\u0015\u001a\u00020\u0003J\u0006\u0010\u0016\u001a\u00020\u0003J\u0006\u0010\u0017\u001a\u00020\u0006R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\f¨\u0006\u0019"}, m26487d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;", "", "startIndex", "", PlayerConstants.KEY_PLAYBACK_ASSET_SIZE, "type", "Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage$Reason;", "<init>", "(IILcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage$Reason;)V", Event.PAGE, "", "Lorg/json/JSONObject;", "[Lorg/json/JSONObject;", "addJSONAtIndex", "", "index", "jsonObject", "getPageData", "()[Lorg/json/JSONObject;", "isPageComplete", "", "getStartIndex", "getSize", "getType", "Reason", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class CastRemoteItemPage {
        private JSONObject[] page;
        private final int size;
        private final int startIndex;
        private final Reason type;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m26487d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage$Reason;", "", "<init>", "(Ljava/lang/String;I)V", "RemoteQueueLoad", "ItemsInserted", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public enum Reason {
            RemoteQueueLoad,
            ItemsInserted;

            private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());

            public static InterfaceC18961a<Reason> getEntries() {
                return $ENTRIES;
            }
        }

        public CastRemoteItemPage(int i10, int i11, Reason type) {
            C19981l.m26525g(type, "type");
            this.startIndex = i10;
            this.size = i11;
            this.type = type;
            this.page = new JSONObject[i11];
        }

        public final void addJSONAtIndex(int index, JSONObject jsonObject) {
            JSONObject[] jSONObjectArr = this.page;
            if (index < jSONObjectArr.length) {
                jSONObjectArr[index] = jsonObject;
            }
        }

        /* JADX INFO: renamed from: getPageData, reason: from getter */
        public final JSONObject[] getPage() {
            return this.page;
        }

        public final int getSize() {
            return this.size;
        }

        public final int getStartIndex() {
            return this.startIndex;
        }

        public final Reason getType() {
            return this.type;
        }

        public final boolean isPageComplete() {
            return !C10075n.m14354N(this.page, null) && this.page.length == this.size;
        }

        public /* synthetic */ CastRemoteItemPage(int i10, int i11, Reason reason, int i12, C19976g c19976g) {
            this(i10, i11, (i12 & 4) != 0 ? Reason.RemoteQueueLoad : reason);
        }
    }
}
