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
import com.apple.android.music.mediaapi.models.internals.Relationship;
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
import p346Qa.C4776b;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;
import p890u3.C23408a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 !2\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0001:\u0001\"B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\n\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\t0\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\f\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\t0\bH\u0016¢\u0006\u0004\b\f\u0010\u000bR$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R.\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR/\u0010 \u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\t0\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006#"}, m26487d2 = {"Lcom/apple/android/music/room/viewmodel/PathRoomViewModel;", "Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "Landroidx/lifecycle/H;", "Lcom/apple/android/music/common/T0;", "getLiveResult", "()Landroidx/lifecycle/H;", "load", "", "path", "Ljava/lang/String;", "getPath", "()Ljava/lang/String;", "setPath", "(Ljava/lang/String;)V", "", "pathQueryParams", "Ljava/util/Map;", "getPathQueryParams", "()Ljava/util/Map;", "setPathQueryParams", "(Ljava/util/Map;)V", "Landroidx/lifecycle/MutableLiveData;", "mSeeAllResult$delegate", "Lai/k;", "getMSeeAllResult", "()Landroidx/lifecycle/MutableLiveData;", "mSeeAllResult", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PathRoomViewModel extends BaseMediaApiRoomViewModel<MediaEntity[]> {
    public static final int $stable = 8;
    private static final String TAG = "PathRoomViewModel";

    /* JADX INFO: renamed from: mSeeAllResult$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k mSeeAllResult;
    private String path;
    private Map<String, String> pathQueryParams;

    /* JADX INFO: renamed from: com.apple.android.music.room.viewmodel.PathRoomViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14591b extends AbstractC18306a implements InterfaceC4046D {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ PathRoomViewModel f50012a;

        /* JADX WARN: Illegal instructions before constructor call */
        public C14591b(PathRoomViewModel pathRoomViewModel) {
            InterfaceC4046D.a aVar = InterfaceC4046D.a.f13735a;
            this.f50012a = pathRoomViewModel;
            super(aVar);
        }

        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = PathRoomViewModel.TAG;
            PathRoomViewModel pathRoomViewModel = this.f50012a;
            pathRoomViewModel.getPath();
            if ((th2 instanceof SocketTimeoutException) || (th2.getCause() instanceof SocketTimeoutException)) {
                pathRoomViewModel.getMSeeAllResult().postValue(new C11590T0(EnumC11592U0.FAIL_RETRY_SUGGESTED, null, th2));
                return;
            }
            if ((th2 instanceof NetworkErrorException) || (th2.getCause() instanceof NetworkErrorException) || (th2 instanceof ConnectException) || (th2.getCause() instanceof ConnectException)) {
                pathRoomViewModel.getMSeeAllResult().postValue(new C11590T0(EnumC11592U0.NETWORK_FAIL, null, th2));
            } else {
                pathRoomViewModel.getMSeeAllResult().postValue(new C11590T0(EnumC11592U0.FAIL, null, th2));
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.room.viewmodel.PathRoomViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.room.viewmodel.PathRoomViewModel$load$2", m24904f = "PathRoomViewModel.kt", m24905l = {89}, m24906m = "invokeSuspend")
    public static final class C14592c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public C19964F f50013a;

        /* JADX INFO: renamed from: b */
        public C19964F f50014b;

        /* JADX INFO: renamed from: c */
        public int f50015c;

        public C14592c(Continuation<? super C14592c> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PathRoomViewModel.this.new C14592c(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14592c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0062  */
        /* JADX WARN: Code duplicated, block: B:30:0x009d  */
        /* JADX WARN: Code duplicated, block: B:37:0x00bd  */
        /* JADX WARN: Code duplicated, block: B:39:0x00c5  */
        /* JADX WARN: Code duplicated, block: B:40:0x00ca  */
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
            MediaEntity[] data3;
            MediaEntity mediaEntity;
            Map<String, Relationship> relationships;
            Relationship relationship;
            MediaEntity[] entities;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f50015c;
            PathRoomViewModel pathRoomViewModel = PathRoomViewModel.this;
            if (i10 == 0) {
                c19964fM4050a = C2535y.m4050a(obj);
                String path = pathRoomViewModel.getPath();
                if (path != null) {
                    MediaApiQueryCmd.Builder builder = new MediaApiQueryCmd.Builder();
                    builder.withGroup(MediaApiRepository.GroupType.FROM_PATH, path);
                    MediaApiRepository companion = MediaApiRepositoryHolder.INSTANCE.getInstance();
                    MediaApiQueryCmd mediaApiQueryCmdBuild = builder.build();
                    Map<String, String> pathQueryParams = pathRoomViewModel.getPathQueryParams();
                    this.f50013a = c19964fM4050a;
                    this.f50014b = c19964fM4050a;
                    this.f50015c = 1;
                    Object groupResponse = companion.getGroupResponse(mediaApiQueryCmdBuild, pathQueryParams, this);
                    if (groupResponse == enumC18475a) {
                        return enumC18475a;
                    }
                    c19964f = c19964fM4050a;
                    t9 = groupResponse;
                    c19964f2 = c19964f;
                }
                c19960b = new C19960B();
                if (pathRoomViewModel.getPathQueryParams().containsKey("omit[resource]")) {
                    mediaApiResponse = (MediaApiResponse) c19964fM4050a.f64587a;
                    if (mediaApiResponse != null && (data = mediaApiResponse.getData()) != null) {
                        c19960b.f64583a = true;
                        pathRoomViewModel.getMSeeAllResult().postValue(new C11590T0(EnumC11592U0.SUCCESS, data, null));
                    }
                } else {
                    mediaApiResponse3 = (MediaApiResponse) c19964fM4050a.f64587a;
                    if (mediaApiResponse3 != null && (data3 = mediaApiResponse3.getData()) != null && (mediaEntity = (MediaEntity) C10075n.m14359S(data3)) != null && (relationships = mediaEntity.getRelationships()) != null && (relationship = relationships.get("contents")) != null && (entities = relationship.getEntities()) != null) {
                        c19960b.f64583a = true;
                        pathRoomViewModel.getMSeeAllResult().postValue(new C11590T0(EnumC11592U0.SUCCESS, entities, null));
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
                    String unused = PathRoomViewModel.TAG;
                    exc.getMessage();
                    pathRoomViewModel.getMSeeAllResult().postValue(new C11590T0(EnumC11592U0.FAIL, null, exc));
                }
                return Unit.f64582a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c19964f = this.f50014b;
            c19964f2 = this.f50013a;
            C8541r.m11034b(obj);
            t9 = obj;
            c19964f.f64587a = t9;
            c19964fM4050a = c19964f2;
            c19960b = new C19960B();
            if (pathRoomViewModel.getPathQueryParams().containsKey("omit[resource]")) {
                mediaApiResponse3 = (MediaApiResponse) c19964fM4050a.f64587a;
                if (mediaApiResponse3 != null) {
                    c19960b.f64583a = true;
                    pathRoomViewModel.getMSeeAllResult().postValue(new C11590T0(EnumC11592U0.SUCCESS, entities, null));
                }
            } else {
                mediaApiResponse = (MediaApiResponse) c19964fM4050a.f64587a;
                if (mediaApiResponse != null) {
                    c19960b.f64583a = true;
                    pathRoomViewModel.getMSeeAllResult().postValue(new C11590T0(EnumC11592U0.SUCCESS, data, null));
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
                String unused2 = PathRoomViewModel.TAG;
                exc2.getMessage();
                pathRoomViewModel.getMSeeAllResult().postValue(new C11590T0(EnumC11592U0.FAIL, null, exc2));
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PathRoomViewModel(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
        this.pathQueryParams = C0584G.m1154l();
        this.mSeeAllResult = C8535l.m11031b(new C4776b(9));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<C11590T0<MediaEntity[]>> getMSeeAllResult() {
        return (MutableLiveData) this.mSeeAllResult.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData mSeeAllResult_delegate$lambda$0() {
        return new MutableLiveData();
    }

    @Override // com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel
    public AbstractC9138H<C11590T0<MediaEntity[]>> getLiveResult() {
        return getMSeeAllResult();
    }

    public final String getPath() {
        return this.path;
    }

    public final Map<String, String> getPathQueryParams() {
        return this.pathQueryParams;
    }

    @Override // com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel
    public AbstractC9138H<C11590T0<MediaEntity[]>> load() {
        if (this.path == null) {
            throw new IllegalArgumentException("path MUST be set to a non-null value first before attempting to load the result!");
        }
        C14591b c14591b = new C14591b(this);
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(c14591b), null, new C14592c(null), 2);
        return getMSeeAllResult();
    }

    public final void setPath(String str) {
        this.path = str;
    }

    public final void setPathQueryParams(Map<String, String> map) {
        C19981l.m26525g(map, "<set-?>");
        this.pathQueryParams = map;
    }
}
