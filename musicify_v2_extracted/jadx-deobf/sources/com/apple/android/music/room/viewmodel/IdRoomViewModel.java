package com.apple.android.music.room.viewmodel;

import ai.C8535l;
import ai.C8541r;
import ai.InterfaceC8534k;
import android.accounts.NetworkErrorException;
import android.app.Application;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.MutableLiveData;
import bi.C10075n;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.models.internals.Title;
import com.apple.android.music.mediaapi.repository.MediaApiRepository;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19960B;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p053C9.C0584G;
import p195J3.C2535y;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4052G;
import p293O.C4157H;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;
import p890u3.C23408a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u0000 $2\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0001:\u0001%B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\n\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\t0\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\f\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\t0\bH\u0016¢\u0006\u0004\b\f\u0010\u000bR$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u0014\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013R.\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR/\u0010#\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\t0\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006&"}, m26487d2 = {"Lcom/apple/android/music/room/viewmodel/IdRoomViewModel;", "Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "Landroidx/lifecycle/H;", "Lcom/apple/android/music/common/T0;", "getLiveResult", "()Landroidx/lifecycle/H;", "load", "", "id", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "pageTitle", "getPageTitle", "setPageTitle", "", "pathQueryParams", "Ljava/util/Map;", "getPathQueryParams", "()Ljava/util/Map;", "setPathQueryParams", "(Ljava/util/Map;)V", "Landroidx/lifecycle/MutableLiveData;", "mSeeAllResult$delegate", "Lai/k;", "getMSeeAllResult", "()Landroidx/lifecycle/MutableLiveData;", "mSeeAllResult", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public class IdRoomViewModel extends BaseMediaApiRoomViewModel<MediaEntity[]> {
    public static final int $stable = 8;
    private static final String TAG = "IdRoomViewModel";
    private String id;

    /* JADX INFO: renamed from: mSeeAllResult$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k mSeeAllResult;
    private String pageTitle;
    private Map<String, String> pathQueryParams;

    /* JADX INFO: renamed from: com.apple.android.music.room.viewmodel.IdRoomViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14587b extends AbstractC18306a implements InterfaceC4046D {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ IdRoomViewModel f50007a;

        /* JADX WARN: Illegal instructions before constructor call */
        public C14587b(IdRoomViewModel idRoomViewModel) {
            InterfaceC4046D.a aVar = InterfaceC4046D.a.f13735a;
            this.f50007a = idRoomViewModel;
            super(aVar);
        }

        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = IdRoomViewModel.TAG;
            IdRoomViewModel idRoomViewModel = this.f50007a;
            idRoomViewModel.getId();
            if ((th2 instanceof SocketTimeoutException) || (th2.getCause() instanceof SocketTimeoutException)) {
                idRoomViewModel.getMSeeAllResult().postValue(new C11590T0(EnumC11592U0.FAIL_RETRY_SUGGESTED, null, th2));
                return;
            }
            if ((th2 instanceof NetworkErrorException) || (th2.getCause() instanceof NetworkErrorException) || (th2 instanceof ConnectException) || (th2.getCause() instanceof ConnectException)) {
                idRoomViewModel.getMSeeAllResult().postValue(new C11590T0(EnumC11592U0.NETWORK_FAIL, null, th2));
            } else {
                idRoomViewModel.getMSeeAllResult().postValue(new C11590T0(EnumC11592U0.FAIL, null, th2));
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.room.viewmodel.IdRoomViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.room.viewmodel.IdRoomViewModel$load$2", m24904f = "IdRoomViewModel.kt", m24905l = {102}, m24906m = "invokeSuspend")
    public static final class C14588c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public C19964F f50008a;

        /* JADX INFO: renamed from: b */
        public C19964F f50009b;

        /* JADX INFO: renamed from: c */
        public int f50010c;

        public C14588c(Continuation<? super C14588c> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return IdRoomViewModel.this.new C14588c(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14588c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0062  */
        /* JADX WARN: Code duplicated, block: B:28:0x0087  */
        /* JADX WARN: Code duplicated, block: B:42:0x00c6  */
        /* JADX WARN: Code duplicated, block: B:49:0x00e6  */
        /* JADX WARN: Code duplicated, block: B:51:0x00ee  */
        /* JADX WARN: Code duplicated, block: B:52:0x00f3  */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            C19964F c19964fM4050a;
            C19964F c19964f;
            T t9;
            C19964F c19964f2;
            C19960B c19960b;
            MediaApiResponse mediaApiResponse;
            MediaEntity[] data;
            MediaApiResponse mediaApiResponse2;
            MediaEntity[] data2;
            MediaApiResponse mediaApiResponse3;
            String stringForDisplay;
            MediaApiResponse mediaApiResponse4;
            MediaEntity[] data3;
            MediaEntity mediaEntity;
            Map<String, Relationship> relationships;
            Relationship relationship;
            MediaEntity[] entities;
            MediaEntity[] data4;
            MediaEntity mediaEntity2;
            Attributes attributes;
            Title title;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f50010c;
            IdRoomViewModel idRoomViewModel = IdRoomViewModel.this;
            if (i10 == 0) {
                c19964fM4050a = C2535y.m4050a(obj);
                String id2 = idRoomViewModel.getId();
                if (id2 != null) {
                    MediaApiQueryCmd.Builder builder = new MediaApiQueryCmd.Builder();
                    builder.withGroup(MediaApiRepository.GroupType.ROOM_ID, id2);
                    MediaApiRepository companion = MediaApiRepositoryHolder.INSTANCE.getInstance();
                    MediaApiQueryCmd mediaApiQueryCmdBuild = builder.build();
                    Map<String, String> pathQueryParams = idRoomViewModel.getPathQueryParams();
                    this.f50008a = c19964fM4050a;
                    this.f50009b = c19964fM4050a;
                    this.f50010c = 1;
                    Object groupResponse = companion.getGroupResponse(mediaApiQueryCmdBuild, pathQueryParams, this);
                    if (groupResponse == enumC18475a) {
                        return enumC18475a;
                    }
                    c19964f = c19964fM4050a;
                    t9 = groupResponse;
                    c19964f2 = c19964f;
                }
                c19960b = new C19960B();
                if (idRoomViewModel.getPathQueryParams().containsKey("omit[resource]")) {
                    mediaApiResponse = (MediaApiResponse) c19964fM4050a.f64587a;
                    if (mediaApiResponse != null && (data = mediaApiResponse.getData()) != null) {
                        c19960b.f64583a = true;
                        idRoomViewModel.getMSeeAllResult().postValue(new C11590T0(EnumC11592U0.SUCCESS, data, null));
                    }
                } else {
                    mediaApiResponse3 = (MediaApiResponse) c19964fM4050a.f64587a;
                    if (mediaApiResponse3 != null || (data4 = mediaApiResponse3.getData()) == null || (mediaEntity2 = (MediaEntity) C10075n.m14359S(data4)) == null || (attributes = mediaEntity2.getAttributes()) == null || (title = attributes.getTitle()) == null) {
                        stringForDisplay = null;
                    } else {
                        stringForDisplay = title.getStringForDisplay();
                    }
                    idRoomViewModel.setPageTitle(stringForDisplay);
                    mediaApiResponse4 = (MediaApiResponse) c19964fM4050a.f64587a;
                    if (mediaApiResponse4 != null && (data3 = mediaApiResponse4.getData()) != null && (mediaEntity = (MediaEntity) C10075n.m14359S(data3)) != null && (relationships = mediaEntity.getRelationships()) != null && (relationship = relationships.get("contents")) != null && (entities = relationship.getEntities()) != null) {
                        c19960b.f64583a = true;
                        idRoomViewModel.getMSeeAllResult().postValue(new C11590T0(EnumC11592U0.SUCCESS, entities, null));
                    }
                }
                if (!c19960b.f64583a) {
                    mediaApiResponse2 = (MediaApiResponse) c19964fM4050a.f64587a;
                    if (mediaApiResponse2 != null) {
                        data2 = mediaApiResponse2.getData();
                    } else {
                        data2 = null;
                    }
                    Exception exc = new Exception("Unable to find array of entities in the response: " + data2);
                    String unused = IdRoomViewModel.TAG;
                    exc.getMessage();
                    idRoomViewModel.getMSeeAllResult().postValue(new C11590T0(EnumC11592U0.FAIL, null, exc));
                }
                return Unit.f64582a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c19964f = this.f50009b;
            c19964f2 = this.f50008a;
            C8541r.m11034b(obj);
            t9 = obj;
            c19964f.f64587a = t9;
            c19964fM4050a = c19964f2;
            c19960b = new C19960B();
            if (idRoomViewModel.getPathQueryParams().containsKey("omit[resource]")) {
                mediaApiResponse3 = (MediaApiResponse) c19964fM4050a.f64587a;
                if (mediaApiResponse3 != null) {
                    stringForDisplay = null;
                } else {
                    stringForDisplay = null;
                }
                idRoomViewModel.setPageTitle(stringForDisplay);
                mediaApiResponse4 = (MediaApiResponse) c19964fM4050a.f64587a;
                if (mediaApiResponse4 != null) {
                    c19960b.f64583a = true;
                    idRoomViewModel.getMSeeAllResult().postValue(new C11590T0(EnumC11592U0.SUCCESS, entities, null));
                }
            } else {
                mediaApiResponse = (MediaApiResponse) c19964fM4050a.f64587a;
                if (mediaApiResponse != null) {
                    c19960b.f64583a = true;
                    idRoomViewModel.getMSeeAllResult().postValue(new C11590T0(EnumC11592U0.SUCCESS, data, null));
                }
            }
            if (!c19960b.f64583a) {
                mediaApiResponse2 = (MediaApiResponse) c19964fM4050a.f64587a;
                if (mediaApiResponse2 != null) {
                    data2 = mediaApiResponse2.getData();
                } else {
                    data2 = null;
                }
                Exception exc2 = new Exception("Unable to find array of entities in the response: " + data2);
                String unused2 = IdRoomViewModel.TAG;
                exc2.getMessage();
                idRoomViewModel.getMSeeAllResult().postValue(new C11590T0(EnumC11592U0.FAIL, null, exc2));
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IdRoomViewModel(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
        this.pathQueryParams = C0584G.m1154l();
        this.mSeeAllResult = C8535l.m11031b(new C4157H(8));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<C11590T0<MediaEntity[]>> getMSeeAllResult() {
        return (MutableLiveData) this.mSeeAllResult.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData mSeeAllResult_delegate$lambda$0() {
        return new MutableLiveData();
    }

    public final String getId() {
        return this.id;
    }

    @Override // com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel
    public AbstractC9138H<C11590T0<MediaEntity[]>> getLiveResult() {
        return getMSeeAllResult();
    }

    public final String getPageTitle() {
        return this.pageTitle;
    }

    public final Map<String, String> getPathQueryParams() {
        return this.pathQueryParams;
    }

    @Override // com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel
    public AbstractC9138H<C11590T0<MediaEntity[]>> load() {
        if (this.id == null) {
            throw new IllegalArgumentException("id MUST be set to a non-null value first before attempting to load the result!");
        }
        C14587b c14587b = new C14587b(this);
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(c14587b), null, new C14588c(null), 2);
        return getMSeeAllResult();
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setPageTitle(String str) {
        this.pageTitle = str;
    }

    public final void setPathQueryParams(Map<String, String> map) {
        C19981l.m26525g(map, "<set-?>");
        this.pathQueryParams = map;
    }
}
