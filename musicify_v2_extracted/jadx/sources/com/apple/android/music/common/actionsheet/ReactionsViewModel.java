package com.apple.android.music.common.actionsheet;

import C3.C0993k;
import Nj.C1699g;
import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.common.views.EmojiKeyboard;
import com.apple.android.music.data.emoji.db.entities.EmojiClass;
import com.apple.android.music.mediaapi.models.DataProvider;
import com.apple.android.music.mediaapi.models.GeoLocation;
import com.apple.android.music.mediaapi.models.Link;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.MusicVideo;
import com.apple.android.music.mediaapi.models.Reaction;
import com.apple.android.music.mediaapi.models.Song;
import com.apple.android.music.mediaapi.models.Ticket;
import com.apple.android.music.mediaapi.models.audioanalysis.attributes.BPM;
import com.apple.android.music.mediaapi.models.audioanalysis.attributes.Beats;
import com.apple.android.music.mediaapi.models.audioanalysis.attributes.Fades;
import com.apple.android.music.mediaapi.models.audioanalysis.attributes.Key;
import com.apple.android.music.mediaapi.models.audioanalysis.attributes.Loudness;
import com.apple.android.music.mediaapi.models.audioanalysis.attributes.LoudnessCurve;
import com.apple.android.music.mediaapi.models.audioanalysis.attributes.MainBegEnding;
import com.apple.android.music.mediaapi.models.internals.AiTrait;
import com.apple.android.music.mediaapi.models.internals.AirTime;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Association;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Description;
import com.apple.android.music.mediaapi.models.internals.Display;
import com.apple.android.music.mediaapi.models.internals.EditorialNotes;
import com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.MovieClip;
import com.apple.android.music.mediaapi.models.internals.PlayParams;
import com.apple.android.music.mediaapi.models.internals.ReactionsLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Reason;
import com.apple.android.music.mediaapi.models.internals.StructuredAddress;
import com.apple.android.music.mediaapi.models.internals.Title;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.utils.P0;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 f2\u00020\u0001:\u0001gB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00162\u0006\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020\u00112\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010 H\u0002¢\u0006\u0004\b\"\u0010#J!\u0010&\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010\u000f2\u0006\u0010%\u001a\u00020\fH\u0002¢\u0006\u0004\b&\u0010'J\u0019\u0010)\u001a\u00020\u00112\b\u0010(\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b)\u0010\u0013J\u000f\u0010*\u001a\u00020\u0011H\u0002¢\u0006\u0004\b*\u0010\u001fJ\u000f\u0010+\u001a\u00020\u0011H\u0002¢\u0006\u0004\b+\u0010\u001fJ'\u0010/\u001a\u00020\u0011\"\u0004\b\u0000\u0010,*\b\u0012\u0004\u0012\u00028\u00000-2\u0006\u0010.\u001a\u00028\u0000H\u0002¢\u0006\u0004\b/\u00100R\u001e\u00101\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\"\u00104\u001a\u0002038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u0018\u0010:\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R>\u0010?\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\f0=j\b\u0012\u0004\u0012\u00020\f`>0<8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR(\u0010E\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010\u000e\"\u0004\bH\u0010IR$\u0010J\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR$\u0010P\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010K\u001a\u0004\bQ\u0010M\"\u0004\bR\u0010OR$\u0010S\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010K\u001a\u0004\bT\u0010M\"\u0004\bU\u0010OR\"\u0010V\u001a\u0002038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bV\u00105\u001a\u0004\bW\u00107\"\u0004\bX\u00109R\u001d\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00140-8\u0006¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R\u001d\u0010^\u001a\b\u0012\u0004\u0012\u00020\b0]8\u0006¢\u0006\f\n\u0004\b^\u0010_\u001a\u0004\b`\u0010aR\u001f\u0010b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0-8\u0006¢\u0006\f\n\u0004\bb\u0010Z\u001a\u0004\bc\u0010\\R#\u0010d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00160-8\u0006¢\u0006\f\n\u0004\bd\u0010Z\u001a\u0004\be\u0010\\¨\u0006h"}, d2 = {"Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "Landroid/os/Bundle;", "arguments", "", "parseArguments", "(Landroid/os/Bundle;)Z", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getAllReactions", "()Ljava/util/List;", "", EmojiClass.TABLE_NAME, "", "updateReaction", "(Ljava/lang/String;)V", "", "num", "", "getMostRecentReactions", "(ILjava/lang/String;)Ljava/util/List;", "Landroidx/fragment/app/G;", "fm", "Lcom/apple/android/music/common/views/EmojiKeyboard;", "showEmojiKeyboard", "(Landroidx/fragment/app/G;)Lcom/apple/android/music/common/views/EmojiKeyboard;", "resetCurrentData", "()V", "", Association.REACTIONS_ASSOCIATION_KEY, "populateReactionToCollaborators", "([Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "reactionString", "reactionEntity", "addToReactionMap", "(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "newEmoji", "updateReactionLocally", "clearCurrentReaction", "queryReactionsForTrack", "T", "Landroidx/lifecycle/H;", "value", "post", "(Landroidx/lifecycle/H;Ljava/lang/Object;)V", "mediaEntityReactionsList", "[Lcom/apple/android/music/mediaapi/models/MediaEntity;", "", "trackPlaylistItemPid", "J", "getTrackPlaylistItemPid", "()J", "setTrackPlaylistItemPid", "(J)V", "currentUserProfileId", "Ljava/lang/String;", "", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "reactionToListMap", "Ljava/util/Map;", "getReactionToListMap", "()Ljava/util/Map;", "setReactionToListMap", "(Ljava/util/Map;)V", "reactionList", "Ljava/util/List;", "getReactionList", "setReactionList", "(Ljava/util/List;)V", "latestReaction", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getLatestReaction", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "setLatestReaction", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "currentUsersReaction", "getCurrentUsersReaction", "setCurrentUsersReaction", "track", "getTrack", "setTrack", "playlistPersistentId", "getPlaylistPersistentId", "setPlaylistPersistentId", "collabPageLiveData", "Landroidx/lifecycle/H;", "getCollabPageLiveData", "()Landroidx/lifecycle/H;", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "showEmojiBarLiveData", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "getShowEmojiBarLiveData", "()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "currentUsersReactionLiveData", "getCurrentUsersReactionLiveData", "mostRecentReactionsListLiveData", "getMostRecentReactionsListLiveData", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReactionsViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    public static final int NUM_REACTIONS_TO_ANIMATE = 3;
    public static final int REFRESH_DATA = 8;
    private static final String TAG = "ReactionsViewModel";
    private final androidx.lifecycle.H<Integer> collabPageLiveData;
    private String currentUserProfileId;
    private MediaEntity currentUsersReaction;
    private final androidx.lifecycle.H<MediaEntity> currentUsersReactionLiveData;
    private MediaEntity latestReaction;
    private MediaEntity[] mediaEntityReactionsList;
    private final androidx.lifecycle.H<List<String>> mostRecentReactionsListLiveData;
    private long playlistPersistentId;
    private List<String> reactionList;
    private Map<String, ArrayList<MediaEntity>> reactionToListMap;
    private final SingleLiveEventObservable<Boolean> showEmojiBarLiveData;
    private MediaEntity track;
    private long trackPlaylistItemPid;

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = ReactionsViewModel.TAG;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.actionsheet.ReactionsViewModel$queryReactionsForTrack$2", f = "ReactionsViewModel.kt", l = {BR.memoryUsageString, BR.moduleFcKind}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f40843a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ MediaLibrary f40844b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ M6.d f40845c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ ReactionsViewModel f40846d;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.common.actionsheet.ReactionsViewModel$queryReactionsForTrack$2$1", f = "ReactionsViewModel.kt", l = {}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ ReactionsViewModel f40847a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ MediaApiResponse f40848b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ReactionsViewModel reactionsViewModel, MediaApiResponse mediaApiResponse, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f40847a = reactionsViewModel;
                this.f40848b = mediaApiResponse;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f40847a, this.f40848b, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
                return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                p020ai.r.b(obj);
                MediaApiResponse mediaApiResponse = this.f40848b;
                this.f40847a.populateReactionToCollaborators(mediaApiResponse != null ? mediaApiResponse.getData() : null);
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(MediaLibrary mediaLibrary, M6.d dVar, ReactionsViewModel reactionsViewModel, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f40844b = mediaLibrary;
            this.f40845c = dVar;
            this.f40846d = reactionsViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f40844b, this.f40845c, this.f40846d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0063, code lost:
        
            if (Nj.C1699g.f(r7, r3, r6) == r0) goto L22;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Exception {
            /*
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f40843a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1c
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                p020ai.r.b(r7)
                goto L66
            L10:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L18:
                p020ai.r.b(r7)
                goto L30
            L1c:
                p020ai.r.b(r7)
                com.apple.android.medialibrary.library.MediaLibrary r7 = r6.f40844b
                M6.d r1 = r6.f40845c
                zh.m r7 = r7.x(r1)
                r6.f40843a = r3
                java.lang.Object r7 = com.apple.android.music.utils.P0.a(r7, r6)
                if (r7 != r0) goto L30
                goto L65
            L30:
                java.lang.String r1 = "toSuspendable(...)"
                kotlin.jvm.internal.l.f(r7, r1)
                com.apple.android.medialibrary.results.l r7 = (com.apple.android.medialibrary.results.l) r7
                r1 = 0
                r3 = 6
                r4 = 0
                com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = C9.G.p(r7, r1, r4, r3)     // Catch: java.lang.Throwable -> L69
                r7.release()
                com.apple.android.music.common.actionsheet.ReactionsViewModel.access$getTAG$cp()
                if (r1 == 0) goto L52
                com.apple.android.music.mediaapi.models.MediaEntity[] r7 = r1.getData()
                if (r7 == 0) goto L52
                int r7 = r7.length
                java.lang.Integer r3 = new java.lang.Integer
                r3.<init>(r7)
            L52:
                Xj.c r7 = Nj.Y.f13596a
                Oj.e r7 = Uj.q.f22955a
                com.apple.android.music.common.actionsheet.ReactionsViewModel$c$a r3 = new com.apple.android.music.common.actionsheet.ReactionsViewModel$c$a
                com.apple.android.music.common.actionsheet.ReactionsViewModel r5 = r6.f40846d
                r3.<init>(r5, r1, r4)
                r6.f40843a = r2
                java.lang.Object r6 = Nj.C1699g.f(r7, r3, r6)
                if (r6 != r0) goto L66
            L65:
                return r0
            L66:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
            L69:
                r6 = move-exception
                r7.release()
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.common.actionsheet.ReactionsViewModel.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends p108ei.a implements Nj.D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ReactionsViewModel f40849a;

        /* JADX WARN: Illegal instructions before constructor call */
        public d(ReactionsViewModel reactionsViewModel) {
            Nj.D.a aVar = Nj.D.a.f13561a;
            this.f40849a = reactionsViewModel;
            super(aVar);
        }

        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = ReactionsViewModel.TAG;
            this.f40849a.queryReactionsForTrack();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.actionsheet.ReactionsViewModel$updateReaction$2", f = "ReactionsViewModel.kt", l = {BR.inviter_email_id}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f40850a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f40852c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f40852c = str;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReactionsViewModel.this.new e(this.f40852c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws Exception {
            p522zh.m mVarE;
            Object objA;
            Long playlistItemPersistentId;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f40850a;
            ReactionsViewModel reactionsViewModel = ReactionsViewModel.this;
            if (i10 == 0) {
                p020ai.r.b(obj);
                MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                if (mediaLibraryD0 == null) {
                    String unused = ReactionsViewModel.TAG;
                    return Unit.f62964a;
                }
                MediaLibrary.e eVar = MediaLibrary.e.EntityTypeContainer;
                M6.d.b bVar = M6.d.b.ID_TYPE_PID;
                M6.d dVar = new M6.d(eVar, bVar, reactionsViewModel.getPlaylistPersistentId());
                MediaEntity track = reactionsViewModel.getTrack();
                LibraryAttributes libraryAttributes = track != null ? track.getLibraryAttributes() : null;
                ItemLibraryAttributes itemLibraryAttributes = libraryAttributes instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes : null;
                M6.d dVar2 = new M6.d(MediaLibrary.e.EntityTypeContainerItem, bVar, (itemLibraryAttributes == null || (playlistItemPersistentId = itemLibraryAttributes.getPlaylistItemPersistentId()) == null) ? reactionsViewModel.getTrackPlaylistItemPid() : playlistItemPersistentId.longValue());
                String profileId = reactionsViewModel.currentUserProfileId;
                String str = this.f40852c;
                if (str == null) {
                    str = "";
                }
                String str2 = str;
                com.apple.android.medialibrary.library.a aVar2 = (com.apple.android.medialibrary.library.a) mediaLibraryD0;
                if (aVar2.isReady()) {
                    int i11 = I6.z.f7368k;
                    SVMediaLibrary.SVMediaLibraryPtr library = aVar2.f37778g;
                    kotlin.jvm.internal.l.g(library, "library");
                    kotlin.jvm.internal.l.g(profileId, "profileId");
                    E6.a operationManager = aVar2.f37775d;
                    kotlin.jvm.internal.l.g(operationManager, "operationManager");
                    E5.b idGenerator = aVar2.f37776e;
                    kotlin.jvm.internal.l.g(idGenerator, "idGenerator");
                    I6.z zVar = new I6.z(library, dVar, dVar2, profileId, str2, aVar2, ((AtomicInteger) idGenerator.f3194a).getAndIncrement());
                    ExecutorService executorService = I6.V.f7270e;
                    Oh.o oVar = Wh.a.f25060a;
                    mVarE = new Mh.g(new Mh.d(new Mh.f(zVar.l(new Oh.d(executorService)), new G6.i(zVar, operationManager)), new G6.h(zVar, operationManager)), new G6.j(zVar, operationManager));
                } else {
                    mVarE = p522zh.m.e(new A6.b("ReactionToPlaylistItem error, state = " + aVar2.f37779h));
                }
                this.f40850a = 1;
                objA = P0.a(mVarE, this);
                if (objA == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
                objA = obj;
            }
            kotlin.jvm.internal.l.f(objA, "toSuspendable(...)");
            SVMediaError sVMediaError = (SVMediaError) objA;
            String unused2 = ReactionsViewModel.TAG;
            sVMediaError.toString();
            if (sVMediaError.code() == SVMediaError.a.NoError) {
                reactionsViewModel.queryReactionsForTrack();
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReactionsViewModel(Application application) {
        super(application);
        kotlin.jvm.internal.l.g(application, "application");
        this.trackPlaylistItemPid = -1L;
        this.reactionToListMap = new LinkedHashMap();
        this.reactionList = new ArrayList();
        this.collabPageLiveData = new MutableLiveData();
        this.showEmojiBarLiveData = new SingleLiveEventObservable<>();
        this.currentUsersReactionLiveData = new MutableLiveData();
        this.mostRecentReactionsListLiveData = new MutableLiveData();
    }

    private final void addToReactionMap(String reactionString, MediaEntity reactionEntity) {
        if (reactionString != null) {
            if (this.reactionToListMap.containsKey(reactionString)) {
                ArrayList<MediaEntity> arrayList = this.reactionToListMap.get(reactionString);
                if (arrayList != null) {
                    kotlin.jvm.internal.l.e(reactionEntity, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Reaction");
                    arrayList.add((Reaction) reactionEntity);
                }
            } else {
                this.reactionList.add(reactionString);
                Map<String, ArrayList<MediaEntity>> map = this.reactionToListMap;
                kotlin.jvm.internal.l.e(reactionEntity, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Reaction");
                map.put(reactionString, p042bi.o.p((Reaction) reactionEntity));
            }
            kotlin.jvm.internal.l.e(reactionEntity, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Reaction");
            LibraryAttributes libraryAttributes = ((Reaction) reactionEntity).getLibraryAttributes();
            kotlin.jvm.internal.l.e(libraryAttributes, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ReactionsLibraryAttributes");
            String personCloudIdentifier = ((ReactionsLibraryAttributes) libraryAttributes).getPersonCloudIdentifier();
            if (personCloudIdentifier == null || !personCloudIdentifier.equals(this.currentUserProfileId)) {
                return;
            }
            this.currentUsersReaction = reactionEntity;
            Attributes attributes = reactionEntity.getAttributes();
            if (attributes != null) {
                attributes.getReaction();
            }
        }
    }

    private final void clearCurrentReaction() {
        ArrayList<MediaEntity> arrayList;
        Attributes attributes;
        MediaEntity mediaEntity = this.currentUsersReaction;
        String reaction = (mediaEntity == null || (attributes = mediaEntity.getAttributes()) == null) ? null : attributes.getReaction();
        if (reaction != null && (arrayList = this.reactionToListMap.get(reaction)) != null) {
            kotlin.jvm.internal.J.a(arrayList).remove(this.currentUsersReaction);
        }
        this.currentUsersReaction = null;
    }

    public static /* synthetic */ List getMostRecentReactions$default(ReactionsViewModel reactionsViewModel, int i10, String str, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = null;
        }
        return reactionsViewModel.getMostRecentReactions(i10, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void populateReactionToCollaborators(MediaEntity[] reactions) {
        Meta meta;
        Map<String, Association> associations;
        Association association;
        this.reactionList = new ArrayList();
        this.reactionToListMap = new LinkedHashMap();
        if (reactions != null) {
            for (MediaEntity mediaEntity : reactions) {
                Attributes attributes = mediaEntity.getAttributes();
                addToReactionMap(attributes != null ? attributes.getReaction() : null, mediaEntity);
            }
        }
        this.latestReaction = reactions != null ? (MediaEntity) p042bi.n.W(0, reactions) : null;
        post(this.currentUsersReactionLiveData, this.currentUsersReaction);
        MediaEntity mediaEntity2 = this.track;
        if (mediaEntity2 != null && (meta = mediaEntity2.getMeta()) != null && (associations = meta.getAssociations()) != null && (association = associations.get(Association.REACTIONS_ASSOCIATION_KEY)) != null) {
            association.setEntities(reactions);
        }
        this.mediaEntityReactionsList = reactions;
        post(this.mostRecentReactionsListLiveData, getMostRecentReactions$default(this, 3, null, 2, null));
        post(this.collabPageLiveData, 8);
    }

    private final <T> void post(androidx.lifecycle.H<T> h3, T t9) {
        MutableLiveData mutableLiveData = h3 instanceof MutableLiveData ? (MutableLiveData) h3 : null;
        if (mutableLiveData != null) {
            mutableLiveData.postValue(t9);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void queryReactionsForTrack() {
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null) {
            return;
        }
        M6.d dVar = new M6.d(MediaLibrary.e.EntityTypeContainerItem, M6.d.b.ID_TYPE_PID, this.trackPlaylistItemPid);
        p413u3.a aVarA = androidx.lifecycle.c0.a(this);
        Xj.c cVar = Nj.Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b.plus(new b(Nj.D.a.f13561a)), null, new c(mediaLibraryD0, dVar, this, null), 2);
    }

    private final void resetCurrentData() {
        this.reactionList = new ArrayList();
        this.latestReaction = null;
        this.mediaEntityReactionsList = null;
        this.trackPlaylistItemPid = -1L;
        this.reactionToListMap = new LinkedHashMap();
        this.currentUsersReaction = null;
        this.track = null;
        this.playlistPersistentId = 0L;
    }

    private final void updateReactionLocally(String newEmoji) {
        MediaEntity mediaEntity;
        Attributes attributes;
        ArrayList<MediaEntity> arrayList;
        Attributes attributes2;
        String str = newEmoji;
        MediaEntity mediaEntity2 = this.currentUsersReaction;
        String reaction = (mediaEntity2 == null || (attributes2 = mediaEntity2.getAttributes()) == null) ? null : attributes2.getReaction();
        if (reaction != null && (arrayList = this.reactionToListMap.get(reaction)) != null && p042bi.v.T(arrayList, this.currentUsersReaction)) {
            kotlin.jvm.internal.J.a(arrayList).remove(this.currentUsersReaction);
            arrayList.size();
            if (arrayList.size() == 0) {
                this.reactionToListMap.remove(reaction);
                this.reactionList.remove(reaction);
            }
        }
        if (str == null) {
            clearCurrentReaction();
            post(this.currentUsersReactionLiveData, this.currentUsersReaction);
            return;
        }
        MediaEntity reaction2 = this.currentUsersReaction;
        if (reaction2 == null) {
            com.apple.android.music.model.Reaction reaction3 = new com.apple.android.music.model.Reaction();
            reaction3.setReaction(str);
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            AppleMusicApplication.a.a();
            UserProfile userProfileC = Xa.c.c();
            reaction3.setPersonName(userProfileC != null ? userProfileC.getName() : null);
            AppleMusicApplication.a.a();
            UserProfile userProfileC2 = Xa.c.c();
            reaction3.setPersonCloudIdentifier(userProfileC2 != null ? userProfileC2.getSocialProfileId() : null);
            reaction2 = new Reaction(reaction3);
        }
        MediaEntity mediaEntity3 = this.currentUsersReaction;
        if (mediaEntity3 != null && (attributes = mediaEntity3.getAttributes()) != null) {
            attributes.getName();
        }
        MediaEntity mediaEntity4 = this.currentUsersReaction;
        if (mediaEntity4 != null) {
            Attributes attributes3 = mediaEntity4.getAttributes();
            mediaEntity = reaction2;
            str = newEmoji;
            mediaEntity4.setAttributes(new Attributes((String) null, (String) null, (Date) null, attributes3 != null ? attributes3.getName() : null, (String[]) null, (String) null, (Artwork) null, (PlayParams) null, (Integer) null, (Boolean) null, (EditorialNotes) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (String) null, (String) null, (String) null, (Description) null, (String) null, (String) null, (Integer) null, (Boolean) null, (Boolean) null, (Integer) null, (Boolean) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (Integer) null, (Boolean) null, (String) null, (String) null, (AirTime) null, (Boolean) null, (String) null, (String[]) null, (String) null, (Boolean) null, (Boolean) null, (Integer) null, (Long) null, (String) null, (Boolean) null, (Boolean) null, (String) null, (Integer) null, (String) null, (String) null, (List) null, (Map) null, (Float) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (Display) null, (Title) null, (Boolean) null, (Boolean) null, (String) null, (String[]) null, (String) null, (String) null, (Map) null, (Boolean) null, (Reason) null, (Title) null, (String) null, (Link) null, (Map) null, (Map) null, (String) null, (String) null, (Map) null, (Map) null, (String) null, (String) null, (Boolean) null, (String) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (Integer) null, (String[]) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (String) null, (Long) null, (Map) null, (Boolean) null, (Float) null, (Boolean) null, (Float) null, (String) null, (String) null, (Map) null, (String) null, (String) null, (String) null, (MainBegEnding) null, (MainBegEnding) null, (Loudness) null, (BPM) null, (MainBegEnding) null, (MainBegEnding) null, (MainBegEnding) null, (Beats) null, (Key) null, (LoudnessCurve) null, (Fades) null, (MovieClip[]) null, (Artwork) null, (String) null, (String) null, (Boolean) null, (String) null, (Boolean) null, (Artwork) null, (String) null, (String) null, (Boolean) null, (Link[]) null, (Boolean) null, (String) null, (String) null, (Artwork) null, (String) null, (String) null, (Boolean) null, (String) null, (String) null, (String) null, newEmoji, (String[]) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (String[]) null, (String) null, (Integer) null, (Integer) null, (String) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (Artwork) null, (String) null, false, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (Ticket[]) null, (DataProvider[]) null, (StructuredAddress) null, (GeoLocation) null, (String) null, (String) null, (String) null, (AiTrait[]) null, -9, -1, -1, -1, -131073, 16777215, (C5263g) null));
        } else {
            mediaEntity = reaction2;
        }
        this.latestReaction = this.currentUsersReaction;
        addToReactionMap(str, mediaEntity);
        post(this.mostRecentReactionsListLiveData, getMostRecentReactions(3, str));
    }

    public final List<MediaEntity> getAllReactions() {
        Meta meta;
        Map<String, Association> associations;
        Association association;
        MediaEntity[] entities;
        MediaEntity[] mediaEntityArr = this.mediaEntityReactionsList;
        if (mediaEntityArr != null) {
            return C5335f0.d(mediaEntityArr);
        }
        MediaEntity mediaEntity = this.track;
        if (mediaEntity == null || (meta = mediaEntity.getMeta()) == null || (associations = meta.getAssociations()) == null || (association = associations.get(Association.REACTIONS_ASSOCIATION_KEY)) == null || (entities = association.getEntities()) == null) {
            return null;
        }
        return C5335f0.d(entities);
    }

    public final androidx.lifecycle.H<Integer> getCollabPageLiveData() {
        return this.collabPageLiveData;
    }

    public final MediaEntity getCurrentUsersReaction() {
        return this.currentUsersReaction;
    }

    public final androidx.lifecycle.H<MediaEntity> getCurrentUsersReactionLiveData() {
        return this.currentUsersReactionLiveData;
    }

    public final MediaEntity getLatestReaction() {
        return this.latestReaction;
    }

    public final List<String> getMostRecentReactions(int num, String emoji) {
        ArrayList arrayList = new ArrayList();
        if (emoji != null) {
            arrayList.add(emoji);
        }
        List<MediaEntity> allReactions = getAllReactions();
        if (allReactions != null) {
            for (MediaEntity mediaEntity : p042bi.v.G0(allReactions, num)) {
                Attributes attributes = mediaEntity.getAttributes();
                if ((attributes != null ? attributes.getReaction() : null) != null) {
                    Attributes attributes2 = mediaEntity.getAttributes();
                    String reaction = attributes2 != null ? attributes2.getReaction() : null;
                    kotlin.jvm.internal.l.d(reaction);
                    arrayList.add(reaction);
                }
            }
        }
        return arrayList;
    }

    public final androidx.lifecycle.H<List<String>> getMostRecentReactionsListLiveData() {
        return this.mostRecentReactionsListLiveData;
    }

    public final long getPlaylistPersistentId() {
        return this.playlistPersistentId;
    }

    public final List<String> getReactionList() {
        return this.reactionList;
    }

    public final Map<String, ArrayList<MediaEntity>> getReactionToListMap() {
        return this.reactionToListMap;
    }

    public final SingleLiveEventObservable<Boolean> getShowEmojiBarLiveData() {
        return this.showEmojiBarLiveData;
    }

    public final MediaEntity getTrack() {
        return this.track;
    }

    public final long getTrackPlaylistItemPid() {
        return this.trackPlaylistItemPid;
    }

    public final boolean parseArguments(Bundle arguments) {
        Map<String, Association> associations;
        Association association;
        Map<String, Association> associations2;
        resetCurrentData();
        long j10 = arguments != null ? arguments.getLong("medialibrary_pid") : 0L;
        this.playlistPersistentId = j10;
        if (j10 == 0) {
            return false;
        }
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        AppleMusicApplication.a.a();
        UserProfile userProfileC = Xa.c.c();
        MediaEntity[] entities = null;
        String socialProfileId = userProfileC != null ? userProfileC.getSocialProfileId() : null;
        this.currentUserProfileId = socialProfileId;
        if (socialProfileId == null) {
            C0993k.e();
            return false;
        }
        Serializable serializable = arguments != null ? arguments.getSerializable("mediaentity_item") : null;
        MediaEntity mediaEntity = serializable instanceof MediaEntity ? (MediaEntity) serializable : null;
        Objects.toString(mediaEntity);
        Objects.toString(mediaEntity);
        if (mediaEntity == null) {
            this.trackPlaylistItemPid = arguments != null ? arguments.getLong("medialibrary_playlist_item_pid") : -1L;
            queryReactionsForTrack();
        }
        Objects.toString(mediaEntity);
        if (mediaEntity == null) {
            return true;
        }
        if (!(mediaEntity instanceof Song) && !(mediaEntity instanceof MusicVideo)) {
            mediaEntity.getContentType();
            return true;
        }
        this.track = mediaEntity;
        Meta meta = mediaEntity.getMeta();
        if (((meta == null || (associations2 = meta.getAssociations()) == null) ? null : associations2.get(Association.REACTIONS_ASSOCIATION_KEY)) == null) {
            this.trackPlaylistItemPid = mediaEntity.playlistItemPersistentId();
            queryReactionsForTrack();
            return true;
        }
        this.trackPlaylistItemPid = mediaEntity.playlistItemPersistentId();
        Meta meta2 = mediaEntity.getMeta();
        if (meta2 != null && (associations = meta2.getAssociations()) != null && (association = associations.get(Association.REACTIONS_ASSOCIATION_KEY)) != null) {
            entities = association.getEntities();
        }
        populateReactionToCollaborators(entities);
        return true;
    }

    public final void setCurrentUsersReaction(MediaEntity mediaEntity) {
        this.currentUsersReaction = mediaEntity;
    }

    public final void setLatestReaction(MediaEntity mediaEntity) {
        this.latestReaction = mediaEntity;
    }

    public final void setPlaylistPersistentId(long j10) {
        this.playlistPersistentId = j10;
    }

    public final void setReactionList(List<String> list) {
        kotlin.jvm.internal.l.g(list, "<set-?>");
        this.reactionList = list;
    }

    public final void setReactionToListMap(Map<String, ArrayList<MediaEntity>> map) {
        kotlin.jvm.internal.l.g(map, "<set-?>");
        this.reactionToListMap = map;
    }

    public final void setTrack(MediaEntity mediaEntity) {
        this.track = mediaEntity;
    }

    public final void setTrackPlaylistItemPid(long j10) {
        this.trackPlaylistItemPid = j10;
    }

    public final EmojiKeyboard showEmojiKeyboard(androidx.fragment.app.G fm) {
        kotlin.jvm.internal.l.g(fm, "fm");
        EmojiKeyboard emojiKeyboard = new EmojiKeyboard();
        emojiKeyboard.show(fm, "emojiKeyboard");
        return emojiKeyboard;
    }

    public final void updateReaction(String emoji) {
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null || !((com.apple.android.medialibrary.library.a) mediaLibraryD0).isReady()) {
            return;
        }
        if (this.currentUserProfileId == null) {
            C0993k.e();
        } else {
            updateReactionLocally(emoji);
            C1699g.c(androidx.lifecycle.c0.a(this), new d(this), null, new e(emoji, null), 2);
        }
    }
}
