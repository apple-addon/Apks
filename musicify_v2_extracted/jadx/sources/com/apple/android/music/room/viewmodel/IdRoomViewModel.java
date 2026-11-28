package com.apple.android.music.room.viewmodel;

import J3.C1367y;
import Nj.C1699g;
import Nj.D;
import Nj.G;
import Nj.Y;
import O.H;
import android.accounts.NetworkErrorException;
import android.app.Application;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.c0;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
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
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.B;
import kotlin.jvm.internal.F;
import kotlin.jvm.internal.l;
import p020ai.k;
import p020ai.r;
import p042bi.n;
import p108ei.a;
import p108ei.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u0000 $2\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0001:\u0001%B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\n\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\t0\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\f\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\t0\bH\u0016¢\u0006\u0004\b\f\u0010\u000bR$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u0014\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013R.\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR/\u0010#\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\t0\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006&"}, d2 = {"Lcom/apple/android/music/room/viewmodel/IdRoomViewModel;", "Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "Landroidx/lifecycle/H;", "Lcom/apple/android/music/common/T0;", "getLiveResult", "()Landroidx/lifecycle/H;", "load", "", "id", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "pageTitle", "getPageTitle", "setPageTitle", "", "pathQueryParams", "Ljava/util/Map;", "getPathQueryParams", "()Ljava/util/Map;", "setPathQueryParams", "(Ljava/util/Map;)V", "Landroidx/lifecycle/MutableLiveData;", "mSeeAllResult$delegate", "Lai/k;", "getMSeeAllResult", "()Landroidx/lifecycle/MutableLiveData;", "mSeeAllResult", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class IdRoomViewModel extends BaseMediaApiRoomViewModel<MediaEntity[]> {
    public static final int $stable = 8;
    private static final String TAG = "IdRoomViewModel";
    private String id;

    /* JADX INFO: renamed from: mSeeAllResult$delegate, reason: from kotlin metadata */
    private final k mSeeAllResult;
    private String pageTitle;
    private Map<String, String> pathQueryParams;

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends a implements D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ IdRoomViewModel f48646a;

        /* JADX WARN: Illegal instructions before constructor call */
        public b(IdRoomViewModel idRoomViewModel) {
            D.a aVar = D.a.f13561a;
            this.f48646a = idRoomViewModel;
            super(aVar);
        }

        @Override // Nj.D
        public final void handleException(e eVar, Throwable th2) {
            String unused = IdRoomViewModel.TAG;
            IdRoomViewModel idRoomViewModel = this.f48646a;
            idRoomViewModel.getId();
            if ((th2 instanceof SocketTimeoutException) || (th2.getCause() instanceof SocketTimeoutException)) {
                idRoomViewModel.getMSeeAllResult().postValue(new T0(U0.FAIL_RETRY_SUGGESTED, null, th2));
                return;
            }
            if ((th2 instanceof NetworkErrorException) || (th2.getCause() instanceof NetworkErrorException) || (th2 instanceof ConnectException) || (th2.getCause() instanceof ConnectException)) {
                idRoomViewModel.getMSeeAllResult().postValue(new T0(U0.NETWORK_FAIL, null, th2));
            } else {
                idRoomViewModel.getMSeeAllResult().postValue(new T0(U0.FAIL, null, th2));
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.room.viewmodel.IdRoomViewModel$load$2", f = "IdRoomViewModel.kt", l = {102}, m = "invokeSuspend")
    public static final class c extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public F f48647a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public F f48648b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f48649c;

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return IdRoomViewModel.this.new c(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0062  */
        /* JADX WARN: Code duplicated, block: B:28:0x0087  */
        /* JADX WARN: Code duplicated, block: B:42:0x00c6  */
        /* JADX WARN: Code duplicated, block: B:49:0x00e6  */
        /* JADX WARN: Code duplicated, block: B:51:0x00ee  */
        /* JADX WARN: Code duplicated, block: B:52:0x00f3  */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            F fA;
            F f10;
            T t9;
            F f11;
            B b10;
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
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f48649c;
            IdRoomViewModel idRoomViewModel = IdRoomViewModel.this;
            if (i10 == 0) {
                fA = C1367y.a(obj);
                String id2 = idRoomViewModel.getId();
                if (id2 != null) {
                    MediaApiQueryCmd.Builder builder = new MediaApiQueryCmd.Builder();
                    builder.withGroup(MediaApiRepository.GroupType.ROOM_ID, id2);
                    MediaApiRepository companion = MediaApiRepositoryHolder.INSTANCE.getInstance();
                    MediaApiQueryCmd mediaApiQueryCmdBuild = builder.build();
                    Map<String, String> pathQueryParams = idRoomViewModel.getPathQueryParams();
                    this.f48647a = fA;
                    this.f48648b = fA;
                    this.f48649c = 1;
                    Object groupResponse = companion.getGroupResponse(mediaApiQueryCmdBuild, pathQueryParams, this);
                    if (groupResponse == aVar) {
                        return aVar;
                    }
                    f10 = fA;
                    t9 = groupResponse;
                    f11 = f10;
                }
                b10 = new B();
                if (idRoomViewModel.getPathQueryParams().containsKey("omit[resource]")) {
                    mediaApiResponse = (MediaApiResponse) fA.f62969a;
                    if (mediaApiResponse != null && (data = mediaApiResponse.getData()) != null) {
                        b10.f62965a = true;
                        idRoomViewModel.getMSeeAllResult().postValue(new T0(U0.SUCCESS, data, null));
                    }
                } else {
                    mediaApiResponse3 = (MediaApiResponse) fA.f62969a;
                    if (mediaApiResponse3 != null || (data4 = mediaApiResponse3.getData()) == null || (mediaEntity2 = (MediaEntity) n.S(data4)) == null || (attributes = mediaEntity2.getAttributes()) == null || (title = attributes.getTitle()) == null) {
                        stringForDisplay = null;
                    } else {
                        stringForDisplay = title.getStringForDisplay();
                    }
                    idRoomViewModel.setPageTitle(stringForDisplay);
                    mediaApiResponse4 = (MediaApiResponse) fA.f62969a;
                    if (mediaApiResponse4 != null && (data3 = mediaApiResponse4.getData()) != null && (mediaEntity = (MediaEntity) n.S(data3)) != null && (relationships = mediaEntity.getRelationships()) != null && (relationship = relationships.get("contents")) != null && (entities = relationship.getEntities()) != null) {
                        b10.f62965a = true;
                        idRoomViewModel.getMSeeAllResult().postValue(new T0(U0.SUCCESS, entities, null));
                    }
                }
                if (!b10.f62965a) {
                    mediaApiResponse2 = (MediaApiResponse) fA.f62969a;
                    if (mediaApiResponse2 != null) {
                        data2 = mediaApiResponse2.getData();
                    } else {
                        data2 = null;
                    }
                    Exception exc = new Exception("Unable to find array of entities in the response: " + data2);
                    String unused = IdRoomViewModel.TAG;
                    exc.getMessage();
                    idRoomViewModel.getMSeeAllResult().postValue(new T0(U0.FAIL, null, exc));
                }
                return Unit.f62964a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f10 = this.f48648b;
            f11 = this.f48647a;
            r.b(obj);
            t9 = obj;
            f10.f62969a = t9;
            fA = f11;
            b10 = new B();
            if (idRoomViewModel.getPathQueryParams().containsKey("omit[resource]")) {
                mediaApiResponse3 = (MediaApiResponse) fA.f62969a;
                if (mediaApiResponse3 != null) {
                    stringForDisplay = null;
                } else {
                    stringForDisplay = null;
                }
                idRoomViewModel.setPageTitle(stringForDisplay);
                mediaApiResponse4 = (MediaApiResponse) fA.f62969a;
                if (mediaApiResponse4 != null) {
                    b10.f62965a = true;
                    idRoomViewModel.getMSeeAllResult().postValue(new T0(U0.SUCCESS, entities, null));
                }
            } else {
                mediaApiResponse = (MediaApiResponse) fA.f62969a;
                if (mediaApiResponse != null) {
                    b10.f62965a = true;
                    idRoomViewModel.getMSeeAllResult().postValue(new T0(U0.SUCCESS, data, null));
                }
            }
            if (!b10.f62965a) {
                mediaApiResponse2 = (MediaApiResponse) fA.f62969a;
                if (mediaApiResponse2 != null) {
                    data2 = mediaApiResponse2.getData();
                } else {
                    data2 = null;
                }
                Exception exc2 = new Exception("Unable to find array of entities in the response: " + data2);
                String unused2 = IdRoomViewModel.TAG;
                exc2.getMessage();
                idRoomViewModel.getMSeeAllResult().postValue(new T0(U0.FAIL, null, exc2));
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IdRoomViewModel(Application application) {
        super(application);
        l.g(application, "application");
        this.pathQueryParams = C9.G.l();
        this.mSeeAllResult = p020ai.l.b(new H(8));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<T0<MediaEntity[]>> getMSeeAllResult() {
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
    public androidx.lifecycle.H<T0<MediaEntity[]>> getLiveResult() {
        return getMSeeAllResult();
    }

    public final String getPageTitle() {
        return this.pageTitle;
    }

    public final Map<String, String> getPathQueryParams() {
        return this.pathQueryParams;
    }

    @Override // com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel
    public androidx.lifecycle.H<T0<MediaEntity[]>> load() {
        if (this.id == null) {
            throw new IllegalArgumentException("id MUST be set to a non-null value first before attempting to load the result!");
        }
        b bVar = new b(this);
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b.plus(bVar), null, new c(null), 2);
        return getMSeeAllResult();
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setPageTitle(String str) {
        this.pageTitle = str;
    }

    public final void setPathQueryParams(Map<String, String> map) {
        l.g(map, "<set-?>");
        this.pathQueryParams = map;
    }
}
