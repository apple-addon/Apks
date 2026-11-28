package com.apple.android.music.profiles;

import ai.C8541r;
import androidx.lifecycle.C9161c0;
import bb.C9908b;
import bi.C10055G;
import bi.C10056H;
import bi.C10075n;
import bi.C10083v;
import bi.C10085x;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.mediaapi.models.Curator;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Type;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.EditorialNotes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.models.internals.Views;
import com.apple.android.music.mediaapi.repository.MediaApiRepository;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel;
import com.apple.android.music.utils.C15582q0;
import com.apple.android.music.viewmodel.InterfaceC15614a;
import com.apple.android.music.viewmodel.InterfaceC15616c;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p047C3.C0514b;
import p053C9.C0584G;
import p1000zh.AbstractC25927m;
import p129G.C1477b;
import p259M6.C3651d;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p466W8.EnumC7426c;
import p485X8.C7742r;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p890u3.C23408a;
import p993z9.C25772j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bH\u0082@¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0082@¢\u0006\u0004\b\u000f\u0010\rJ\"\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 2\u0006\u0010\u001c\u001a\u00020\u001bH\u0014¢\u0006\u0004\b\"\u0010#R\u0018\u0010%\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R \u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006*"}, m26487d2 = {"Lcom/apple/android/music/profiles/CuratorViewModel;", "Lcom/apple/android/music/profiles/GenericProfileViewModel;", "Lcom/apple/android/music/viewmodel/a;", "activityLevelAttributesReaderInterface", "playerLevelAttributesReaderInterface", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "<init>", "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V", "", "fetchAppleCuratorGrouping", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "getCuratorIDFromLibrary", "LM6/d;", "itemInfo", "", "withQueryResults", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "queryLibraryEntityMetadata", "(LM6/d;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/android/music/profiles/GenericProfileViewModel$a;", "requestProfileType", "getPageResponse", "(Lcom/apple/android/music/profiles/GenericProfileViewModel$a;)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "entity", "Lcom/apple/android/music/profiles/d0;", "createProfileHeaderData", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/profiles/d0;", "", "Lcom/apple/android/music/profiles/o0;", "extractShelves", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/List;", "LNj/r0;", "curatorPageRequestJob", "LNj/r0;", "", "params", "Ljava/util/Map;", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class CuratorViewModel extends GenericProfileViewModel {
    public static final int $stable = 8;
    private InterfaceC4124r0 curatorPageRequestJob;
    private final Map<String, String> params;

    /* JADX INFO: renamed from: com.apple.android.music.profiles.CuratorViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.profiles.CuratorViewModel", m24904f = "CuratorViewModel.kt", m24905l = {124}, m24906m = "fetchAppleCuratorGrouping")
    public static final class C14037a extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public CuratorViewModel f48853a;

        /* JADX INFO: renamed from: b */
        public String f48854b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f48855c;

        /* JADX INFO: renamed from: e */
        public int f48857e;

        public C14037a(Continuation<? super C14037a> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f48855c = obj;
            this.f48857e |= Integer.MIN_VALUE;
            return CuratorViewModel.this.fetchAppleCuratorGrouping(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles.CuratorViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C14038b extends C19980k implements InterfaceC21233l<Artwork, Boolean> {
        @Override // p803oi.InterfaceC21233l
        public final Boolean invoke(Artwork artwork) {
            return Boolean.valueOf(((CuratorViewModel) this.receiver).isHeroImageDark(artwork));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles.CuratorViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.profiles.CuratorViewModel", m24904f = "CuratorViewModel.kt", m24905l = {C13449BR.isExplanationVisible}, m24906m = "getCuratorIDFromLibrary")
    public static final class C14039c extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public CuratorViewModel f48858a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f48859b;

        /* JADX INFO: renamed from: d */
        public int f48861d;

        public C14039c(Continuation<? super C14039c> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f48859b = obj;
            this.f48861d |= Integer.MIN_VALUE;
            return CuratorViewModel.this.getCuratorIDFromLibrary(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles.CuratorViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.profiles.CuratorViewModel$getPageResponse$2", m24904f = "CuratorViewModel.kt", m24905l = {64, 98}, m24906m = "invokeSuspend")
    public static final class C14040d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public MediaApiRepository f48862a;

        /* JADX INFO: renamed from: b */
        public int f48863b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f48864c;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ GenericProfileViewModel.EnumC14055a f48866e;

        /* JADX INFO: renamed from: com.apple.android.music.profiles.CuratorViewModel$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ CuratorViewModel f48867a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ GenericProfileViewModel.EnumC14055a f48868b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ InterfaceC4052G f48869c;

            public a(CuratorViewModel curatorViewModel, GenericProfileViewModel.EnumC14055a enumC14055a, InterfaceC4052G interfaceC4052G) {
                this.f48867a = curatorViewModel;
                this.f48868b = enumC14055a;
                this.f48869c = interfaceC4052G;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
                if (mediaApiResponse != null && mediaApiResponse.isCommandCompleted()) {
                    MediaEntity[] data = mediaApiResponse.getData();
                    CuratorViewModel curatorViewModel = this.f48867a;
                    if (data != null) {
                        if (!(data.length == 0)) {
                            curatorViewModel.handleProfileRequestResponse(mediaApiResponse, this.f48868b);
                        }
                    }
                    C19981l.m26525g(this.f48869c, "<this>");
                    Object objFetchAppleCuratorGrouping = curatorViewModel.fetchAppleCuratorGrouping(continuation);
                    return objFetchAppleCuratorGrouping == EnumC18475a.COROUTINE_SUSPENDED ? objFetchAppleCuratorGrouping : Unit.f64582a;
                }
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14040d(GenericProfileViewModel.EnumC14055a enumC14055a, Continuation<? super C14040d> continuation) {
            super(2, continuation);
            this.f48866e = enumC14055a;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C14040d c14040d = CuratorViewModel.this.new C14040d(this.f48866e, continuation);
            c14040d.f48864c = obj;
            return c14040d;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14040d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0044, code lost:
        
            if (r12 == r0) goto L22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x00ed, code lost:
        
            if (r12.collect(r1, r11) == r0) goto L22;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            InterfaceC4052G interfaceC4052G;
            MediaApiRepository companion;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f48863b;
            CuratorViewModel curatorViewModel = CuratorViewModel.this;
            if (i10 != 0) {
                if (i10 == 1) {
                    companion = this.f48862a;
                    interfaceC4052G = (InterfaceC4052G) this.f48864c;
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
            interfaceC4052G = (InterfaceC4052G) this.f48864c;
            companion = MediaApiRepositoryHolder.INSTANCE.getInstance();
            if (curatorViewModel.getId() == null) {
                this.f48864c = interfaceC4052G;
                this.f48862a = companion;
                this.f48863b = 1;
                obj = curatorViewModel.getCuratorIDFromLibrary(this);
            } else {
                Curator curator = new Curator();
                curator.setId(curatorViewModel.getId());
                curator.setType(Type.CURATORS.getType());
                MediaApiQueryCmd.Builder builderWithUrlQueryParams = new MediaApiQueryCmd.Builder().forEntity(curator).withUrlQueryParams(curatorViewModel.params);
                builderWithUrlQueryParams.withSources(C1477b.m2539m(new Integer(1))).withMergeStrategy(C10075n.m14383q0(new Integer[]{new Integer(1), new Integer(2), new Integer(8)}));
                InterfaceC4864g<MediaApiResponse> interfaceC4864gQueryEntityWithFlow = companion.queryEntityWithFlow(builderWithUrlQueryParams.build());
                a aVar = new a(curatorViewModel, this.f48866e, interfaceC4052G);
                this.f48864c = null;
                this.f48862a = null;
                this.f48863b = 2;
            }
            return enumC18475a;
            String str = (String) obj;
            if (str == null) {
                Exception exc = new Exception("Unable to get Curator Id from persistentID " + curatorViewModel.getPersistentId() + " ");
                curatorViewModel.setUiState(new AbstractC14074W.a(null));
                curatorViewModel.getMGenericProfileResult().postValue(new C11590T0<>(EnumC11592U0.FAIL, null, exc));
                return Unit.f64582a;
            }
            curatorViewModel.setId(str);
            Curator curator2 = new Curator();
            curator2.setId(curatorViewModel.getId());
            curator2.setType(Type.CURATORS.getType());
            MediaApiQueryCmd.Builder builderWithUrlQueryParams2 = new MediaApiQueryCmd.Builder().forEntity(curator2).withUrlQueryParams(curatorViewModel.params);
            builderWithUrlQueryParams2.withSources(C1477b.m2539m(new Integer(1))).withMergeStrategy(C10075n.m14383q0(new Integer[]{new Integer(1), new Integer(2), new Integer(8)}));
            InterfaceC4864g<MediaApiResponse> interfaceC4864gQueryEntityWithFlow2 = companion.queryEntityWithFlow(builderWithUrlQueryParams2.build());
            a aVar2 = new a(curatorViewModel, this.f48866e, interfaceC4052G);
            this.f48864c = null;
            this.f48862a = null;
            this.f48863b = 2;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles.CuratorViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.profiles.CuratorViewModel", m24904f = "CuratorViewModel.kt", m24905l = {C13449BR.isPageHeader}, m24906m = "queryLibraryEntityMetadata")
    public static final class C14041e extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public boolean f48870a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f48871b;

        /* JADX INFO: renamed from: d */
        public int f48873d;

        public C14041e(Continuation<? super C14041e> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f48871b = obj;
            this.f48873d |= Integer.MIN_VALUE;
            return CuratorViewModel.this.queryLibraryEntityMetadata(null, false, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CuratorViewModel(InterfaceC15614a activityLevelAttributesReaderInterface, InterfaceC15614a playerLevelAttributesReaderInterface, LibraryViewModel libraryViewModel, InterfaceC15616c notifyActivityOfChanges) {
        super(activityLevelAttributesReaderInterface, playerLevelAttributesReaderInterface, libraryViewModel, notifyActivityOfChanges);
        C19981l.m26525g(activityLevelAttributesReaderInterface, "activityLevelAttributesReaderInterface");
        C19981l.m26525g(playerLevelAttributesReaderInterface, "playerLevelAttributesReaderInterface");
        C19981l.m26525g(notifyActivityOfChanges, "notifyActivityOfChanges");
        this.params = C10056H.m14325t(new Pair(SocialProfileRoomViewModel.QUERY_PARAM_EXTEND, "editorialArtwork"), new Pair("include", "playlists"), new Pair("relate[playlists]", "curator"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object fetchAppleCuratorGrouping(Continuation<? super Unit> continuation) {
        C14037a c14037a;
        CuratorViewModel curatorViewModel;
        String str;
        Map<String, Relationship> relationships;
        Relationship relationship;
        MediaEntity[] entities;
        MediaEntity[] data;
        if (continuation instanceof C14037a) {
            c14037a = (C14037a) continuation;
            int i10 = c14037a.f48857e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c14037a.f48857e = i10 - Integer.MIN_VALUE;
            } else {
                c14037a = new C14037a(continuation);
            }
        } else {
            c14037a = new C14037a(continuation);
        }
        Object obj = c14037a.f48855c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c14037a.f48857e;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            String id2 = getId();
            if (id2 == null) {
                setUiState(new AbstractC14074W.a(null));
                getMGenericProfileResult().postValue(new C11590T0<>(EnumC11592U0.FAIL, null, null));
                return Unit.f64582a;
            }
            MediaApiQueryCmd.Builder builderWithGroup = new MediaApiQueryCmd.Builder().withGroup(MediaApiRepository.GroupType.APPLE_CURATOR_ID, id2);
            HashMap mapM10230a = C7742r.m10230a(C10055G.m14318o(new Pair("include", Relationship.GROUPING_RELATIONSHIP_KEY)));
            MediaApiRepository companion = MediaApiRepositoryHolder.INSTANCE.getInstance();
            MediaApiQueryCmd mediaApiQueryCmdBuild = builderWithGroup.build();
            c14037a.f48853a = this;
            c14037a.f48854b = id2;
            c14037a.f48857e = 1;
            Object groupResponse = companion.getGroupResponse(mediaApiQueryCmdBuild, mapM10230a, c14037a);
            if (groupResponse == enumC18475a) {
                return enumC18475a;
            }
            curatorViewModel = this;
            str = id2;
            obj = groupResponse;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = c14037a.f48854b;
            CuratorViewModel curatorViewModel2 = c14037a.f48853a;
            C8541r.m11034b(obj);
            curatorViewModel = curatorViewModel2;
        }
        MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
        MediaEntity mediaEntity = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) ? null : (MediaEntity) C10075n.m14359S(data);
        MediaEntity mediaEntity2 = (mediaEntity == null || (relationships = mediaEntity.getRelationships()) == null || (relationship = relationships.get(Relationship.GROUPING_RELATIONSHIP_KEY)) == null || (entities = relationship.getEntities()) == null) ? null : (MediaEntity) C10075n.m14359S(entities);
        if (mediaEntity == null || mediaEntity2 == null) {
            C0514b.m950i(curatorViewModel, new C9908b(str, 2));
            curatorViewModel.setUiState(new AbstractC14074W.a(null));
        } else {
            curatorViewModel.setData(mediaEntity);
            MediaEntity data2 = curatorViewModel.getData();
            curatorViewModel.setUrl(data2 != null ? data2.getUrl() : null);
            ArrayList arrayListM17628f = C14078a.f48983a.m17628f(mediaEntity2);
            C14085d0 c14085d0M17624b = C14078a.m17624b(mediaEntity, new C14038b(1, curatorViewModel, CuratorViewModel.class, "isHeroImageDark", "isHeroImageDark(Lcom/apple/android/music/mediaapi/models/internals/Artwork;)Z", 0));
            ArrayList arrayListM17623a = C14078a.m17623a(arrayListM17628f);
            String id3 = mediaEntity.getId();
            String shortName = mediaEntity.getShortName();
            if (shortName == null) {
                shortName = mediaEntity.getTitle();
            }
            MediaEntity mediaEntity3 = mediaEntity;
            curatorViewModel.setUiState(new AbstractC14074W.d(id3, shortName, c14085d0M17624b, arrayListM17623a, mediaEntity3));
            curatorViewModel.getMGenericProfileResult().postValue(new C11590T0<>(EnumC11592U0.SUCCESS, mediaEntity3, null));
        }
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String fetchAppleCuratorGrouping$lambda$3(String str) {
        return C0001b.m5e("CuratorViewModel fallback: Failed to get curator or grouping data for id=", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:44:0x009d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getCuratorIDFromLibrary(Continuation<? super String> continuation) {
        C14039c c14039c;
        ArrayList arrayListM1163u;
        C3651d c3651d;
        boolean z10;
        MediaEntity[] data;
        MediaEntity mediaEntity;
        if (continuation instanceof C14039c) {
            c14039c = (C14039c) continuation;
            int i10 = c14039c.f48861d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c14039c.f48861d = i10 - Integer.MIN_VALUE;
            } else {
                c14039c = new C14039c(continuation);
            }
        } else {
            c14039c = new C14039c(continuation);
        }
        Object objQueryLibraryEntityMetadata = c14039c.f48859b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c14039c.f48861d;
        String id2 = null;
        if (i11 == 0) {
            C8541r.m11034b(objQueryLibraryEntityMetadata);
            Long persistentId = getPersistentId();
            if (persistentId != null) {
                if (persistentId.longValue() <= 0) {
                    persistentId = null;
                }
                if (persistentId != null) {
                    long jLongValue = persistentId.longValue();
                    Curator curator = new Curator();
                    curator.setType(Type.CURATORS.getType());
                    curator.setPersistentId(jLongValue);
                    MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                    if ((mediaLibraryM15114d0 != null ? ((C10503a) mediaLibraryM15114d0).mo15094r() : false) && (arrayListM1163u = C0584G.m1163u(curator)) != null && (c3651d = (C3651d) C10083v.m14448d0(arrayListM1163u)) != null) {
                        c14039c.f48858a = this;
                        c14039c.f48861d = 1;
                        objQueryLibraryEntityMetadata = queryLibraryEntityMetadata(c3651d, false, c14039c);
                        if (objQueryLibraryEntityMetadata == enumC18475a) {
                            return enumC18475a;
                        }
                    }
                }
            }
            return null;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this = c14039c.f48858a;
        C8541r.m11034b(objQueryLibraryEntityMetadata);
        MediaApiResponse mediaApiResponse = (MediaApiResponse) objQueryLibraryEntityMetadata;
        MediaEntity[] data2 = mediaApiResponse != null ? mediaApiResponse.getData() : null;
        if (data2 != null) {
            z10 = data2.length == 0;
        }
        if (z10) {
            C19981l.m26525g(this, "<this>");
            return null;
        }
        if (mediaApiResponse != null && (data = mediaApiResponse.getData()) != null && (mediaEntity = (MediaEntity) C10075n.m14359S(data)) != null) {
            id2 = mediaEntity.getId();
        }
        C19981l.m26525g(this, "<this>");
        return id2;
    }

    private static final String getCuratorIDFromLibrary$lambda$5(CuratorViewModel curatorViewModel) {
        return "getCuratorID() from persistentId " + curatorViewModel.getPersistentId();
    }

    private static final String getCuratorIDFromLibrary$lambda$9() {
        return "getCuratorId() ERROR MediaLibrary could not find the correct id";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object queryLibraryEntityMetadata(C3651d c3651d, boolean z10, Continuation<? super MediaApiResponse> continuation) {
        C14041e c14041e;
        if (continuation instanceof C14041e) {
            c14041e = (C14041e) continuation;
            int i10 = c14041e.f48873d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c14041e.f48873d = i10 - Integer.MIN_VALUE;
            } else {
                c14041e = new C14041e(continuation);
            }
        } else {
            c14041e = new C14041e(continuation);
        }
        Object objM32194b = c14041e.f48871b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c14041e.f48873d;
        if (i11 == 0) {
            C8541r.m11034b(objM32194b);
            MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
            if (mediaLibraryM15114d0 == null) {
                return null;
            }
            AbstractC25927m<AbstractC10525l> abstractC25927mMo15063C = ((C10503a) mediaLibraryM15114d0).mo15063C(c3651d, null);
            c14041e.f48870a = z10;
            c14041e.f48873d = 1;
            objM32194b = C25772j.m32194b(abstractC25927mMo15063C, c14041e);
            if (objM32194b == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z10 = c14041e.f48870a;
            C8541r.m11034b(objM32194b);
        }
        C19981l.m26524f(objM32194b, "toSuspendable(...)");
        return C0584G.m1158p((AbstractC10525l) objM32194b, z10, null, 4);
    }

    private static final String queryLibraryEntityMetadata$lambda$10(C3651d c3651d) {
        return "queryLibraryEntityMetadata() itemInfo: " + c3651d;
    }

    @Override // com.apple.android.music.profiles.GenericProfileViewModel
    public C14085d0 createProfileHeaderData(MediaEntity entity) {
        EditorialNotes editorialNotes;
        C19981l.m26525g(entity, "entity");
        Artwork editorialArtwork$default = MediaEntity.getEditorialArtwork$default(entity, Artwork.EditorialFlavor.SUBSCRIPTION_COVER, false, 2, null);
        String url = editorialArtwork$default != null ? editorialArtwork$default.getUrl() : null;
        boolean z10 = !(url == null || url.length() == 0);
        String id2 = entity.getId();
        Attributes attributes = entity.getAttributes();
        String name = attributes != null ? attributes.getName() : null;
        Attributes attributes2 = entity.getAttributes();
        return new C14085d0(id2, name, (attributes2 == null || (editorialNotes = attributes2.getEditorialNotes()) == null) ? null : editorialNotes.getStandard(), url, editorialArtwork$default != null ? editorialArtwork$default.getBgColor() : null, z10, MediaEntity.getEditorialArtworkImageUrl$default(entity, Artwork.EditorialFlavor.BRAND_LOGO, false, 2, null), isHeroImageDark(editorialArtwork$default));
    }

    @Override // com.apple.android.music.profiles.GenericProfileViewModel
    public List<C14107o0> extractShelves(MediaEntity entity) {
        Iterable<String> iterableM14426M0;
        Set<String> setKeySet;
        MediaEntity[] entities;
        Views views;
        String[] order;
        C19981l.m26525g(entity, "entity");
        Meta meta = entity.getMeta();
        if (meta == null || (views = meta.getViews()) == null || (order = views.getOrder()) == null) {
            Map<String, Relationship> relationships = entity.getRelationships();
            iterableM14426M0 = (relationships == null || (setKeySet = relationships.keySet()) == null) ? C10085x.f36819a : C10083v.m14426M0(setKeySet);
        } else {
            iterableM14426M0 = C10075n.m14379m0(order);
        }
        ArrayList arrayList = new ArrayList();
        for (String str : iterableM14426M0) {
            Map<String, Relationship> relationships2 = entity.getRelationships();
            Object c14107o0 = null;
            Relationship relationship = relationships2 != null ? relationships2.get(str) : null;
            List listM14379m0 = (relationship == null || (entities = relationship.getEntities()) == null) ? null : C10075n.m14379m0(entities);
            List list = listM14379m0;
            if (list != null && !list.isEmpty()) {
                String title = relationship.getTitle();
                EnumC7426c enumC7426c = C19981l.m26521c(str, BaseProfileEpoxyController.RL_LATEST_RELEASES) ? EnumC7426c.f25134a : EnumC7426c.f25137b;
                int i10 = C19981l.m26521c(str, BaseProfileEpoxyController.RL_LATEST_RELEASES) ? 3 : 2;
                Attributes attributes = relationship.getAttributes();
                c14107o0 = new C14107o0(str, title, listM14379m0, enumC7426c, i10, relationship.getNext(), C15582q0.m19466a(relationship), C19981l.m26521c(attributes != null ? attributes.getDisplayStyle() : null, EditorialElement.DisplayStyle.EXPANDED), 13984);
            }
            if (c14107o0 != null) {
                arrayList.add(c14107o0);
            }
        }
        return arrayList;
    }

    @Override // com.apple.android.music.profiles.GenericProfileViewModel
    public void getPageResponse(GenericProfileViewModel.EnumC14055a requestProfileType) {
        C19981l.m26525g(requestProfileType, "requestProfileType");
        InterfaceC4124r0 interfaceC4124r0 = this.curatorPageRequestJob;
        if (interfaceC4124r0 != null && interfaceC4124r0.isActive()) {
            interfaceC4124r0.mo6132a(null);
        }
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        this.curatorPageRequestJob = C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(getGenericProfileErrorHandler()), null, new C14040d(requestProfileType, null), 2);
    }
}
