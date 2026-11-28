package com.apple.android.music.profiles;

import C3.C0984b;
import K.V0;
import Nj.C1699g;
import Nj.InterfaceC1721r0;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiRepository;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5267k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/apple/android/music/profiles/AppleCuratorViewModel;", "Lcom/apple/android/music/profiles/GenericProfileViewModel;", "Lcom/apple/android/music/viewmodel/a;", "activityLevelAttributesReaderInterface", "playerLevelAttributesReaderInterface", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "<init>", "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V", "Lcom/apple/android/music/profiles/GenericProfileViewModel$a;", "requestProfileType", "", "getPageResponse", "(Lcom/apple/android/music/profiles/GenericProfileViewModel$a;)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "entity", "Lcom/apple/android/music/profiles/d0;", "createProfileHeaderData", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/profiles/d0;", "", "getPlayActivityFeatureName", "()Ljava/lang/String;", "LNj/r0;", "curatorPageRequestJob", "LNj/r0;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppleCuratorViewModel extends GenericProfileViewModel {
    public static final int $stable = 8;
    private InterfaceC1721r0 curatorPageRequestJob;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends C5267k implements p308oi.l<Artwork, Boolean> {
        @Override // p308oi.l
        public final Boolean invoke(Artwork artwork) {
            return Boolean.valueOf(((AppleCuratorViewModel) this.receiver).isHeroImageDark(artwork));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles.AppleCuratorViewModel$getPageResponse$2", f = "AppleCuratorViewModel.kt", l = {55}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f47506a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f47507b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f47508c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ AppleCuratorViewModel f47509d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, AppleCuratorViewModel appleCuratorViewModel, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f47508c = str;
            this.f47509d = appleCuratorViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f47508c, this.f47509d, continuation);
            bVar.f47507b = obj;
            return bVar;
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            Nj.G g10;
            Map<String, Relationship> relationships;
            Relationship relationship;
            MediaEntity[] entities;
            MediaEntity[] data;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f47506a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                Nj.G g11 = (Nj.G) this.f47507b;
                MediaApiQueryCmd.Builder builder = new MediaApiQueryCmd.Builder();
                builder.withGroup(MediaApiRepository.GroupType.APPLE_CURATOR_ID, this.f47508c);
                HashMap mapA = X8.r.a(p042bi.G.o(new Pair("include", Relationship.GROUPING_RELATIONSHIP_KEY)));
                MediaApiRepository companion = MediaApiRepositoryHolder.INSTANCE.getInstance();
                MediaApiQueryCmd mediaApiQueryCmdBuild = builder.build();
                this.f47507b = g11;
                this.f47506a = 1;
                Object groupResponse = companion.getGroupResponse(mediaApiQueryCmdBuild, mapA, this);
                if (groupResponse == aVar) {
                    return aVar;
                }
                g10 = g11;
                obj = groupResponse;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g10 = (Nj.G) this.f47507b;
                p020ai.r.b(obj);
            }
            MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
            MediaEntity mediaEntity = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) ? null : (MediaEntity) p042bi.n.S(data);
            MediaEntity mediaEntity2 = (mediaEntity == null || (relationships = mediaEntity.getRelationships()) == null || (relationship = relationships.get(Relationship.GROUPING_RELATIONSHIP_KEY)) == null || (entities = relationship.getEntities()) == null) ? null : (MediaEntity) p042bi.n.S(entities);
            AppleCuratorViewModel appleCuratorViewModel = this.f47509d;
            if (mediaEntity == null || mediaEntity2 == null) {
                C0984b.i(g10, new V0(3));
                appleCuratorViewModel.setUiState(new W.a(null));
            } else {
                appleCuratorViewModel.setData(mediaEntity);
                MediaEntity data2 = appleCuratorViewModel.getData();
                appleCuratorViewModel.setUrl(data2 != null ? data2.getUrl() : null);
                ArrayList arrayListF = C4009a.f47695a.f(mediaEntity2);
                d0 d0VarCreateProfileHeaderData = appleCuratorViewModel.createProfileHeaderData(mediaEntity);
                ArrayList arrayListA = C4009a.a(arrayListF);
                kotlin.jvm.internal.l.g(g10, "<this>");
                String id2 = mediaEntity.getId();
                String shortName = mediaEntity.getShortName();
                if (shortName == null) {
                    shortName = mediaEntity.getTitle();
                }
                appleCuratorViewModel.setUiState(new W.d(id2, shortName, d0VarCreateProfileHeaderData, arrayListA, mediaEntity));
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppleCuratorViewModel(com.apple.android.music.viewmodel.a activityLevelAttributesReaderInterface, com.apple.android.music.viewmodel.a playerLevelAttributesReaderInterface, LibraryViewModel libraryViewModel, com.apple.android.music.viewmodel.c notifyActivityOfChanges) {
        super(activityLevelAttributesReaderInterface, playerLevelAttributesReaderInterface, libraryViewModel, notifyActivityOfChanges);
        kotlin.jvm.internal.l.g(activityLevelAttributesReaderInterface, "activityLevelAttributesReaderInterface");
        kotlin.jvm.internal.l.g(playerLevelAttributesReaderInterface, "playerLevelAttributesReaderInterface");
        kotlin.jvm.internal.l.g(notifyActivityOfChanges, "notifyActivityOfChanges");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getPageResponse$lambda$0() {
        return "AppleCuratorViewModel: Curator ID is null";
    }

    @Override // com.apple.android.music.profiles.GenericProfileViewModel
    public d0 createProfileHeaderData(MediaEntity entity) {
        kotlin.jvm.internal.l.g(entity, "entity");
        return C4009a.b(entity, new a(1, this, AppleCuratorViewModel.class, "isHeroImageDark", "isHeroImageDark(Lcom/apple/android/music/mediaapi/models/internals/Artwork;)Z", 0));
    }

    @Override // com.apple.android.music.profiles.GenericProfileViewModel
    public void getPageResponse(GenericProfileViewModel.a requestProfileType) {
        InterfaceC1721r0 interfaceC1721r0;
        int i10 = 2;
        kotlin.jvm.internal.l.g(requestProfileType, "requestProfileType");
        String id2 = getId();
        if (id2 == null) {
            C0984b.i(this, new com.apple.android.music.collection.mediaapi.viewmodel.x(i10));
            setUiState(new W.a(null));
            return;
        }
        InterfaceC1721r0 interfaceC1721r1 = this.curatorPageRequestJob;
        if (interfaceC1721r1 != null && interfaceC1721r1.isActive() && (interfaceC1721r0 = this.curatorPageRequestJob) != null) {
            interfaceC1721r0.a(null);
        }
        p413u3.a aVarA = androidx.lifecycle.c0.a(this);
        Xj.c cVar = Nj.Y.f13596a;
        this.curatorPageRequestJob = C1699g.c(aVarA, Xj.b.f26480b.plus(getGenericProfileErrorHandler()), null, new b(id2, this, null), 2);
    }

    @Override // com.apple.android.music.profiles.GenericProfileViewModel
    public String getPlayActivityFeatureName() {
        return "apple_curator";
    }
}
