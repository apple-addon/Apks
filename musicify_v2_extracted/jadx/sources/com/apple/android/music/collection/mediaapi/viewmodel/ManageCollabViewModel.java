package com.apple.android.music.collection.mediaapi.viewmodel;

import I6.P;
import Nj.C1699g;
import Nj.D;
import Nj.G;
import Nj.InterfaceC1721r0;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.H;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.c0;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.C3368b;
import com.apple.android.music.common.D0;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.model.Playlist;
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.utils.P0;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p455w9.InterfaceC6589a;
import p455w9.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 \u0092\u00012\u00020\u0001:\u0002\u0093\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\u0010J\r\u0010\u0014\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0010J\u0015\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\b¢\u0006\u0004\b\u0019\u0010\u0010J\u001d\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u000b¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\b¢\u0006\u0004\b\u001e\u0010\u0010J\u0015\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u000b¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\b¢\u0006\u0004\b#\u0010\u0010J\r\u0010$\u001a\u00020\u000b¢\u0006\u0004\b$\u0010\u0012J\u0017\u0010$\u001a\u00020\u000b2\b\u0010%\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b$\u0010&J\u0017\u0010)\u001a\u00020\b2\b\u0010(\u001a\u0004\u0018\u00010'¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\bH\u0014¢\u0006\u0004\b+\u0010\u0010J-\u00103\u001a\u0002022\u0006\u0010-\u001a\u00020,2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.2\n\b\u0002\u00101\u001a\u0004\u0018\u000100¢\u0006\u0004\b3\u00104J)\u00106\u001a\u0002022\u0006\u0010-\u001a\u00020,2\b\u00105\u001a\u0004\u0018\u00010\u00152\b\u0010/\u001a\u0004\u0018\u00010.¢\u0006\u0004\b6\u00107J\u0015\u00109\u001a\u00020\b2\u0006\u00108\u001a\u000200¢\u0006\u0004\b9\u0010:J\u0015\u0010=\u001a\u00020\b2\u0006\u0010<\u001a\u00020;¢\u0006\u0004\b=\u0010>J\u0010\u0010?\u001a\u00020\bH\u0082@¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\bH\u0002¢\u0006\u0004\bA\u0010\u0010J'\u0010E\u001a\u00020\b\"\u0004\b\u0000\u0010B*\b\u0012\u0004\u0012\u00028\u00000C2\u0006\u0010D\u001a\u00028\u0000H\u0002¢\u0006\u0004\bE\u0010FJ'\u0010G\u001a\u00020\b\"\u0004\b\u0000\u0010B*\b\u0012\u0004\u0012\u00028\u00000C2\u0006\u0010D\u001a\u00028\u0000H\u0002¢\u0006\u0004\bG\u0010FR\u001e\u0010I\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010L\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR$\u0010N\u001a\u0004\u0018\u00010'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010*R\"\u0010S\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bS\u0010\u0012\"\u0004\bU\u0010\u000eR\"\u0010W\u001a\u00020V8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R(\u0010]\u001a\b\u0012\u0004\u0012\u0002000C8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR(\u0010d\u001a\b\u0012\u0004\u0012\u00020c0C8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bd\u0010^\u001a\u0004\be\u0010`\"\u0004\bf\u0010bR(\u0010h\u001a\b\u0012\u0004\u0012\u00020g0C8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bh\u0010^\u001a\u0004\bi\u0010`\"\u0004\bj\u0010bR(\u0010l\u001a\b\u0012\u0004\u0012\u00020k0C8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bl\u0010^\u001a\u0004\bm\u0010`\"\u0004\bn\u0010bR(\u0010o\u001a\b\u0012\u0004\u0012\u0002000C8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bo\u0010^\u001a\u0004\bp\u0010`\"\u0004\bq\u0010bR(\u0010r\u001a\b\u0012\u0004\u0012\u00020.0C8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\br\u0010^\u001a\u0004\bs\u0010`\"\u0004\bt\u0010bR(\u0010v\u001a\b\u0012\u0004\u0012\u00020u0C8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bv\u0010^\u001a\u0004\bw\u0010`\"\u0004\bx\u0010bR.\u0010y\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0H0C8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\by\u0010^\u001a\u0004\bz\u0010`\"\u0004\b{\u0010bR%\u0010|\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007f\"\u0005\b\u0080\u0001\u0010\nR\u001b\u0010\u0081\u0001\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0018\u0010\u0084\u0001\u001a\u00030\u0083\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R<\u0010\u0088\u0001\u001a\u0016\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000b0\u0087\u00010\u0086\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u0088\u0001\u0010J\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001\"\u0006\b\u008b\u0001\u0010\u008c\u0001R\u001b\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R,\u0010\u008f\u0001\u001a\b\u0012\u0004\u0012\u00020'0C8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u008f\u0001\u0010^\u001a\u0005\b\u0090\u0001\u0010`\"\u0005\b\u0091\u0001\u0010b¨\u0006\u0094\u0001"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "Landroid/os/Bundle;", "arguments", "", "parseArguments", "(Landroid/os/Bundle;)V", "", "includePending", "queryPlaylistCollaborators", "(Z)V", "getCollaboratorsListReadOnly", "()V", "isHost", "()Z", "endCollaboration", "leaveCollaboration", "", "socialProfileId", "removeCollaborator", "(Ljava/lang/String;)V", "showQRCode", "socialProfileid", "approve", "actOnCollabRequest", "(Ljava/lang/String;Z)V", "showShareLink", "newVal", "LNj/r0;", "changeInvitationType", "(Z)LNj/r0;", "resetCollabLinkAndShowShareLink", "isSelfProfile", "id", "(Ljava/lang/String;)Z", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "it", "actOnProfileButtonClick", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "onCleared", "Landroid/content/Context;", "context", "", "modelId", "", "position", "Lcom/apple/android/music/commerce/fragments/b$c;", "getRemoveCollabDialogBuilder", "(Landroid/content/Context;Ljava/lang/Long;Ljava/lang/Integer;)Lcom/apple/android/music/commerce/fragments/b$c;", "collaboratorId", "getLeaveCollabDialogBuilder", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Long;)Lcom/apple/android/music/commerce/fragments/b$c;", "event", "postCollabEvent", "(I)V", "Lcom/apple/android/music/mediaapi/models/SocialProfile;", "collaborator", "onCollaboratorSelected", "(Lcom/apple/android/music/mediaapi/models/SocialProfile;)V", "resetCollabInviteURL", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startListeningCloudServiceEvents", "T", "Landroidx/lifecycle/H;", "value", "post", "(Landroidx/lifecycle/H;Ljava/lang/Object;)V", "set", "", "collabList", "Ljava/util/List;", "LAh/b;", "entityChangeDisposable", "LAh/b;", "collaboratorItem", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getCollaboratorItem", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "setCollaboratorItem", "isCollaboratorDetailPage", "Z", "setCollaboratorDetailPage", "Lcom/apple/android/music/model/Playlist;", "playlistCollectionItemView", "Lcom/apple/android/music/model/Playlist;", "getPlaylistCollectionItemView", "()Lcom/apple/android/music/model/Playlist;", "setPlaylistCollectionItemView", "(Lcom/apple/android/music/model/Playlist;)V", "collabActionsLiveData", "Landroidx/lifecycle/H;", "getCollabActionsLiveData", "()Landroidx/lifecycle/H;", "setCollabActionsLiveData", "(Landroidx/lifecycle/H;)V", "Lr9/d;", "endCollabLiveData", "getEndCollabLiveData", "setEndCollabLiveData", "Lr9/g;", "leaveCollabLiveData", "getLeaveCollabLiveData", "setLeaveCollabLiveData", "Lr9/h;", "removeCollabLiveData", "getRemoveCollabLiveData", "setRemoveCollabLiveData", "swipeProceedUIRefreshLiveData", "getSwipeProceedUIRefreshLiveData", "setSwipeProceedUIRefreshLiveData", "swipeCancelUIRefreshLiveData", "getSwipeCancelUIRefreshLiveData", "setSwipeCancelUIRefreshLiveData", "Lr9/c;", "manageCollabLiveData", "getManageCollabLiveData", "setManageCollabLiveData", "collaboratorsListLiveData", "getCollaboratorsListLiveData", "setCollaboratorsListLiveData", "resultBundle", "Landroid/os/Bundle;", "getResultBundle", "()Landroid/os/Bundle;", "setResultBundle", "collaborationInviteExpiryInMilliSec", "Ljava/lang/Long;", "Lq9/l;", "collaborationImpl", "Lq9/l;", "", "Lkotlin/Pair;", "actOnRequestList", "getActOnRequestList", "()Ljava/util/List;", "setActOnRequestList", "(Ljava/util/List;)V", "currentUserProfileId", "Ljava/lang/String;", "collaboratorSelectedLiveData", "getCollaboratorSelectedLiveData", "setCollaboratorSelectedLiveData", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ManageCollabViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    public static final int COLLAB_ERROR_MAX_COLLABORATOR = 12;
    public static final int REFRESH_DATA = 8;
    public static final int REFRESH_UI = 7;
    public static final int SHOW_END_COLLAB_DIALOG = 6;
    public static final int SHOW_LEAVE_COLLAB_DIALOG = 4;
    public static final int SHOW_LOADER = 1;
    public static final int SHOW_OFFLINE_DIALOG = 11;
    public static final int SHOW_QRCODE = 9;
    public static final int SHOW_REMOVE_COLLAB_DIALOG = 5;
    public static final int SHOW_SHARELINK = 10;
    private static final String TAG = "ManageCollabViewModel";
    private List<Pair<String, Boolean>> actOnRequestList;
    private H<Integer> collabActionsLiveData;
    private List<? extends MediaEntity> collabList;
    private final p339q9.l collaborationImpl;
    private Long collaborationInviteExpiryInMilliSec;
    private MediaEntity collaboratorItem;
    private H<MediaEntity> collaboratorSelectedLiveData;
    private H<List<MediaEntity>> collaboratorsListLiveData;
    private String currentUserProfileId;
    private H<p359r9.d> endCollabLiveData;
    private Ah.b entityChangeDisposable;
    private boolean isCollaboratorDetailPage;
    private H<p359r9.g> leaveCollabLiveData;
    private H<p359r9.c> manageCollabLiveData;
    public Playlist playlistCollectionItemView;
    private H<p359r9.h> removeCollabLiveData;
    private Bundle resultBundle;
    private H<Long> swipeCancelUIRefreshLiveData;
    private H<Integer> swipeProceedUIRefreshLiveData;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$actOnCollabRequest$1", f = "ManageCollabViewModel.kt", l = {BR.includedLayoutMargins}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39407a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Pair<String, Boolean>[] f39409c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Pair<String, Boolean>[] pairArr, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f39409c = pairArr;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ManageCollabViewModel.this.new b(this.f39409c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f39407a;
            ManageCollabViewModel manageCollabViewModel = ManageCollabViewModel.this;
            if (i10 == 0) {
                p020ai.r.b(obj);
                p339q9.l lVar = manageCollabViewModel.collaborationImpl;
                long persistentId = manageCollabViewModel.getPlaylistCollectionItemView().getPersistentId();
                this.f39407a = 1;
                obj = lVar.a(persistentId, this.f39409c, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            p359r9.a aVar2 = (p359r9.a) obj;
            String unused = ManageCollabViewModel.TAG;
            Objects.toString(aVar2);
            if (aVar2.f74872a == null) {
                String unused2 = ManageCollabViewModel.TAG;
                manageCollabViewModel.set(manageCollabViewModel.getCollabActionsLiveData(), new Integer(8));
                manageCollabViewModel.set(manageCollabViewModel.getCollabActionsLiveData(), new Integer(7));
            } else {
                String unused3 = ManageCollabViewModel.TAG;
                Error error = aVar2.f74872a;
                Objects.toString(error);
                if (kotlin.jvm.internal.l.c(error.getCode(), "COLLABORATION_MAX_ACTIVE_COLLABORATORS")) {
                    manageCollabViewModel.set(manageCollabViewModel.getCollabActionsLiveData(), new Integer(12));
                }
                manageCollabViewModel.set(manageCollabViewModel.getCollabActionsLiveData(), new Integer(8));
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends p108ei.a implements D {
        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = ManageCollabViewModel.TAG;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$actOnProfileButtonClick$2", f = "ManageCollabViewModel.kt", l = {BR.maskCornerRadiusBottom, BR.maskShapeAppearanceOverlayResource, BR.menuAction}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39410a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f39411b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ ManageCollabViewModel f39412c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(MediaEntity mediaEntity, ManageCollabViewModel manageCollabViewModel, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f39411b = mediaEntity;
            this.f39412c = manageCollabViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f39411b, this.f39412c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x005f, code lost:
        
            if (r8 == r0) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x00b3, code lost:
        
            if (r8 == r0) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x00df, code lost:
        
            if (r8 == r0) goto L37;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) throws java.lang.Exception {
            /*
                Method dump skipped, instruction units count: 262
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$changeInvitationType$changeInvitationTypeJob$1", f = "ManageCollabViewModel.kt", l = {219}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39413a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f39415c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(boolean z10, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f39415c = z10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ManageCollabViewModel.this.new e(this.f39415c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f39413a;
            ManageCollabViewModel manageCollabViewModel = ManageCollabViewModel.this;
            boolean z10 = this.f39415c;
            if (i10 == 0) {
                p020ai.r.b(obj);
                manageCollabViewModel.post(manageCollabViewModel.getCollabActionsLiveData(), new Integer(1));
                p339q9.l lVar = manageCollabViewModel.collaborationImpl;
                long persistentId = manageCollabViewModel.getPlaylistCollectionItemView().getPersistentId();
                this.f39413a = 1;
                obj = lVar.c(persistentId, z10, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            p359r9.e eVar = (p359r9.e) obj;
            String unused = ManageCollabViewModel.TAG;
            Objects.toString(eVar);
            Error error = eVar.f74880a;
            if (error == null) {
                String unused2 = ManageCollabViewModel.TAG;
                manageCollabViewModel.getPlaylistCollectionItemView().setCollaborationInviteType(z10 ? p339q9.m.AnyoneWithLink.a() : p339q9.m.InviteOnly.a());
            } else if (kotlin.jvm.internal.l.c(error.getCode(), "COLLABORATION_MAX_ACTIVE_COLLABORATORS")) {
                manageCollabViewModel.postCollabEvent(12);
            }
            if (!z10) {
                manageCollabViewModel.post(manageCollabViewModel.getCollabActionsLiveData(), new Integer(7));
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$endCollaboration$1", f = "ManageCollabViewModel.kt", l = {BR.hasVariation}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39416a;

        public f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ManageCollabViewModel.this.new f(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((f) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f39416a;
            ManageCollabViewModel manageCollabViewModel = ManageCollabViewModel.this;
            if (i10 == 0) {
                p020ai.r.b(obj);
                p339q9.l lVar = manageCollabViewModel.collaborationImpl;
                long persistentId = manageCollabViewModel.getPlaylistCollectionItemView().getPersistentId();
                this.f39416a = 1;
                obj = lVar.e(persistentId, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            p359r9.d dVar = (p359r9.d) obj;
            String unused = ManageCollabViewModel.TAG;
            manageCollabViewModel.getPlaylistCollectionItemView().getPersistentId();
            Objects.toString(dVar);
            manageCollabViewModel.post(manageCollabViewModel.getEndCollabLiveData(), dVar);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$getCollaboratorsListReadOnly$1", f = "ManageCollabViewModel.kt", l = {143}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39418a;

        public g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ManageCollabViewModel.this.new g(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((g) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            MediaEntity[] data;
            MediaEntity mediaEntity;
            Map<String, Relationship> views;
            Relationship relationship;
            MediaEntity[] entities;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f39418a;
            ManageCollabViewModel manageCollabViewModel = ManageCollabViewModel.this;
            if (i10 == 0) {
                p020ai.r.b(obj);
                InterfaceC6589a interfaceC6589aH = E.a.h();
                String id2 = manageCollabViewModel.getPlaylistCollectionItemView().getId();
                kotlin.jvm.internal.l.f(id2, "getId(...)");
                this.f39418a = 1;
                obj = ((Q) interfaceC6589aH).z0(id2, true, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
            String unused = ManageCollabViewModel.TAG;
            Objects.toString(manageCollabViewModel.collabList);
            manageCollabViewModel.collabList = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null || (mediaEntity = (MediaEntity) p042bi.n.W(0, data)) == null || (views = mediaEntity.getViews()) == null || (relationship = views.get("collaborators")) == null || (entities = relationship.getEntities()) == null) ? null : p042bi.n.p0(entities);
            List list = manageCollabViewModel.collabList;
            if (list != null) {
                manageCollabViewModel.post(manageCollabViewModel.getCollaboratorsListLiveData(), list);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$leaveCollaboration$1", f = "ManageCollabViewModel.kt", l = {BR.hideEllipse}, m = "invokeSuspend")
    public static final class h extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39420a;

        public h(Continuation<? super h> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ManageCollabViewModel.this.new h(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((h) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f39420a;
            ManageCollabViewModel manageCollabViewModel = ManageCollabViewModel.this;
            if (i10 == 0) {
                p020ai.r.b(obj);
                p339q9.l lVar = manageCollabViewModel.collaborationImpl;
                long persistentId = manageCollabViewModel.getPlaylistCollectionItemView().getPersistentId();
                this.f39420a = 1;
                obj = lVar.h(persistentId, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            p359r9.g gVar = (p359r9.g) obj;
            String unused = ManageCollabViewModel.TAG;
            manageCollabViewModel.getPlaylistCollectionItemView().getPersistentId();
            Objects.toString(gVar);
            manageCollabViewModel.post(manageCollabViewModel.getLeaveCollabLiveData(), gVar);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends p108ei.a implements D {
        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = ManageCollabViewModel.TAG;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$queryPlaylistCollaborators$2", f = "ManageCollabViewModel.kt", l = {BR.duration}, m = "invokeSuspend")
    public static final class j extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public M6.d f39422a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f39423b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f39425d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(boolean z10, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f39425d = z10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ManageCollabViewModel.this.new j(this.f39425d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((j) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:39:0x00b9  */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws Exception {
            M6.d dVar;
            ArrayList arrayListO0;
            MediaEntity[] data;
            MediaEntity[] data2;
            MediaEntity[] data3;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f39423b;
            ManageCollabViewModel manageCollabViewModel = ManageCollabViewModel.this;
            if (i10 == 0) {
                p020ai.r.b(obj);
                MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                if (mediaLibraryD0 == null) {
                    String unused = ManageCollabViewModel.TAG;
                    return Unit.f62964a;
                }
                M6.d dVar2 = new M6.d(MediaLibrary.e.EntityTypeContainer, M6.d.b.ID_TYPE_PID, manageCollabViewModel.getPlaylistCollectionItemView().getPersistentId());
                p522zh.m<com.apple.android.medialibrary.results.l> mVarM0 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).m0(dVar2, this.f39425d);
                this.f39422a = dVar2;
                this.f39423b = 1;
                obj = P0.a(mVarM0, this);
                if (obj == aVar) {
                    return aVar;
                }
                dVar = dVar2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                dVar = this.f39422a;
                p020ai.r.b(obj);
            }
            kotlin.jvm.internal.l.f(obj, "toSuspendable(...)");
            com.apple.android.medialibrary.results.l lVar = (com.apple.android.medialibrary.results.l) obj;
            ArrayList arrayListO1 = null;
            MediaApiResponse mediaApiResponseP = C9.G.p(lVar, false, null, 6);
            lVar.release();
            dVar.d();
            String unused2 = ManageCollabViewModel.TAG;
            if (mediaApiResponseP != null && (data3 = mediaApiResponseP.getData()) != null) {
                new Integer(data3.length);
            }
            Objects.toString(mediaApiResponseP);
            H<p359r9.c> manageCollabLiveData = manageCollabViewModel.getManageCollabLiveData();
            p359r9.c cVar = new p359r9.c();
            if (mediaApiResponseP == null || (data2 = mediaApiResponseP.getData()) == null) {
                arrayListO0 = null;
            } else {
                ArrayList arrayList = new ArrayList();
                for (MediaEntity mediaEntity : data2) {
                    Meta meta = mediaEntity.getMeta();
                    if (kotlin.jvm.internal.l.c(meta != null ? meta.getRole() : null, "Collaborator")) {
                        arrayList.add(mediaEntity);
                    } else {
                        Meta meta2 = mediaEntity.getMeta();
                        if (kotlin.jvm.internal.l.c(meta2 != null ? meta2.getRole() : null, "Host")) {
                            arrayList.add(mediaEntity);
                        }
                    }
                }
                arrayListO0 = p042bi.v.O0(arrayList);
            }
            cVar.f74876a = arrayListO0;
            if (mediaApiResponseP != null && (data = mediaApiResponseP.getData()) != null) {
                ArrayList arrayList2 = new ArrayList();
                for (MediaEntity mediaEntity2 : data) {
                    Meta meta3 = mediaEntity2.getMeta();
                    if (kotlin.jvm.internal.l.c(meta3 != null ? meta3.getRole() : null, "Pending")) {
                        arrayList2.add(mediaEntity2);
                    }
                }
                arrayListO1 = p042bi.v.O0(arrayList2);
            }
            cVar.f74877b = arrayListO1;
            Unit unit = Unit.f62964a;
            manageCollabViewModel.post(manageCollabLiveData, cVar);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$removeCollaborator$1", f = "ManageCollabViewModel.kt", l = {BR.horizontalMargin}, m = "invokeSuspend")
    public static final class k extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39426a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f39428c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(String str, Continuation<? super k> continuation) {
            super(2, continuation);
            this.f39428c = str;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ManageCollabViewModel.this.new k(this.f39428c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((k) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f39426a;
            ManageCollabViewModel manageCollabViewModel = ManageCollabViewModel.this;
            if (i10 == 0) {
                p020ai.r.b(obj);
                p339q9.l lVar = manageCollabViewModel.collaborationImpl;
                long persistentId = manageCollabViewModel.getPlaylistCollectionItemView().getPersistentId();
                this.f39426a = 1;
                obj = lVar.i(persistentId, this, this.f39428c);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            p359r9.h hVar = (p359r9.h) obj;
            String unused = ManageCollabViewModel.TAG;
            manageCollabViewModel.getPlaylistCollectionItemView().getPersistentId();
            Objects.toString(hVar);
            manageCollabViewModel.post(manageCollabViewModel.getRemoveCollabLiveData(), hVar);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel", f = "ManageCollabViewModel.kt", l = {BR.isPlaylist}, m = "resetCollabInviteURL")
    public static final class l extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ManageCollabViewModel f39429a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f39430b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f39432d;

        public l(Continuation<? super l> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f39430b = obj;
            this.f39432d |= Integer.MIN_VALUE;
            return ManageCollabViewModel.this.resetCollabInviteURL(this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$resetCollabLinkAndShowShareLink$1", f = "ManageCollabViewModel.kt", l = {BR.isTableTopPosture}, m = "invokeSuspend")
    public static final class m extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39433a;

        public m(Continuation<? super m> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ManageCollabViewModel.this.new m(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((m) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f39433a;
            ManageCollabViewModel manageCollabViewModel = ManageCollabViewModel.this;
            if (i10 == 0) {
                p020ai.r.b(obj);
                this.f39433a = 1;
                if (manageCollabViewModel.resetCollabInviteURL(this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            manageCollabViewModel.set(manageCollabViewModel.getCollabActionsLiveData(), new Integer(7));
            manageCollabViewModel.set(manageCollabViewModel.getCollabActionsLiveData(), new Integer(10));
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$showQRCode$1", f = "ManageCollabViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class n extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {
        public n(Continuation<? super n> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ManageCollabViewModel.this.new n(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((n) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            ManageCollabViewModel manageCollabViewModel = ManageCollabViewModel.this;
            manageCollabViewModel.post(manageCollabViewModel.getCollabActionsLiveData(), new Integer(9));
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class o<T> implements Dh.e {
        public o() {
        }

        @Override // Dh.e
        public final void accept(Object obj) {
            p434v6.c cVar = (p434v6.c) obj;
            String unused = ManageCollabViewModel.TAG;
            Objects.toString(cVar != null ? cVar.f77404c : null);
            if ((cVar != null ? cVar.f77404c : null) != p434v6.d.UPDATED_PLAYLIST) {
                if ((cVar != null ? cVar.f77404c : null) != p434v6.d.MUTATED_PLAYLIST) {
                    return;
                }
            }
            long j10 = cVar.f77402a;
            ManageCollabViewModel manageCollabViewModel = ManageCollabViewModel.this;
            if (j10 == manageCollabViewModel.getPlaylistCollectionItemView().getPersistentId() && cVar.f77403b == 4) {
                manageCollabViewModel.post(manageCollabViewModel.getCollabActionsLiveData(), 8);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ManageCollabViewModel(Application application) {
        super(application);
        kotlin.jvm.internal.l.g(application, "application");
        this.collabActionsLiveData = new SingleLiveEventObservable();
        this.endCollabLiveData = new SingleLiveEventObservable();
        this.leaveCollabLiveData = new SingleLiveEventObservable();
        this.removeCollabLiveData = new SingleLiveEventObservable();
        this.swipeProceedUIRefreshLiveData = new SingleLiveEventObservable();
        this.swipeCancelUIRefreshLiveData = new SingleLiveEventObservable();
        this.manageCollabLiveData = new MutableLiveData();
        this.collaboratorsListLiveData = new MutableLiveData();
        this.collaborationInviteExpiryInMilliSec = 0L;
        this.collaborationImpl = new p339q9.l();
        this.actOnRequestList = new ArrayList();
        this.collaboratorSelectedLiveData = new SingleLiveEventObservable();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getLeaveCollabDialogBuilder$lambda$8(Long l10, ManageCollabViewModel manageCollabViewModel, View view) {
        if (l10 != null) {
            manageCollabViewModel.post(manageCollabViewModel.swipeCancelUIRefreshLiveData, Long.valueOf(l10.longValue()));
        }
    }

    public static /* synthetic */ C3368b.c getRemoveCollabDialogBuilder$default(ManageCollabViewModel manageCollabViewModel, Context context, Long l10, Integer num, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            l10 = null;
        }
        if ((i10 & 4) != 0) {
            num = null;
        }
        return manageCollabViewModel.getRemoveCollabDialogBuilder(context, l10, num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getRemoveCollabDialogBuilder$lambda$4(Long l10, ManageCollabViewModel manageCollabViewModel, View view) {
        if (l10 != null) {
            manageCollabViewModel.post(manageCollabViewModel.swipeCancelUIRefreshLiveData, Long.valueOf(l10.longValue()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getRemoveCollabDialogBuilder$lambda$6(MediaEntity mediaEntity, Integer num, ManageCollabViewModel manageCollabViewModel, View view) {
        if (mediaEntity != null) {
            mediaEntity.getId();
        }
        if (num != null) {
            manageCollabViewModel.post(manageCollabViewModel.swipeProceedUIRefreshLiveData, Integer.valueOf(num.intValue()));
        }
        String id2 = mediaEntity != null ? mediaEntity.getId() : null;
        kotlin.jvm.internal.l.d(id2);
        manageCollabViewModel.removeCollaborator(id2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> void post(H<T> h3, T t9) {
        kotlin.jvm.internal.l.e(h3, "null cannot be cast to non-null type androidx.lifecycle.MutableLiveData<T of com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.post>");
        ((MutableLiveData) h3).postValue(t9);
    }

    public static /* synthetic */ void queryPlaylistCollaborators$default(ManageCollabViewModel manageCollabViewModel, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        manageCollabViewModel.queryPlaylistCollaborators(z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object resetCollabInviteURL(Continuation<? super Unit> continuation) {
        l lVar;
        if (continuation instanceof l) {
            lVar = (l) continuation;
            int i10 = lVar.f39432d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lVar.f39432d = i10 - Integer.MIN_VALUE;
            } else {
                lVar = new l(continuation);
            }
        } else {
            lVar = new l(continuation);
        }
        Object objJ = lVar.f39430b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = lVar.f39432d;
        if (i11 == 0) {
            p020ai.r.b(objJ);
            p339q9.l lVar2 = this.collaborationImpl;
            long persistentId = getPlaylistCollectionItemView().getPersistentId();
            lVar.f39429a = this;
            lVar.f39432d = 1;
            objJ = lVar2.j(persistentId, lVar);
            if (objJ == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = lVar.f39429a;
            p020ai.r.b(objJ);
        }
        p359r9.i iVar = (p359r9.i) objJ;
        Objects.toString(iVar);
        if (iVar.f74886a == null) {
            this.getPlaylistCollectionItemView().setCollaborationInviteUrl(iVar.f74887b);
            Long l10 = iVar.f74888c;
            if (l10 != null) {
                this.getPlaylistCollectionItemView().setCollaborationInviteExpiry(l10.longValue());
            }
            this.getPlaylistCollectionItemView().getCollaborationInviteUrl();
        }
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> void set(H<T> h3, T t9) {
        kotlin.jvm.internal.l.e(h3, "null cannot be cast to non-null type androidx.lifecycle.MutableLiveData<T of com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.set>");
        ((MutableLiveData) h3).setValue(t9);
    }

    private final void startListeningCloudServiceEvents() {
        Objects.toString(com.apple.android.medialibrary.library.a.d0());
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 != null) {
            this.entityChangeDisposable = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).f37789s.i(p502yh.a.a()).j(new o(), new D0().a());
        }
    }

    public final void actOnCollabRequest(String socialProfileid, boolean approve) {
        kotlin.jvm.internal.l.g(socialProfileid, "socialProfileid");
        Pair[] pairArr = {new Pair(socialProfileid, Boolean.valueOf(approve))};
        post(this.collabActionsLiveData, 1);
        C1699g.c(c0.a(this), null, null, new b(pairArr, null), 3);
    }

    public final void actOnProfileButtonClick(MediaEntity it) {
        if (it == null || !(it instanceof SocialProfile)) {
            return;
        }
        C1699g.c(c0.a(this), new c(D.a.f13561a), null, new d(it, this, null), 2);
    }

    public final InterfaceC1721r0 changeInvitationType(boolean newVal) {
        return C1699g.c(c0.a(this), null, null, new e(newVal, null), 3);
    }

    public final void endCollaboration() {
        getPlaylistCollectionItemView().getPersistentId();
        post(this.collabActionsLiveData, 1);
        C1699g.c(c0.a(this), null, null, new f(null), 3);
    }

    public final List<Pair<String, Boolean>> getActOnRequestList() {
        return this.actOnRequestList;
    }

    public final H<Integer> getCollabActionsLiveData() {
        return this.collabActionsLiveData;
    }

    public final MediaEntity getCollaboratorItem() {
        return this.collaboratorItem;
    }

    public final H<MediaEntity> getCollaboratorSelectedLiveData() {
        return this.collaboratorSelectedLiveData;
    }

    public final H<List<MediaEntity>> getCollaboratorsListLiveData() {
        return this.collaboratorsListLiveData;
    }

    public final void getCollaboratorsListReadOnly() {
        C1699g.c(c0.a(this), null, null, new g(null), 3);
    }

    public final H<p359r9.d> getEndCollabLiveData() {
        return this.endCollabLiveData;
    }

    public final C3368b.c getLeaveCollabDialogBuilder(Context context, String collaboratorId, Long modelId) {
        kotlin.jvm.internal.l.g(context, "context");
        ArrayList<C3368b.d> arrayList = new ArrayList<>(2);
        arrayList.add(new C3368b.d(context.getString(R.string.cancel), new Oa.b(modelId, 1, this)));
        C3368b.c cVarD = P.d(arrayList, new C3368b.d(context.getString(R.string.collaboration_leave), new com.apple.android.music.collection.mediaapi.viewmodel.k(collaboratorId, 0, this)));
        cVarD.f40223a = context.getString(R.string.leave_collab_dialog_title);
        cVarD.f40224b = context.getString(R.string.leave_collab_dialog_message);
        cVarD.f40225c = arrayList;
        return cVarD;
    }

    public final H<p359r9.g> getLeaveCollabLiveData() {
        return this.leaveCollabLiveData;
    }

    public final H<p359r9.c> getManageCollabLiveData() {
        return this.manageCollabLiveData;
    }

    public final Playlist getPlaylistCollectionItemView() {
        Playlist playlist = this.playlistCollectionItemView;
        if (playlist != null) {
            return playlist;
        }
        kotlin.jvm.internal.l.m("playlistCollectionItemView");
        throw null;
    }

    public final C3368b.c getRemoveCollabDialogBuilder(Context context, final Long modelId, final Integer position) {
        final MediaEntity mediaEntity;
        ArrayList arrayList;
        kotlin.jvm.internal.l.g(context, "context");
        ArrayList<C3368b.d> arrayList2 = new ArrayList<>(2);
        arrayList2.add(new C3368b.d(context.getString(R.string.cancel), new View.OnClickListener() { // from class: com.apple.android.music.collection.mediaapi.viewmodel.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ManageCollabViewModel.getRemoveCollabDialogBuilder$lambda$4(modelId, this, view);
            }
        }));
        if (position == null) {
            mediaEntity = this.collaboratorItem;
        } else {
            p359r9.c value = this.manageCollabLiveData.getValue();
            mediaEntity = (value == null || (arrayList = value.f74876a) == null) ? null : (MediaEntity) p042bi.v.e0(position.intValue(), arrayList);
        }
        C3368b.c cVarD = P.d(arrayList2, new C3368b.d(context.getString(R.string.collaboration_remove), new View.OnClickListener() { // from class: com.apple.android.music.collection.mediaapi.viewmodel.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ManageCollabViewModel.getRemoveCollabDialogBuilder$lambda$6(mediaEntity, position, this, view);
            }
        }));
        cVarD.f40223a = context.getString(R.string.remove_collab_dialog_title);
        cVarD.f40224b = context.getString(R.string.remove_collab_dialog_message);
        cVarD.f40225c = arrayList2;
        return cVarD;
    }

    public final H<p359r9.h> getRemoveCollabLiveData() {
        return this.removeCollabLiveData;
    }

    public final Bundle getResultBundle() {
        return this.resultBundle;
    }

    public final H<Long> getSwipeCancelUIRefreshLiveData() {
        return this.swipeCancelUIRefreshLiveData;
    }

    public final H<Integer> getSwipeProceedUIRefreshLiveData() {
        return this.swipeProceedUIRefreshLiveData;
    }

    /* JADX INFO: renamed from: isCollaboratorDetailPage, reason: from getter */
    public final boolean getIsCollaboratorDetailPage() {
        return this.isCollaboratorDetailPage;
    }

    public final boolean isHost() {
        return getPlaylistCollectionItemView().isOwner() && getPlaylistCollectionItemView().isCollaborative();
    }

    public final boolean isSelfProfile() {
        MediaEntity mediaEntity = this.collaboratorItem;
        if (mediaEntity == null) {
            return true;
        }
        String str = this.currentUserProfileId;
        String id2 = mediaEntity != null ? mediaEntity.getId() : null;
        kotlin.jvm.internal.l.d(id2);
        return kotlin.jvm.internal.l.c(str, id2);
    }

    public final void leaveCollaboration() {
        getPlaylistCollectionItemView().getPersistentId();
        post(this.collabActionsLiveData, 1);
        C1699g.c(c0.a(this), null, null, new h(null), 3);
    }

    @Override // androidx.lifecycle.b0
    public void onCleared() {
        super.onCleared();
        Ah.b bVar = this.entityChangeDisposable;
        if (bVar != null) {
            bVar.dispose();
        }
    }

    public final void onCollaboratorSelected(SocialProfile collaborator) {
        kotlin.jvm.internal.l.g(collaborator, "collaborator");
        post(this.collaboratorSelectedLiveData, collaborator);
    }

    public final void parseArguments(Bundle arguments) {
        MediaEntity mediaEntity = (MediaEntity) (arguments != null ? arguments.getSerializable("mediaentity_item_collaborator") : null);
        this.collaboratorItem = mediaEntity;
        this.isCollaboratorDetailPage = mediaEntity != null;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        AppleMusicApplication.a.a();
        UserProfile userProfileC = Xa.c.c();
        this.currentUserProfileId = userProfileC != null ? userProfileC.getSocialProfileId() : null;
        Serializable serializable = arguments != null ? arguments.getSerializable("collection_item_view") : null;
        Playlist playlist = serializable instanceof Playlist ? (Playlist) serializable : null;
        if (playlist == null) {
            throw new RuntimeException("No pl passed in!");
        }
        setPlaylistCollectionItemView(playlist);
        this.collaborationInviteExpiryInMilliSec = Long.valueOf(getPlaylistCollectionItemView().getCollaborationInviteExpiry());
        getPlaylistCollectionItemView().getCollaborationInviteUrl();
        startListeningCloudServiceEvents();
    }

    public final void postCollabEvent(int event) {
        post(this.collabActionsLiveData, Integer.valueOf(event));
    }

    public final void queryPlaylistCollaborators(boolean includePending) {
        C1699g.c(c0.a(this), new i(D.a.f13561a), null, new j(includePending, null), 2);
    }

    public final void removeCollaborator(String socialProfileId) {
        kotlin.jvm.internal.l.g(socialProfileId, "socialProfileId");
        getPlaylistCollectionItemView().getPersistentId();
        post(this.collabActionsLiveData, 1);
        C1699g.c(c0.a(this), null, null, new k(socialProfileId, null), 3);
    }

    public final void resetCollabLinkAndShowShareLink() {
        C1699g.c(c0.a(this), null, null, new m(null), 3);
    }

    public final void setActOnRequestList(List<Pair<String, Boolean>> list) {
        kotlin.jvm.internal.l.g(list, "<set-?>");
        this.actOnRequestList = list;
    }

    public final void setCollabActionsLiveData(H<Integer> h3) {
        kotlin.jvm.internal.l.g(h3, "<set-?>");
        this.collabActionsLiveData = h3;
    }

    public final void setCollaboratorDetailPage(boolean z10) {
        this.isCollaboratorDetailPage = z10;
    }

    public final void setCollaboratorItem(MediaEntity mediaEntity) {
        this.collaboratorItem = mediaEntity;
    }

    public final void setCollaboratorSelectedLiveData(H<MediaEntity> h3) {
        kotlin.jvm.internal.l.g(h3, "<set-?>");
        this.collaboratorSelectedLiveData = h3;
    }

    public final void setCollaboratorsListLiveData(H<List<MediaEntity>> h3) {
        kotlin.jvm.internal.l.g(h3, "<set-?>");
        this.collaboratorsListLiveData = h3;
    }

    public final void setEndCollabLiveData(H<p359r9.d> h3) {
        kotlin.jvm.internal.l.g(h3, "<set-?>");
        this.endCollabLiveData = h3;
    }

    public final void setLeaveCollabLiveData(H<p359r9.g> h3) {
        kotlin.jvm.internal.l.g(h3, "<set-?>");
        this.leaveCollabLiveData = h3;
    }

    public final void setManageCollabLiveData(H<p359r9.c> h3) {
        kotlin.jvm.internal.l.g(h3, "<set-?>");
        this.manageCollabLiveData = h3;
    }

    public final void setPlaylistCollectionItemView(Playlist playlist) {
        kotlin.jvm.internal.l.g(playlist, "<set-?>");
        this.playlistCollectionItemView = playlist;
    }

    public final void setRemoveCollabLiveData(H<p359r9.h> h3) {
        kotlin.jvm.internal.l.g(h3, "<set-?>");
        this.removeCollabLiveData = h3;
    }

    public final void setResultBundle(Bundle bundle) {
        this.resultBundle = bundle;
    }

    public final void setSwipeCancelUIRefreshLiveData(H<Long> h3) {
        kotlin.jvm.internal.l.g(h3, "<set-?>");
        this.swipeCancelUIRefreshLiveData = h3;
    }

    public final void setSwipeProceedUIRefreshLiveData(H<Integer> h3) {
        kotlin.jvm.internal.l.g(h3, "<set-?>");
        this.swipeProceedUIRefreshLiveData = h3;
    }

    public final void showQRCode() {
        C1699g.c(c0.a(this), null, null, new n(null), 3);
    }

    public final void showShareLink() {
        post(this.collabActionsLiveData, 10);
    }

    public final boolean isSelfProfile(String id2) {
        return kotlin.jvm.internal.l.c(this.currentUserProfileId, id2);
    }
}
