package com.apple.android.music.profiles;

import ai.C8541r;
import androidx.lifecycle.C9161c0;
import bi.C10055G;
import bi.C10075n;
import com.apple.android.music.collection.mediaapi.viewmodel.C11170x;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiRepository;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd;
import com.apple.android.music.viewmodel.InterfaceC15614a;
import com.apple.android.music.viewmodel.InterfaceC15616c;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p047C3.C0514b;
import p212K.C2983V0;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p485X8.C7742r;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p890u3.C23408a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m26487d2 = {"Lcom/apple/android/music/profiles/AppleCuratorViewModel;", "Lcom/apple/android/music/profiles/GenericProfileViewModel;", "Lcom/apple/android/music/viewmodel/a;", "activityLevelAttributesReaderInterface", "playerLevelAttributesReaderInterface", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "<init>", "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V", "Lcom/apple/android/music/profiles/GenericProfileViewModel$a;", "requestProfileType", "", "getPageResponse", "(Lcom/apple/android/music/profiles/GenericProfileViewModel$a;)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "entity", "Lcom/apple/android/music/profiles/d0;", "createProfileHeaderData", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/profiles/d0;", "", "getPlayActivityFeatureName", "()Ljava/lang/String;", "LNj/r0;", "curatorPageRequestJob", "LNj/r0;", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AppleCuratorViewModel extends GenericProfileViewModel {
    public static final int $stable = 8;
    private InterfaceC4124r0 curatorPageRequestJob;

    /* JADX INFO: renamed from: com.apple.android.music.profiles.AppleCuratorViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C14006a extends C19980k implements InterfaceC21233l<Artwork, Boolean> {
        @Override // p803oi.InterfaceC21233l
        public final Boolean invoke(Artwork artwork) {
            return Boolean.valueOf(((AppleCuratorViewModel) this.receiver).isHeroImageDark(artwork));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles.AppleCuratorViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.profiles.AppleCuratorViewModel$getPageResponse$2", m24904f = "AppleCuratorViewModel.kt", m24905l = {55}, m24906m = "invokeSuspend")
    public static final class C14007b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f48793a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f48794b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f48795c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ AppleCuratorViewModel f48796d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14007b(String str, AppleCuratorViewModel appleCuratorViewModel, Continuation<? super C14007b> continuation) {
            super(2, continuation);
            this.f48795c = str;
            this.f48796d = appleCuratorViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C14007b c14007b = new C14007b(this.f48795c, this.f48796d, continuation);
            c14007b.f48794b = obj;
            return c14007b;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14007b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            InterfaceC4052G interfaceC4052G;
            Map<String, Relationship> relationships;
            Relationship relationship;
            MediaEntity[] entities;
            MediaEntity[] data;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f48793a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4052G interfaceC4052G2 = (InterfaceC4052G) this.f48794b;
                MediaApiQueryCmd.Builder builder = new MediaApiQueryCmd.Builder();
                builder.withGroup(MediaApiRepository.GroupType.APPLE_CURATOR_ID, this.f48795c);
                HashMap mapM10230a = C7742r.m10230a(C10055G.m14318o(new Pair("include", Relationship.GROUPING_RELATIONSHIP_KEY)));
                MediaApiRepository companion = MediaApiRepositoryHolder.INSTANCE.getInstance();
                MediaApiQueryCmd mediaApiQueryCmdBuild = builder.build();
                this.f48794b = interfaceC4052G2;
                this.f48793a = 1;
                Object groupResponse = companion.getGroupResponse(mediaApiQueryCmdBuild, mapM10230a, this);
                if (groupResponse == enumC18475a) {
                    return enumC18475a;
                }
                interfaceC4052G = interfaceC4052G2;
                obj = groupResponse;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC4052G = (InterfaceC4052G) this.f48794b;
                C8541r.m11034b(obj);
            }
            MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
            MediaEntity mediaEntity = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) ? null : (MediaEntity) C10075n.m14359S(data);
            MediaEntity mediaEntity2 = (mediaEntity == null || (relationships = mediaEntity.getRelationships()) == null || (relationship = relationships.get(Relationship.GROUPING_RELATIONSHIP_KEY)) == null || (entities = relationship.getEntities()) == null) ? null : (MediaEntity) C10075n.m14359S(entities);
            AppleCuratorViewModel appleCuratorViewModel = this.f48796d;
            if (mediaEntity == null || mediaEntity2 == null) {
                C0514b.m950i(interfaceC4052G, new C2983V0(3));
                appleCuratorViewModel.setUiState(new AbstractC14074W.a(null));
            } else {
                appleCuratorViewModel.setData(mediaEntity);
                MediaEntity data2 = appleCuratorViewModel.getData();
                appleCuratorViewModel.setUrl(data2 != null ? data2.getUrl() : null);
                ArrayList arrayListM17628f = C14078a.f48983a.m17628f(mediaEntity2);
                C14085d0 c14085d0CreateProfileHeaderData = appleCuratorViewModel.createProfileHeaderData(mediaEntity);
                ArrayList arrayListM17623a = C14078a.m17623a(arrayListM17628f);
                C19981l.m26525g(interfaceC4052G, "<this>");
                String id2 = mediaEntity.getId();
                String shortName = mediaEntity.getShortName();
                if (shortName == null) {
                    shortName = mediaEntity.getTitle();
                }
                appleCuratorViewModel.setUiState(new AbstractC14074W.d(id2, shortName, c14085d0CreateProfileHeaderData, arrayListM17623a, mediaEntity));
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppleCuratorViewModel(InterfaceC15614a activityLevelAttributesReaderInterface, InterfaceC15614a playerLevelAttributesReaderInterface, LibraryViewModel libraryViewModel, InterfaceC15616c notifyActivityOfChanges) {
        super(activityLevelAttributesReaderInterface, playerLevelAttributesReaderInterface, libraryViewModel, notifyActivityOfChanges);
        C19981l.m26525g(activityLevelAttributesReaderInterface, "activityLevelAttributesReaderInterface");
        C19981l.m26525g(playerLevelAttributesReaderInterface, "playerLevelAttributesReaderInterface");
        C19981l.m26525g(notifyActivityOfChanges, "notifyActivityOfChanges");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getPageResponse$lambda$0() {
        return "AppleCuratorViewModel: Curator ID is null";
    }

    @Override // com.apple.android.music.profiles.GenericProfileViewModel
    public C14085d0 createProfileHeaderData(MediaEntity entity) {
        C19981l.m26525g(entity, "entity");
        return C14078a.m17624b(entity, new C14006a(1, this, AppleCuratorViewModel.class, "isHeroImageDark", "isHeroImageDark(Lcom/apple/android/music/mediaapi/models/internals/Artwork;)Z", 0));
    }

    @Override // com.apple.android.music.profiles.GenericProfileViewModel
    public void getPageResponse(GenericProfileViewModel.EnumC14055a requestProfileType) {
        InterfaceC4124r0 interfaceC4124r0;
        int i10 = 2;
        C19981l.m26525g(requestProfileType, "requestProfileType");
        String id2 = getId();
        if (id2 == null) {
            C0514b.m950i(this, new C11170x(i10));
            setUiState(new AbstractC14074W.a(null));
            return;
        }
        InterfaceC4124r0 interfaceC4124r1 = this.curatorPageRequestJob;
        if (interfaceC4124r1 != null && interfaceC4124r1.isActive() && (interfaceC4124r0 = this.curatorPageRequestJob) != null) {
            interfaceC4124r0.mo6132a(null);
        }
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        this.curatorPageRequestJob = C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(getGenericProfileErrorHandler()), null, new C14007b(id2, this, null), 2);
    }

    @Override // com.apple.android.music.profiles.GenericProfileViewModel
    public String getPlayActivityFeatureName() {
        return "apple_curator";
    }
}
