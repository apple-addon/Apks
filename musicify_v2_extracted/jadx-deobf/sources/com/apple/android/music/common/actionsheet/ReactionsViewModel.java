package com.apple.android.music.common.actionsheet;

import ai.C8541r;
import android.app.Application;
import android.os.Bundle;
import androidx.fragment.app.AbstractC8989G;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.MutableLiveData;
import bi.C10075n;
import bi.C10076o;
import bi.C10083v;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.common.views.EmojiKeyboard;
import com.apple.android.music.data.emoji.p584db.entities.EmojiClass;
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
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.utils.C15515P0;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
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
import kotlin.jvm.internal.C19968J;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p006A6.C0076b;
import p047C3.C0532k;
import p053C9.C0584G;
import p093E5.C1000b;
import p094E6.C1002a;
import p1000zh.AbstractC25927m;
import p136G6.C1569h;
import p136G6.C1570i;
import p136G6.C1571j;
import p177I6.AbstractC2287V;
import p177I6.C2313z;
import p259M6.C3651d;
import p270Mh.C3750d;
import p270Mh.C3752f;
import p270Mh.C3753g;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4052G;
import p311Oh.C4507d;
import p311Oh.C4518o;
import p313Oj.AbstractC4538e;
import p436Uj.C6890q;
import p475Wh.C7482a;
import p487Xa.C7754c;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;
import p890u3.C23408a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 f2\u00020\u0001:\u0001gB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00162\u0006\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020\u00112\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010 H\u0002¢\u0006\u0004\b\"\u0010#J!\u0010&\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010\u000f2\u0006\u0010%\u001a\u00020\fH\u0002¢\u0006\u0004\b&\u0010'J\u0019\u0010)\u001a\u00020\u00112\b\u0010(\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b)\u0010\u0013J\u000f\u0010*\u001a\u00020\u0011H\u0002¢\u0006\u0004\b*\u0010\u001fJ\u000f\u0010+\u001a\u00020\u0011H\u0002¢\u0006\u0004\b+\u0010\u001fJ'\u0010/\u001a\u00020\u0011\"\u0004\b\u0000\u0010,*\b\u0012\u0004\u0012\u00028\u00000-2\u0006\u0010.\u001a\u00028\u0000H\u0002¢\u0006\u0004\b/\u00100R\u001e\u00101\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\"\u00104\u001a\u0002038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u0018\u0010:\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R>\u0010?\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\f0=j\b\u0012\u0004\u0012\u00020\f`>0<8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR(\u0010E\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010\u000e\"\u0004\bH\u0010IR$\u0010J\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR$\u0010P\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010K\u001a\u0004\bQ\u0010M\"\u0004\bR\u0010OR$\u0010S\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010K\u001a\u0004\bT\u0010M\"\u0004\bU\u0010OR\"\u0010V\u001a\u0002038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bV\u00105\u001a\u0004\bW\u00107\"\u0004\bX\u00109R\u001d\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00140-8\u0006¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R\u001d\u0010^\u001a\b\u0012\u0004\u0012\u00020\b0]8\u0006¢\u0006\f\n\u0004\b^\u0010_\u001a\u0004\b`\u0010aR\u001f\u0010b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0-8\u0006¢\u0006\f\n\u0004\bb\u0010Z\u001a\u0004\bc\u0010\\R#\u0010d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00160-8\u0006¢\u0006\f\n\u0004\bd\u0010Z\u001a\u0004\be\u0010\\¨\u0006h"}, m26487d2 = {"Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "Landroid/os/Bundle;", "arguments", "", "parseArguments", "(Landroid/os/Bundle;)Z", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getAllReactions", "()Ljava/util/List;", "", EmojiClass.TABLE_NAME, "", "updateReaction", "(Ljava/lang/String;)V", "", "num", "", "getMostRecentReactions", "(ILjava/lang/String;)Ljava/util/List;", "Landroidx/fragment/app/G;", "fm", "Lcom/apple/android/music/common/views/EmojiKeyboard;", "showEmojiKeyboard", "(Landroidx/fragment/app/G;)Lcom/apple/android/music/common/views/EmojiKeyboard;", "resetCurrentData", "()V", "", Association.REACTIONS_ASSOCIATION_KEY, "populateReactionToCollaborators", "([Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "reactionString", "reactionEntity", "addToReactionMap", "(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "newEmoji", "updateReactionLocally", "clearCurrentReaction", "queryReactionsForTrack", "T", "Landroidx/lifecycle/H;", "value", "post", "(Landroidx/lifecycle/H;Ljava/lang/Object;)V", "mediaEntityReactionsList", "[Lcom/apple/android/music/mediaapi/models/MediaEntity;", "", "trackPlaylistItemPid", "J", "getTrackPlaylistItemPid", "()J", "setTrackPlaylistItemPid", "(J)V", "currentUserProfileId", "Ljava/lang/String;", "", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "reactionToListMap", "Ljava/util/Map;", "getReactionToListMap", "()Ljava/util/Map;", "setReactionToListMap", "(Ljava/util/Map;)V", "reactionList", "Ljava/util/List;", "getReactionList", "setReactionList", "(Ljava/util/List;)V", "latestReaction", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getLatestReaction", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "setLatestReaction", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "currentUsersReaction", "getCurrentUsersReaction", "setCurrentUsersReaction", "track", "getTrack", "setTrack", "playlistPersistentId", "getPlaylistPersistentId", "setPlaylistPersistentId", "collabPageLiveData", "Landroidx/lifecycle/H;", "getCollabPageLiveData", "()Landroidx/lifecycle/H;", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "showEmojiBarLiveData", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "getShowEmojiBarLiveData", "()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "currentUsersReactionLiveData", "getCurrentUsersReactionLiveData", "mostRecentReactionsListLiveData", "getMostRecentReactionsListLiveData", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ReactionsViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    public static final int NUM_REACTIONS_TO_ANIMATE = 3;
    public static final int REFRESH_DATA = 8;
    private static final String TAG = "ReactionsViewModel";
    private final AbstractC9138H<Integer> collabPageLiveData;
    private String currentUserProfileId;
    private MediaEntity currentUsersReaction;
    private final AbstractC9138H<MediaEntity> currentUsersReactionLiveData;
    private MediaEntity latestReaction;
    private MediaEntity[] mediaEntityReactionsList;
    private final AbstractC9138H<List<String>> mostRecentReactionsListLiveData;
    private long playlistPersistentId;
    private List<String> reactionList;
    private Map<String, ArrayList<MediaEntity>> reactionToListMap;
    private final SingleLiveEventObservable<Boolean> showEmojiBarLiveData;
    private MediaEntity track;
    private long trackPlaylistItemPid;

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.ReactionsViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11635b extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = ReactionsViewModel.TAG;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.ReactionsViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.actionsheet.ReactionsViewModel$queryReactionsForTrack$2", m24904f = "ReactionsViewModel.kt", m24905l = {C13449BR.memoryUsageString, C13449BR.moduleFcKind}, m24906m = "invokeSuspend")
    public static final class C11636c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f42033a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ MediaLibrary f42034b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C3651d f42035c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ ReactionsViewModel f42036d;

        /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.ReactionsViewModel$c$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.common.actionsheet.ReactionsViewModel$queryReactionsForTrack$2$1", m24904f = "ReactionsViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ReactionsViewModel f42037a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ MediaApiResponse f42038b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ReactionsViewModel reactionsViewModel, MediaApiResponse mediaApiResponse, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f42037a = reactionsViewModel;
                this.f42038b = mediaApiResponse;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f42037a, this.f42038b, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                C8541r.m11034b(obj);
                MediaApiResponse mediaApiResponse = this.f42038b;
                this.f42037a.populateReactionToCollaborators(mediaApiResponse != null ? mediaApiResponse.getData() : null);
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11636c(MediaLibrary mediaLibrary, C3651d c3651d, ReactionsViewModel reactionsViewModel, Continuation<? super C11636c> continuation) {
            super(2, continuation);
            this.f42034b = mediaLibrary;
            this.f42035c = c3651d;
            this.f42036d = reactionsViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11636c(this.f42034b, this.f42035c, this.f42036d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11636c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0063, code lost:
        
            if (p292Nj.C4101g.m6224f(r7, r3, r6) == r0) goto L22;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Exception {
            AbstractC10525l abstractC10525l;
            MediaEntity[] data;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f42033a;
            try {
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
                AbstractC25927m<AbstractC10525l> abstractC25927mMo15100x = this.f42034b.mo15100x(this.f42035c);
                this.f42033a = 1;
                obj = C15515P0.m19376a(abstractC25927mMo15100x, this);
                if (obj != enumC18475a) {
                }
                return enumC18475a;
                MediaApiResponse mediaApiResponseM1158p = C0584G.m1158p(abstractC10525l, false, null, 6);
                abstractC10525l.release();
                String unused = ReactionsViewModel.TAG;
                if (mediaApiResponseM1158p != null && (data = mediaApiResponseM1158p.getData()) != null) {
                    new Integer(data.length);
                }
                C7858c c7858c = C4087Y.f13770a;
                AbstractC4538e abstractC4538e = C6890q.f23247a;
                a aVar = new a(this.f42036d, mediaApiResponseM1158p, null);
                this.f42033a = 2;
            } catch (Throwable th2) {
                abstractC10525l.release();
                throw th2;
            }
            C19981l.m26524f(obj, "toSuspendable(...)");
            abstractC10525l = (AbstractC10525l) obj;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.ReactionsViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11637d extends AbstractC18306a implements InterfaceC4046D {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ReactionsViewModel f42039a;

        /* JADX WARN: Illegal instructions before constructor call */
        public C11637d(ReactionsViewModel reactionsViewModel) {
            InterfaceC4046D.a aVar = InterfaceC4046D.a.f13735a;
            this.f42039a = reactionsViewModel;
            super(aVar);
        }

        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = ReactionsViewModel.TAG;
            this.f42039a.queryReactionsForTrack();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.ReactionsViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.actionsheet.ReactionsViewModel$updateReaction$2", m24904f = "ReactionsViewModel.kt", m24905l = {C13449BR.inviter_email_id}, m24906m = "invokeSuspend")
    public static final class C11638e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f42040a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f42042c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11638e(String str, Continuation<? super C11638e> continuation) {
            super(2, continuation);
            this.f42042c = str;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReactionsViewModel.this.new C11638e(this.f42042c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11638e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws Exception {
            AbstractC25927m abstractC25927mM32286e;
            Object objM19376a;
            Long playlistItemPersistentId;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f42040a;
            ReactionsViewModel reactionsViewModel = ReactionsViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                if (mediaLibraryM15114d0 == null) {
                    String unused = ReactionsViewModel.TAG;
                    return Unit.f64582a;
                }
                MediaLibrary.EnumC10500e enumC10500e = MediaLibrary.EnumC10500e.EntityTypeContainer;
                C3651d.b bVar = C3651d.b.ID_TYPE_PID;
                C3651d c3651d = new C3651d(enumC10500e, bVar, reactionsViewModel.getPlaylistPersistentId());
                MediaEntity track = reactionsViewModel.getTrack();
                LibraryAttributes libraryAttributes = track != null ? track.getLibraryAttributes() : null;
                ItemLibraryAttributes itemLibraryAttributes = libraryAttributes instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes : null;
                C3651d c3651d2 = new C3651d(MediaLibrary.EnumC10500e.EntityTypeContainerItem, bVar, (itemLibraryAttributes == null || (playlistItemPersistentId = itemLibraryAttributes.getPlaylistItemPersistentId()) == null) ? reactionsViewModel.getTrackPlaylistItemPid() : playlistItemPersistentId.longValue());
                String profileId = reactionsViewModel.currentUserProfileId;
                String str = this.f42042c;
                if (str == null) {
                    str = "";
                }
                String str2 = str;
                C10503a c10503a = (C10503a) mediaLibraryM15114d0;
                if (c10503a.isReady()) {
                    int i11 = C2313z.f7445k;
                    SVMediaLibrary.SVMediaLibraryPtr library = c10503a.f38371g;
                    C19981l.m26525g(library, "library");
                    C19981l.m26525g(profileId, "profileId");
                    C1002a operationManager = c10503a.f38368d;
                    C19981l.m26525g(operationManager, "operationManager");
                    C1000b idGenerator = c10503a.f38369e;
                    C19981l.m26525g(idGenerator, "idGenerator");
                    C2313z c2313z = new C2313z(library, c3651d, c3651d2, profileId, str2, c10503a, ((AtomicInteger) idGenerator.f3199a).getAndIncrement());
                    ExecutorService executorService = AbstractC2287V.f7345e;
                    C4518o c4518o = C7482a.f25397a;
                    abstractC25927mM32286e = new C3753g(new C3750d(new C3752f(c2313z.m32296l(new C4507d(executorService)), new C1570i(c2313z, operationManager)), new C1569h(c2313z, operationManager)), new C1571j(c2313z, operationManager));
                } else {
                    abstractC25927mM32286e = AbstractC25927m.m32286e(new C0076b("ReactionToPlaylistItem error, state = " + c10503a.f38372h));
                }
                this.f42040a = 1;
                objM19376a = C15515P0.m19376a(abstractC25927mM32286e, this);
                if (objM19376a == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                objM19376a = obj;
            }
            C19981l.m26524f(objM19376a, "toSuspendable(...)");
            SVMediaError sVMediaError = (SVMediaError) objM19376a;
            String unused2 = ReactionsViewModel.TAG;
            sVMediaError.toString();
            if (sVMediaError.code() == SVMediaError.EnumC10513a.NoError) {
                reactionsViewModel.queryReactionsForTrack();
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReactionsViewModel(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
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
                    C19981l.m26523e(reactionEntity, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Reaction");
                    arrayList.add((Reaction) reactionEntity);
                }
            } else {
                this.reactionList.add(reactionString);
                Map<String, ArrayList<MediaEntity>> map = this.reactionToListMap;
                C19981l.m26523e(reactionEntity, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Reaction");
                map.put(reactionString, C10076o.m14386p((Reaction) reactionEntity));
            }
            C19981l.m26523e(reactionEntity, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Reaction");
            LibraryAttributes libraryAttributes = ((Reaction) reactionEntity).getLibraryAttributes();
            C19981l.m26523e(libraryAttributes, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ReactionsLibraryAttributes");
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
            C19968J.m26503a(arrayList).remove(this.currentUsersReaction);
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
        this.latestReaction = reactions != null ? (MediaEntity) C10075n.m14363W(0, reactions) : null;
        post(this.currentUsersReactionLiveData, this.currentUsersReaction);
        MediaEntity mediaEntity2 = this.track;
        if (mediaEntity2 != null && (meta = mediaEntity2.getMeta()) != null && (associations = meta.getAssociations()) != null && (association = associations.get(Association.REACTIONS_ASSOCIATION_KEY)) != null) {
            association.setEntities(reactions);
        }
        this.mediaEntityReactionsList = reactions;
        post(this.mostRecentReactionsListLiveData, getMostRecentReactions$default(this, 3, null, 2, null));
        post(this.collabPageLiveData, 8);
    }

    private final <T> void post(AbstractC9138H<T> abstractC9138H, T t9) {
        MutableLiveData mutableLiveData = abstractC9138H instanceof MutableLiveData ? (MutableLiveData) abstractC9138H : null;
        if (mutableLiveData != null) {
            mutableLiveData.postValue(t9);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void queryReactionsForTrack() {
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            return;
        }
        C3651d c3651d = new C3651d(MediaLibrary.EnumC10500e.EntityTypeContainerItem, C3651d.b.ID_TYPE_PID, this.trackPlaylistItemPid);
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(new C11635b(InterfaceC4046D.a.f13735a)), null, new C11636c(mediaLibraryM15114d0, c3651d, this, null), 2);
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
        if (reaction != null && (arrayList = this.reactionToListMap.get(reaction)) != null && C10083v.m14436T(arrayList, this.currentUsersReaction)) {
            C19968J.m26503a(arrayList).remove(this.currentUsersReaction);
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
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            AppleMusicApplication.C10541a.m15193a();
            UserProfile userProfileM10235c = C7754c.m10235c();
            reaction3.setPersonName(userProfileM10235c != null ? userProfileM10235c.getName() : null);
            AppleMusicApplication.C10541a.m15193a();
            UserProfile userProfileM10235c2 = C7754c.m10235c();
            reaction3.setPersonCloudIdentifier(userProfileM10235c2 != null ? userProfileM10235c2.getSocialProfileId() : null);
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
            mediaEntity4.setAttributes(new Attributes((String) null, (String) null, (Date) null, attributes3 != null ? attributes3.getName() : null, (String[]) null, (String) null, (Artwork) null, (PlayParams) null, (Integer) null, (Boolean) null, (EditorialNotes) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (String) null, (String) null, (String) null, (Description) null, (String) null, (String) null, (Integer) null, (Boolean) null, (Boolean) null, (Integer) null, (Boolean) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (Integer) null, (Boolean) null, (String) null, (String) null, (AirTime) null, (Boolean) null, (String) null, (String[]) null, (String) null, (Boolean) null, (Boolean) null, (Integer) null, (Long) null, (String) null, (Boolean) null, (Boolean) null, (String) null, (Integer) null, (String) null, (String) null, (List) null, (Map) null, (Float) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (Display) null, (Title) null, (Boolean) null, (Boolean) null, (String) null, (String[]) null, (String) null, (String) null, (Map) null, (Boolean) null, (Reason) null, (Title) null, (String) null, (Link) null, (Map) null, (Map) null, (String) null, (String) null, (Map) null, (Map) null, (String) null, (String) null, (Boolean) null, (String) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (Integer) null, (String[]) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (String) null, (Long) null, (Map) null, (Boolean) null, (Float) null, (Boolean) null, (Float) null, (String) null, (String) null, (Map) null, (String) null, (String) null, (String) null, (MainBegEnding) null, (MainBegEnding) null, (Loudness) null, (BPM) null, (MainBegEnding) null, (MainBegEnding) null, (MainBegEnding) null, (Beats) null, (Key) null, (LoudnessCurve) null, (Fades) null, (MovieClip[]) null, (Artwork) null, (String) null, (String) null, (Boolean) null, (String) null, (Boolean) null, (Artwork) null, (String) null, (String) null, (Boolean) null, (Link[]) null, (Boolean) null, (String) null, (String) null, (Artwork) null, (String) null, (String) null, (Boolean) null, (String) null, (String) null, (String) null, newEmoji, (String[]) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (String[]) null, (String) null, (Integer) null, (Integer) null, (String) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (Artwork) null, (String) null, false, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (Ticket[]) null, (DataProvider[]) null, (StructuredAddress) null, (GeoLocation) null, (String) null, (String) null, (String) null, (AiTrait[]) null, -9, -1, -1, -1, -131073, 16777215, (C19976g) null));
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
            return C20236f0.m26722d(mediaEntityArr);
        }
        MediaEntity mediaEntity = this.track;
        if (mediaEntity == null || (meta = mediaEntity.getMeta()) == null || (associations = meta.getAssociations()) == null || (association = associations.get(Association.REACTIONS_ASSOCIATION_KEY)) == null || (entities = association.getEntities()) == null) {
            return null;
        }
        return C20236f0.m26722d(entities);
    }

    public final AbstractC9138H<Integer> getCollabPageLiveData() {
        return this.collabPageLiveData;
    }

    public final MediaEntity getCurrentUsersReaction() {
        return this.currentUsersReaction;
    }

    public final AbstractC9138H<MediaEntity> getCurrentUsersReactionLiveData() {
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
            for (MediaEntity mediaEntity : C10083v.m14420G0(allReactions, num)) {
                Attributes attributes = mediaEntity.getAttributes();
                if ((attributes != null ? attributes.getReaction() : null) != null) {
                    Attributes attributes2 = mediaEntity.getAttributes();
                    String reaction = attributes2 != null ? attributes2.getReaction() : null;
                    C19981l.m26522d(reaction);
                    arrayList.add(reaction);
                }
            }
        }
        return arrayList;
    }

    public final AbstractC9138H<List<String>> getMostRecentReactionsListLiveData() {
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
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        AppleMusicApplication.C10541a.m15193a();
        UserProfile userProfileM10235c = C7754c.m10235c();
        MediaEntity[] entities = null;
        String socialProfileId = userProfileM10235c != null ? userProfileM10235c.getSocialProfileId() : null;
        this.currentUserProfileId = socialProfileId;
        if (socialProfileId == null) {
            C0532k.m1028e();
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
        C19981l.m26525g(list, "<set-?>");
        this.reactionList = list;
    }

    public final void setReactionToListMap(Map<String, ArrayList<MediaEntity>> map) {
        C19981l.m26525g(map, "<set-?>");
        this.reactionToListMap = map;
    }

    public final void setTrack(MediaEntity mediaEntity) {
        this.track = mediaEntity;
    }

    public final void setTrackPlaylistItemPid(long j10) {
        this.trackPlaylistItemPid = j10;
    }

    public final EmojiKeyboard showEmojiKeyboard(AbstractC8989G fm) {
        C19981l.m26525g(fm, "fm");
        EmojiKeyboard emojiKeyboard = new EmojiKeyboard();
        emojiKeyboard.show(fm, "emojiKeyboard");
        return emojiKeyboard;
    }

    public final void updateReaction(String emoji) {
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null || !((C10503a) mediaLibraryM15114d0).isReady()) {
            return;
        }
        if (this.currentUserProfileId == null) {
            C0532k.m1028e();
        } else {
            updateReactionLocally(emoji);
            C4101g.m6221c(C9161c0.m12808a(this), new C11637d(this), null, new C11638e(emoji, null), 2);
        }
    }
}
