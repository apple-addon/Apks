package com.apple.android.music.collection.mediaapi.viewmodel;

import ai.C8541r;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.MutableLiveData;
import bi.C10075n;
import bi.C10083v;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.C11378b;
import com.apple.android.music.common.C11497D0;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.model.Playlist;
import com.apple.android.music.model.SocialProfileFollowResponse;
import com.apple.android.music.model.SocialProfileStatus;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.utils.C15515P0;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import org.json.JSONException;
import org.json.JSONObject;
import p017Ah.InterfaceC0136b;
import p053C9.C0584G;
import p083Dh.InterfaceC0873e;
import p087E.C0911a;
import p1000zh.AbstractC25927m;
import p177I6.C2282P;
import p259M6.C3651d;
import p270Mh.C3747a;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p304Oa.ViewOnClickListenerC4425b;
import p487Xa.C7754c;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;
import p734kb.C19880D;
import p747l7.C20131a;
import p803oi.InterfaceC21237p;
import p830q9.C22774l;
import p830q9.EnumC22775m;
import p850r9.C22931a;
import p850r9.C22933c;
import p850r9.C22934d;
import p850r9.C22935e;
import p850r9.C22937g;
import p850r9.C22938h;
import p850r9.C22939i;
import p911v6.C23672c;
import p911v6.EnumC23673d;
import p929w9.C24445Q;
import p929w9.InterfaceC24474a;
import p979yh.C25431a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 \u0092\u00012\u00020\u0001:\u0002\u0093\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\u0010J\r\u0010\u0014\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0010J\u0015\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\b¢\u0006\u0004\b\u0019\u0010\u0010J\u001d\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u000b¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\b¢\u0006\u0004\b\u001e\u0010\u0010J\u0015\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u000b¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\b¢\u0006\u0004\b#\u0010\u0010J\r\u0010$\u001a\u00020\u000b¢\u0006\u0004\b$\u0010\u0012J\u0017\u0010$\u001a\u00020\u000b2\b\u0010%\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b$\u0010&J\u0017\u0010)\u001a\u00020\b2\b\u0010(\u001a\u0004\u0018\u00010'¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\bH\u0014¢\u0006\u0004\b+\u0010\u0010J-\u00103\u001a\u0002022\u0006\u0010-\u001a\u00020,2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.2\n\b\u0002\u00101\u001a\u0004\u0018\u000100¢\u0006\u0004\b3\u00104J)\u00106\u001a\u0002022\u0006\u0010-\u001a\u00020,2\b\u00105\u001a\u0004\u0018\u00010\u00152\b\u0010/\u001a\u0004\u0018\u00010.¢\u0006\u0004\b6\u00107J\u0015\u00109\u001a\u00020\b2\u0006\u00108\u001a\u000200¢\u0006\u0004\b9\u0010:J\u0015\u0010=\u001a\u00020\b2\u0006\u0010<\u001a\u00020;¢\u0006\u0004\b=\u0010>J\u0010\u0010?\u001a\u00020\bH\u0082@¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\bH\u0002¢\u0006\u0004\bA\u0010\u0010J'\u0010E\u001a\u00020\b\"\u0004\b\u0000\u0010B*\b\u0012\u0004\u0012\u00028\u00000C2\u0006\u0010D\u001a\u00028\u0000H\u0002¢\u0006\u0004\bE\u0010FJ'\u0010G\u001a\u00020\b\"\u0004\b\u0000\u0010B*\b\u0012\u0004\u0012\u00028\u00000C2\u0006\u0010D\u001a\u00028\u0000H\u0002¢\u0006\u0004\bG\u0010FR\u001e\u0010I\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010L\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR$\u0010N\u001a\u0004\u0018\u00010'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010*R\"\u0010S\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bS\u0010\u0012\"\u0004\bU\u0010\u000eR\"\u0010W\u001a\u00020V8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R(\u0010]\u001a\b\u0012\u0004\u0012\u0002000C8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR(\u0010d\u001a\b\u0012\u0004\u0012\u00020c0C8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bd\u0010^\u001a\u0004\be\u0010`\"\u0004\bf\u0010bR(\u0010h\u001a\b\u0012\u0004\u0012\u00020g0C8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bh\u0010^\u001a\u0004\bi\u0010`\"\u0004\bj\u0010bR(\u0010l\u001a\b\u0012\u0004\u0012\u00020k0C8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bl\u0010^\u001a\u0004\bm\u0010`\"\u0004\bn\u0010bR(\u0010o\u001a\b\u0012\u0004\u0012\u0002000C8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bo\u0010^\u001a\u0004\bp\u0010`\"\u0004\bq\u0010bR(\u0010r\u001a\b\u0012\u0004\u0012\u00020.0C8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\br\u0010^\u001a\u0004\bs\u0010`\"\u0004\bt\u0010bR(\u0010v\u001a\b\u0012\u0004\u0012\u00020u0C8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bv\u0010^\u001a\u0004\bw\u0010`\"\u0004\bx\u0010bR.\u0010y\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0H0C8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\by\u0010^\u001a\u0004\bz\u0010`\"\u0004\b{\u0010bR%\u0010|\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007f\"\u0005\b\u0080\u0001\u0010\nR\u001b\u0010\u0081\u0001\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0018\u0010\u0084\u0001\u001a\u00030\u0083\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R<\u0010\u0088\u0001\u001a\u0016\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000b0\u0087\u00010\u0086\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u0088\u0001\u0010J\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001\"\u0006\b\u008b\u0001\u0010\u008c\u0001R\u001b\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R,\u0010\u008f\u0001\u001a\b\u0012\u0004\u0012\u00020'0C8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u008f\u0001\u0010^\u001a\u0005\b\u0090\u0001\u0010`\"\u0005\b\u0091\u0001\u0010b¨\u0006\u0094\u0001"}, m26487d2 = {"Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "Landroid/os/Bundle;", "arguments", "", "parseArguments", "(Landroid/os/Bundle;)V", "", "includePending", "queryPlaylistCollaborators", "(Z)V", "getCollaboratorsListReadOnly", "()V", "isHost", "()Z", "endCollaboration", "leaveCollaboration", "", "socialProfileId", "removeCollaborator", "(Ljava/lang/String;)V", "showQRCode", "socialProfileid", "approve", "actOnCollabRequest", "(Ljava/lang/String;Z)V", "showShareLink", "newVal", "LNj/r0;", "changeInvitationType", "(Z)LNj/r0;", "resetCollabLinkAndShowShareLink", "isSelfProfile", "id", "(Ljava/lang/String;)Z", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "it", "actOnProfileButtonClick", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "onCleared", "Landroid/content/Context;", "context", "", "modelId", "", "position", "Lcom/apple/android/music/commerce/fragments/b$c;", "getRemoveCollabDialogBuilder", "(Landroid/content/Context;Ljava/lang/Long;Ljava/lang/Integer;)Lcom/apple/android/music/commerce/fragments/b$c;", "collaboratorId", "getLeaveCollabDialogBuilder", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Long;)Lcom/apple/android/music/commerce/fragments/b$c;", "event", "postCollabEvent", "(I)V", "Lcom/apple/android/music/mediaapi/models/SocialProfile;", "collaborator", "onCollaboratorSelected", "(Lcom/apple/android/music/mediaapi/models/SocialProfile;)V", "resetCollabInviteURL", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startListeningCloudServiceEvents", "T", "Landroidx/lifecycle/H;", "value", "post", "(Landroidx/lifecycle/H;Ljava/lang/Object;)V", "set", "", "collabList", "Ljava/util/List;", "LAh/b;", "entityChangeDisposable", "LAh/b;", "collaboratorItem", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getCollaboratorItem", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "setCollaboratorItem", "isCollaboratorDetailPage", "Z", "setCollaboratorDetailPage", "Lcom/apple/android/music/model/Playlist;", "playlistCollectionItemView", "Lcom/apple/android/music/model/Playlist;", "getPlaylistCollectionItemView", "()Lcom/apple/android/music/model/Playlist;", "setPlaylistCollectionItemView", "(Lcom/apple/android/music/model/Playlist;)V", "collabActionsLiveData", "Landroidx/lifecycle/H;", "getCollabActionsLiveData", "()Landroidx/lifecycle/H;", "setCollabActionsLiveData", "(Landroidx/lifecycle/H;)V", "Lr9/d;", "endCollabLiveData", "getEndCollabLiveData", "setEndCollabLiveData", "Lr9/g;", "leaveCollabLiveData", "getLeaveCollabLiveData", "setLeaveCollabLiveData", "Lr9/h;", "removeCollabLiveData", "getRemoveCollabLiveData", "setRemoveCollabLiveData", "swipeProceedUIRefreshLiveData", "getSwipeProceedUIRefreshLiveData", "setSwipeProceedUIRefreshLiveData", "swipeCancelUIRefreshLiveData", "getSwipeCancelUIRefreshLiveData", "setSwipeCancelUIRefreshLiveData", "Lr9/c;", "manageCollabLiveData", "getManageCollabLiveData", "setManageCollabLiveData", "collaboratorsListLiveData", "getCollaboratorsListLiveData", "setCollaboratorsListLiveData", "resultBundle", "Landroid/os/Bundle;", "getResultBundle", "()Landroid/os/Bundle;", "setResultBundle", "collaborationInviteExpiryInMilliSec", "Ljava/lang/Long;", "Lq9/l;", "collaborationImpl", "Lq9/l;", "", "Lkotlin/Pair;", "actOnRequestList", "getActOnRequestList", "()Ljava/util/List;", "setActOnRequestList", "(Ljava/util/List;)V", "currentUserProfileId", "Ljava/lang/String;", "collaboratorSelectedLiveData", "getCollaboratorSelectedLiveData", "setCollaboratorSelectedLiveData", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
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
    private AbstractC9138H<Integer> collabActionsLiveData;
    private List<? extends MediaEntity> collabList;
    private final C22774l collaborationImpl;
    private Long collaborationInviteExpiryInMilliSec;
    private MediaEntity collaboratorItem;
    private AbstractC9138H<MediaEntity> collaboratorSelectedLiveData;
    private AbstractC9138H<List<MediaEntity>> collaboratorsListLiveData;
    private String currentUserProfileId;
    private AbstractC9138H<C22934d> endCollabLiveData;
    private InterfaceC0136b entityChangeDisposable;
    private boolean isCollaboratorDetailPage;
    private AbstractC9138H<C22937g> leaveCollabLiveData;
    private AbstractC9138H<C22933c> manageCollabLiveData;
    public Playlist playlistCollectionItemView;
    private AbstractC9138H<C22938h> removeCollabLiveData;
    private Bundle resultBundle;
    private AbstractC9138H<Long> swipeCancelUIRefreshLiveData;
    private AbstractC9138H<Integer> swipeProceedUIRefreshLiveData;

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$actOnCollabRequest$1", m24904f = "ManageCollabViewModel.kt", m24905l = {C13449BR.includedLayoutMargins}, m24906m = "invokeSuspend")
    public static final class C11071b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f40585a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Pair<String, Boolean>[] f40587c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11071b(Pair<String, Boolean>[] pairArr, Continuation<? super C11071b> continuation) {
            super(2, continuation);
            this.f40587c = pairArr;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ManageCollabViewModel.this.new C11071b(this.f40587c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11071b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f40585a;
            ManageCollabViewModel manageCollabViewModel = ManageCollabViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C22774l c22774l = manageCollabViewModel.collaborationImpl;
                long persistentId = manageCollabViewModel.getPlaylistCollectionItemView().getPersistentId();
                this.f40585a = 1;
                obj = c22774l.m29104a(persistentId, this.f40587c, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            C22931a c22931a = (C22931a) obj;
            String unused = ManageCollabViewModel.TAG;
            Objects.toString(c22931a);
            if (c22931a.f76594a == null) {
                String unused2 = ManageCollabViewModel.TAG;
                manageCollabViewModel.set(manageCollabViewModel.getCollabActionsLiveData(), new Integer(8));
                manageCollabViewModel.set(manageCollabViewModel.getCollabActionsLiveData(), new Integer(7));
            } else {
                String unused3 = ManageCollabViewModel.TAG;
                Error error = c22931a.f76594a;
                Objects.toString(error);
                if (C19981l.m26521c(error.getCode(), "COLLABORATION_MAX_ACTIVE_COLLABORATORS")) {
                    manageCollabViewModel.set(manageCollabViewModel.getCollabActionsLiveData(), new Integer(12));
                }
                manageCollabViewModel.set(manageCollabViewModel.getCollabActionsLiveData(), new Integer(8));
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11072c extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = ManageCollabViewModel.TAG;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$actOnProfileButtonClick$2", m24904f = "ManageCollabViewModel.kt", m24905l = {C13449BR.maskCornerRadiusBottom, C13449BR.maskShapeAppearanceOverlayResource, C13449BR.menuAction}, m24906m = "invokeSuspend")
    public static final class C11073d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f40588a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ MediaEntity f40589b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ ManageCollabViewModel f40590c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11073d(MediaEntity mediaEntity, ManageCollabViewModel manageCollabViewModel, Continuation<? super C11073d> continuation) {
            super(2, continuation);
            this.f40589b = mediaEntity;
            this.f40590c = manageCollabViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11073d(this.f40589b, this.f40590c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11073d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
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
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Exception {
            SocialProfileFollowResponse socialProfileFollowResponse;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f40588a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                SocialProfile socialProfile = (SocialProfile) this.f40589b;
                Attributes attributes = socialProfile.getAttributes();
                String followState = attributes != null ? attributes.getFollowState() : null;
                if (C19981l.m26521c(followState, SocialProfileStatus.PROFILE_NOT_FOLLOWING.toString())) {
                    new C20131a();
                    this.f40588a = 1;
                    new C7754c();
                    obj = C15515P0.m19376a(C7754c.m10238f(socialProfile.getId(), "followProfile"), this);
                } else if (C19981l.m26521c(followState, SocialProfileStatus.PROFILE_FOLLOW_REQUESTED.toString())) {
                    new C20131a();
                    this.f40588a = 2;
                    new C7754c();
                    String id2 = socialProfile.getId();
                    C7754c.a aVar = C7754c.a.cancel;
                    JSONObject jSONObject = new JSONObject();
                    try {
                        if (aVar != C7754c.a.approveAll) {
                            jSONObject.put("id", id2);
                        }
                        jSONObject.put("actionType", aVar.name());
                    } catch (JSONException unused) {
                    }
                    String jsonBody = jSONObject.toString();
                    C19981l.m26525g(jsonBody, "jsonBody");
                    obj = C15515P0.m19376a(new C3747a(new C19880D(jsonBody)), this);
                } else if (C19981l.m26521c(followState, SocialProfileStatus.PROFILE_FOLLOWING.toString())) {
                    new C20131a();
                    this.f40588a = 3;
                    new C7754c();
                    obj = C15515P0.m19376a(C7754c.m10238f(socialProfile.getId(), "unfollowProfile"), this);
                } else {
                    String unused2 = ManageCollabViewModel.TAG;
                    socialProfileFollowResponse = null;
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                C8541r.m11034b(obj);
                socialProfileFollowResponse = (SocialProfileFollowResponse) obj;
            } else if (i10 == 2) {
                C8541r.m11034b(obj);
                socialProfileFollowResponse = (SocialProfileFollowResponse) obj;
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                socialProfileFollowResponse = (SocialProfileFollowResponse) obj;
            }
            String unused3 = ManageCollabViewModel.TAG;
            Objects.toString(socialProfileFollowResponse != null ? socialProfileFollowResponse.followState : null);
            ManageCollabViewModel manageCollabViewModel = this.f40590c;
            manageCollabViewModel.post(manageCollabViewModel.getCollabActionsLiveData(), new Integer(8));
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$changeInvitationType$changeInvitationTypeJob$1", m24904f = "ManageCollabViewModel.kt", m24905l = {219}, m24906m = "invokeSuspend")
    public static final class C11074e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f40591a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ boolean f40593c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11074e(boolean z10, Continuation<? super C11074e> continuation) {
            super(2, continuation);
            this.f40593c = z10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ManageCollabViewModel.this.new C11074e(this.f40593c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11074e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f40591a;
            ManageCollabViewModel manageCollabViewModel = ManageCollabViewModel.this;
            boolean z10 = this.f40593c;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                manageCollabViewModel.post(manageCollabViewModel.getCollabActionsLiveData(), new Integer(1));
                C22774l c22774l = manageCollabViewModel.collaborationImpl;
                long persistentId = manageCollabViewModel.getPlaylistCollectionItemView().getPersistentId();
                this.f40591a = 1;
                obj = c22774l.m29106c(persistentId, z10, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            C22935e c22935e = (C22935e) obj;
            String unused = ManageCollabViewModel.TAG;
            Objects.toString(c22935e);
            Error error = c22935e.f76602a;
            if (error == null) {
                String unused2 = ManageCollabViewModel.TAG;
                manageCollabViewModel.getPlaylistCollectionItemView().setCollaborationInviteType(z10 ? EnumC22775m.AnyoneWithLink.m29114a() : EnumC22775m.InviteOnly.m29114a());
            } else if (C19981l.m26521c(error.getCode(), "COLLABORATION_MAX_ACTIVE_COLLABORATORS")) {
                manageCollabViewModel.postCollabEvent(12);
            }
            if (!z10) {
                manageCollabViewModel.post(manageCollabViewModel.getCollabActionsLiveData(), new Integer(7));
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$f */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$endCollaboration$1", m24904f = "ManageCollabViewModel.kt", m24905l = {C13449BR.hasVariation}, m24906m = "invokeSuspend")
    public static final class C11075f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f40594a;

        public C11075f(Continuation<? super C11075f> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ManageCollabViewModel.this.new C11075f(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11075f) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f40594a;
            ManageCollabViewModel manageCollabViewModel = ManageCollabViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C22774l c22774l = manageCollabViewModel.collaborationImpl;
                long persistentId = manageCollabViewModel.getPlaylistCollectionItemView().getPersistentId();
                this.f40594a = 1;
                obj = c22774l.m29108e(persistentId, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            C22934d c22934d = (C22934d) obj;
            String unused = ManageCollabViewModel.TAG;
            manageCollabViewModel.getPlaylistCollectionItemView().getPersistentId();
            Objects.toString(c22934d);
            manageCollabViewModel.post(manageCollabViewModel.getEndCollabLiveData(), c22934d);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$g */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$getCollaboratorsListReadOnly$1", m24904f = "ManageCollabViewModel.kt", m24905l = {143}, m24906m = "invokeSuspend")
    public static final class C11076g extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f40596a;

        public C11076g(Continuation<? super C11076g> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ManageCollabViewModel.this.new C11076g(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11076g) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            MediaEntity[] data;
            MediaEntity mediaEntity;
            Map<String, Relationship> views;
            Relationship relationship;
            MediaEntity[] entities;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f40596a;
            ManageCollabViewModel manageCollabViewModel = ManageCollabViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC24474a interfaceC24474aM1576h = C0911a.m1576h();
                String id2 = manageCollabViewModel.getPlaylistCollectionItemView().getId();
                C19981l.m26524f(id2, "getId(...)");
                this.f40596a = 1;
                obj = ((C24445Q) interfaceC24474aM1576h).m30647z0(id2, true, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
            String unused = ManageCollabViewModel.TAG;
            Objects.toString(manageCollabViewModel.collabList);
            manageCollabViewModel.collabList = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null || (mediaEntity = (MediaEntity) C10075n.m14363W(0, data)) == null || (views = mediaEntity.getViews()) == null || (relationship = views.get("collaborators")) == null || (entities = relationship.getEntities()) == null) ? null : C10075n.m14382p0(entities);
            List list = manageCollabViewModel.collabList;
            if (list != null) {
                manageCollabViewModel.post(manageCollabViewModel.getCollaboratorsListLiveData(), list);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$h */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$leaveCollaboration$1", m24904f = "ManageCollabViewModel.kt", m24905l = {C13449BR.hideEllipse}, m24906m = "invokeSuspend")
    public static final class C11077h extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f40598a;

        public C11077h(Continuation<? super C11077h> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ManageCollabViewModel.this.new C11077h(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11077h) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f40598a;
            ManageCollabViewModel manageCollabViewModel = ManageCollabViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C22774l c22774l = manageCollabViewModel.collaborationImpl;
                long persistentId = manageCollabViewModel.getPlaylistCollectionItemView().getPersistentId();
                this.f40598a = 1;
                obj = c22774l.m29110h(persistentId, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            C22937g c22937g = (C22937g) obj;
            String unused = ManageCollabViewModel.TAG;
            manageCollabViewModel.getPlaylistCollectionItemView().getPersistentId();
            Objects.toString(c22937g);
            manageCollabViewModel.post(manageCollabViewModel.getLeaveCollabLiveData(), c22937g);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11078i extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = ManageCollabViewModel.TAG;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$j */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$queryPlaylistCollaborators$2", m24904f = "ManageCollabViewModel.kt", m24905l = {C13449BR.duration}, m24906m = "invokeSuspend")
    public static final class C11079j extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public C3651d f40600a;

        /* JADX INFO: renamed from: b */
        public int f40601b;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ boolean f40603d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11079j(boolean z10, Continuation<? super C11079j> continuation) {
            super(2, continuation);
            this.f40603d = z10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ManageCollabViewModel.this.new C11079j(this.f40603d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11079j) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:39:0x00b9  */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws Exception {
            C3651d c3651d;
            ArrayList arrayListM14428O0;
            MediaEntity[] data;
            MediaEntity[] data2;
            MediaEntity[] data3;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f40601b;
            ManageCollabViewModel manageCollabViewModel = ManageCollabViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                if (mediaLibraryM15114d0 == null) {
                    String unused = ManageCollabViewModel.TAG;
                    return Unit.f64582a;
                }
                C3651d c3651d2 = new C3651d(MediaLibrary.EnumC10500e.EntityTypeContainer, C3651d.b.ID_TYPE_PID, manageCollabViewModel.getPlaylistCollectionItemView().getPersistentId());
                AbstractC25927m<AbstractC10525l> abstractC25927mM15131m0 = ((C10503a) mediaLibraryM15114d0).m15131m0(c3651d2, this.f40603d);
                this.f40600a = c3651d2;
                this.f40601b = 1;
                obj = C15515P0.m19376a(abstractC25927mM15131m0, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
                c3651d = c3651d2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c3651d = this.f40600a;
                C8541r.m11034b(obj);
            }
            C19981l.m26524f(obj, "toSuspendable(...)");
            AbstractC10525l abstractC10525l = (AbstractC10525l) obj;
            ArrayList arrayListM14428O1 = null;
            MediaApiResponse mediaApiResponseM1158p = C0584G.m1158p(abstractC10525l, false, null, 6);
            abstractC10525l.release();
            c3651d.m5649d();
            String unused2 = ManageCollabViewModel.TAG;
            if (mediaApiResponseM1158p != null && (data3 = mediaApiResponseM1158p.getData()) != null) {
                new Integer(data3.length);
            }
            Objects.toString(mediaApiResponseM1158p);
            AbstractC9138H<C22933c> manageCollabLiveData = manageCollabViewModel.getManageCollabLiveData();
            C22933c c22933c = new C22933c();
            if (mediaApiResponseM1158p == null || (data2 = mediaApiResponseM1158p.getData()) == null) {
                arrayListM14428O0 = null;
            } else {
                ArrayList arrayList = new ArrayList();
                for (MediaEntity mediaEntity : data2) {
                    Meta meta = mediaEntity.getMeta();
                    if (C19981l.m26521c(meta != null ? meta.getRole() : null, "Collaborator")) {
                        arrayList.add(mediaEntity);
                    } else {
                        Meta meta2 = mediaEntity.getMeta();
                        if (C19981l.m26521c(meta2 != null ? meta2.getRole() : null, "Host")) {
                            arrayList.add(mediaEntity);
                        }
                    }
                }
                arrayListM14428O0 = C10083v.m14428O0(arrayList);
            }
            c22933c.f76598a = arrayListM14428O0;
            if (mediaApiResponseM1158p != null && (data = mediaApiResponseM1158p.getData()) != null) {
                ArrayList arrayList2 = new ArrayList();
                for (MediaEntity mediaEntity2 : data) {
                    Meta meta3 = mediaEntity2.getMeta();
                    if (C19981l.m26521c(meta3 != null ? meta3.getRole() : null, "Pending")) {
                        arrayList2.add(mediaEntity2);
                    }
                }
                arrayListM14428O1 = C10083v.m14428O0(arrayList2);
            }
            c22933c.f76599b = arrayListM14428O1;
            Unit unit = Unit.f64582a;
            manageCollabViewModel.post(manageCollabLiveData, c22933c);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$k */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$removeCollaborator$1", m24904f = "ManageCollabViewModel.kt", m24905l = {C13449BR.horizontalMargin}, m24906m = "invokeSuspend")
    public static final class C11080k extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f40604a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f40606c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11080k(String str, Continuation<? super C11080k> continuation) {
            super(2, continuation);
            this.f40606c = str;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ManageCollabViewModel.this.new C11080k(this.f40606c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11080k) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f40604a;
            ManageCollabViewModel manageCollabViewModel = ManageCollabViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C22774l c22774l = manageCollabViewModel.collaborationImpl;
                long persistentId = manageCollabViewModel.getPlaylistCollectionItemView().getPersistentId();
                this.f40604a = 1;
                obj = c22774l.m29111i(persistentId, this, this.f40606c);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            C22938h c22938h = (C22938h) obj;
            String unused = ManageCollabViewModel.TAG;
            manageCollabViewModel.getPlaylistCollectionItemView().getPersistentId();
            Objects.toString(c22938h);
            manageCollabViewModel.post(manageCollabViewModel.getRemoveCollabLiveData(), c22938h);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$l */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel", m24904f = "ManageCollabViewModel.kt", m24905l = {C13449BR.isPlaylist}, m24906m = "resetCollabInviteURL")
    public static final class C11081l extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public ManageCollabViewModel f40607a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f40608b;

        /* JADX INFO: renamed from: d */
        public int f40610d;

        public C11081l(Continuation<? super C11081l> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f40608b = obj;
            this.f40610d |= Integer.MIN_VALUE;
            return ManageCollabViewModel.this.resetCollabInviteURL(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$m */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$resetCollabLinkAndShowShareLink$1", m24904f = "ManageCollabViewModel.kt", m24905l = {C13449BR.isTableTopPosture}, m24906m = "invokeSuspend")
    public static final class C11082m extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f40611a;

        public C11082m(Continuation<? super C11082m> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ManageCollabViewModel.this.new C11082m(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11082m) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f40611a;
            ManageCollabViewModel manageCollabViewModel = ManageCollabViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f40611a = 1;
                if (manageCollabViewModel.resetCollabInviteURL(this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            manageCollabViewModel.set(manageCollabViewModel.getCollabActionsLiveData(), new Integer(7));
            manageCollabViewModel.set(manageCollabViewModel.getCollabActionsLiveData(), new Integer(10));
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$n */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$showQRCode$1", m24904f = "ManageCollabViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C11083n extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        public C11083n(Continuation<? super C11083n> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ManageCollabViewModel.this.new C11083n(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11083n) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            ManageCollabViewModel manageCollabViewModel = ManageCollabViewModel.this;
            manageCollabViewModel.post(manageCollabViewModel.getCollabActionsLiveData(), new Integer(9));
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$o */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11084o<T> implements InterfaceC0873e {
        public C11084o() {
        }

        @Override // p083Dh.InterfaceC0873e
        public final void accept(Object obj) {
            C23672c c23672c = (C23672c) obj;
            String unused = ManageCollabViewModel.TAG;
            Objects.toString(c23672c != null ? c23672c.f79161c : null);
            if ((c23672c != null ? c23672c.f79161c : null) != EnumC23673d.UPDATED_PLAYLIST) {
                if ((c23672c != null ? c23672c.f79161c : null) != EnumC23673d.MUTATED_PLAYLIST) {
                    return;
                }
            }
            long j10 = c23672c.f79159a;
            ManageCollabViewModel manageCollabViewModel = ManageCollabViewModel.this;
            if (j10 == manageCollabViewModel.getPlaylistCollectionItemView().getPersistentId() && c23672c.f79160b == 4) {
                manageCollabViewModel.post(manageCollabViewModel.getCollabActionsLiveData(), 8);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ManageCollabViewModel(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
        this.collabActionsLiveData = new SingleLiveEventObservable();
        this.endCollabLiveData = new SingleLiveEventObservable();
        this.leaveCollabLiveData = new SingleLiveEventObservable();
        this.removeCollabLiveData = new SingleLiveEventObservable();
        this.swipeProceedUIRefreshLiveData = new SingleLiveEventObservable();
        this.swipeCancelUIRefreshLiveData = new SingleLiveEventObservable();
        this.manageCollabLiveData = new MutableLiveData();
        this.collaboratorsListLiveData = new MutableLiveData();
        this.collaborationInviteExpiryInMilliSec = 0L;
        this.collaborationImpl = new C22774l();
        this.actOnRequestList = new ArrayList();
        this.collaboratorSelectedLiveData = new SingleLiveEventObservable();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getLeaveCollabDialogBuilder$lambda$8(Long l, ManageCollabViewModel manageCollabViewModel, View view) {
        if (l != null) {
            manageCollabViewModel.post(manageCollabViewModel.swipeCancelUIRefreshLiveData, Long.valueOf(l.longValue()));
        }
    }

    public static /* synthetic */ C11378b.c getRemoveCollabDialogBuilder$default(ManageCollabViewModel manageCollabViewModel, Context context, Long l, Integer num, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            l = null;
        }
        if ((i10 & 4) != 0) {
            num = null;
        }
        return manageCollabViewModel.getRemoveCollabDialogBuilder(context, l, num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getRemoveCollabDialogBuilder$lambda$4(Long l, ManageCollabViewModel manageCollabViewModel, View view) {
        if (l != null) {
            manageCollabViewModel.post(manageCollabViewModel.swipeCancelUIRefreshLiveData, Long.valueOf(l.longValue()));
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
        C19981l.m26522d(id2);
        manageCollabViewModel.removeCollaborator(id2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> void post(AbstractC9138H<T> abstractC9138H, T t9) {
        C19981l.m26523e(abstractC9138H, "null cannot be cast to non-null type androidx.lifecycle.MutableLiveData<T of com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.post>");
        ((MutableLiveData) abstractC9138H).postValue(t9);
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
        C11081l c11081l;
        if (continuation instanceof C11081l) {
            c11081l = (C11081l) continuation;
            int i10 = c11081l.f40610d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c11081l.f40610d = i10 - Integer.MIN_VALUE;
            } else {
                c11081l = new C11081l(continuation);
            }
        } else {
            c11081l = new C11081l(continuation);
        }
        Object objM29112j = c11081l.f40608b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c11081l.f40610d;
        if (i11 == 0) {
            C8541r.m11034b(objM29112j);
            C22774l c22774l = this.collaborationImpl;
            long persistentId = getPlaylistCollectionItemView().getPersistentId();
            c11081l.f40607a = this;
            c11081l.f40610d = 1;
            objM29112j = c22774l.m29112j(persistentId, c11081l);
            if (objM29112j == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = c11081l.f40607a;
            C8541r.m11034b(objM29112j);
        }
        C22939i c22939i = (C22939i) objM29112j;
        Objects.toString(c22939i);
        if (c22939i.f76608a == null) {
            this.getPlaylistCollectionItemView().setCollaborationInviteUrl(c22939i.f76609b);
            Long l = c22939i.f76610c;
            if (l != null) {
                this.getPlaylistCollectionItemView().setCollaborationInviteExpiry(l.longValue());
            }
            this.getPlaylistCollectionItemView().getCollaborationInviteUrl();
        }
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> void set(AbstractC9138H<T> abstractC9138H, T t9) {
        C19981l.m26523e(abstractC9138H, "null cannot be cast to non-null type androidx.lifecycle.MutableLiveData<T of com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.set>");
        ((MutableLiveData) abstractC9138H).setValue(t9);
    }

    private final void startListeningCloudServiceEvents() {
        Objects.toString(C10503a.m15114d0());
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 != null) {
            this.entityChangeDisposable = ((C10503a) mediaLibraryM15114d0).f38383s.m32278i(C25431a.m31570a()).m32279j(new C11084o(), new C11497D0().m15767a());
        }
    }

    public final void actOnCollabRequest(String socialProfileid, boolean approve) {
        C19981l.m26525g(socialProfileid, "socialProfileid");
        Pair[] pairArr = {new Pair(socialProfileid, Boolean.valueOf(approve))};
        post(this.collabActionsLiveData, 1);
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C11071b(pairArr, null), 3);
    }

    public final void actOnProfileButtonClick(MediaEntity it) {
        if (it == null || !(it instanceof SocialProfile)) {
            return;
        }
        C4101g.m6221c(C9161c0.m12808a(this), new C11072c(InterfaceC4046D.a.f13735a), null, new C11073d(it, this, null), 2);
    }

    public final InterfaceC4124r0 changeInvitationType(boolean newVal) {
        return C4101g.m6221c(C9161c0.m12808a(this), null, null, new C11074e(newVal, null), 3);
    }

    public final void endCollaboration() {
        getPlaylistCollectionItemView().getPersistentId();
        post(this.collabActionsLiveData, 1);
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C11075f(null), 3);
    }

    public final List<Pair<String, Boolean>> getActOnRequestList() {
        return this.actOnRequestList;
    }

    public final AbstractC9138H<Integer> getCollabActionsLiveData() {
        return this.collabActionsLiveData;
    }

    public final MediaEntity getCollaboratorItem() {
        return this.collaboratorItem;
    }

    public final AbstractC9138H<MediaEntity> getCollaboratorSelectedLiveData() {
        return this.collaboratorSelectedLiveData;
    }

    public final AbstractC9138H<List<MediaEntity>> getCollaboratorsListLiveData() {
        return this.collaboratorsListLiveData;
    }

    public final void getCollaboratorsListReadOnly() {
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C11076g(null), 3);
    }

    public final AbstractC9138H<C22934d> getEndCollabLiveData() {
        return this.endCollabLiveData;
    }

    public final C11378b.c getLeaveCollabDialogBuilder(Context context, String collaboratorId, Long modelId) {
        C19981l.m26525g(context, "context");
        ArrayList<C11378b.d> arrayList = new ArrayList<>(2);
        arrayList.add(new C11378b.d(context.getString(R.string.cancel), new ViewOnClickListenerC4425b(modelId, 1, this)));
        C11378b.c cVarM3638d = C2282P.m3638d(arrayList, new C11378b.d(context.getString(R.string.collaboration_leave), new ViewOnClickListenerC11157k(collaboratorId, 0, this)));
        cVarM3638d.f41406a = context.getString(R.string.leave_collab_dialog_title);
        cVarM3638d.f41407b = context.getString(R.string.leave_collab_dialog_message);
        cVarM3638d.f41408c = arrayList;
        return cVarM3638d;
    }

    public final AbstractC9138H<C22937g> getLeaveCollabLiveData() {
        return this.leaveCollabLiveData;
    }

    public final AbstractC9138H<C22933c> getManageCollabLiveData() {
        return this.manageCollabLiveData;
    }

    public final Playlist getPlaylistCollectionItemView() {
        Playlist playlist = this.playlistCollectionItemView;
        if (playlist != null) {
            return playlist;
        }
        C19981l.m26531m("playlistCollectionItemView");
        throw null;
    }

    public final C11378b.c getRemoveCollabDialogBuilder(Context context, final Long modelId, final Integer position) {
        final MediaEntity mediaEntity;
        ArrayList arrayList;
        C19981l.m26525g(context, "context");
        ArrayList<C11378b.d> arrayList2 = new ArrayList<>(2);
        arrayList2.add(new C11378b.d(context.getString(R.string.cancel), new View.OnClickListener() { // from class: com.apple.android.music.collection.mediaapi.viewmodel.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ManageCollabViewModel.getRemoveCollabDialogBuilder$lambda$4(modelId, this, view);
            }
        }));
        if (position == null) {
            mediaEntity = this.collaboratorItem;
        } else {
            C22933c value = this.manageCollabLiveData.getValue();
            mediaEntity = (value == null || (arrayList = value.f76598a) == null) ? null : (MediaEntity) C10083v.m14449e0(position.intValue(), arrayList);
        }
        C11378b.c cVarM3638d = C2282P.m3638d(arrayList2, new C11378b.d(context.getString(R.string.collaboration_remove), new View.OnClickListener() { // from class: com.apple.android.music.collection.mediaapi.viewmodel.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ManageCollabViewModel.getRemoveCollabDialogBuilder$lambda$6(mediaEntity, position, this, view);
            }
        }));
        cVarM3638d.f41406a = context.getString(R.string.remove_collab_dialog_title);
        cVarM3638d.f41407b = context.getString(R.string.remove_collab_dialog_message);
        cVarM3638d.f41408c = arrayList2;
        return cVarM3638d;
    }

    public final AbstractC9138H<C22938h> getRemoveCollabLiveData() {
        return this.removeCollabLiveData;
    }

    public final Bundle getResultBundle() {
        return this.resultBundle;
    }

    public final AbstractC9138H<Long> getSwipeCancelUIRefreshLiveData() {
        return this.swipeCancelUIRefreshLiveData;
    }

    public final AbstractC9138H<Integer> getSwipeProceedUIRefreshLiveData() {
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
        C19981l.m26522d(id2);
        return C19981l.m26521c(str, id2);
    }

    public final void leaveCollaboration() {
        getPlaylistCollectionItemView().getPersistentId();
        post(this.collabActionsLiveData, 1);
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C11077h(null), 3);
    }

    @Override // androidx.lifecycle.AbstractC9159b0
    public void onCleared() {
        super.onCleared();
        InterfaceC0136b interfaceC0136b = this.entityChangeDisposable;
        if (interfaceC0136b != null) {
            interfaceC0136b.dispose();
        }
    }

    public final void onCollaboratorSelected(SocialProfile collaborator) {
        C19981l.m26525g(collaborator, "collaborator");
        post(this.collaboratorSelectedLiveData, collaborator);
    }

    public final void parseArguments(Bundle arguments) {
        MediaEntity mediaEntity = (MediaEntity) (arguments != null ? arguments.getSerializable("mediaentity_item_collaborator") : null);
        this.collaboratorItem = mediaEntity;
        this.isCollaboratorDetailPage = mediaEntity != null;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        AppleMusicApplication.C10541a.m15193a();
        UserProfile userProfileM10235c = C7754c.m10235c();
        this.currentUserProfileId = userProfileM10235c != null ? userProfileM10235c.getSocialProfileId() : null;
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
        C4101g.m6221c(C9161c0.m12808a(this), new C11078i(InterfaceC4046D.a.f13735a), null, new C11079j(includePending, null), 2);
    }

    public final void removeCollaborator(String socialProfileId) {
        C19981l.m26525g(socialProfileId, "socialProfileId");
        getPlaylistCollectionItemView().getPersistentId();
        post(this.collabActionsLiveData, 1);
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C11080k(socialProfileId, null), 3);
    }

    public final void resetCollabLinkAndShowShareLink() {
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C11082m(null), 3);
    }

    public final void setActOnRequestList(List<Pair<String, Boolean>> list) {
        C19981l.m26525g(list, "<set-?>");
        this.actOnRequestList = list;
    }

    public final void setCollabActionsLiveData(AbstractC9138H<Integer> abstractC9138H) {
        C19981l.m26525g(abstractC9138H, "<set-?>");
        this.collabActionsLiveData = abstractC9138H;
    }

    public final void setCollaboratorDetailPage(boolean z10) {
        this.isCollaboratorDetailPage = z10;
    }

    public final void setCollaboratorItem(MediaEntity mediaEntity) {
        this.collaboratorItem = mediaEntity;
    }

    public final void setCollaboratorSelectedLiveData(AbstractC9138H<MediaEntity> abstractC9138H) {
        C19981l.m26525g(abstractC9138H, "<set-?>");
        this.collaboratorSelectedLiveData = abstractC9138H;
    }

    public final void setCollaboratorsListLiveData(AbstractC9138H<List<MediaEntity>> abstractC9138H) {
        C19981l.m26525g(abstractC9138H, "<set-?>");
        this.collaboratorsListLiveData = abstractC9138H;
    }

    public final void setEndCollabLiveData(AbstractC9138H<C22934d> abstractC9138H) {
        C19981l.m26525g(abstractC9138H, "<set-?>");
        this.endCollabLiveData = abstractC9138H;
    }

    public final void setLeaveCollabLiveData(AbstractC9138H<C22937g> abstractC9138H) {
        C19981l.m26525g(abstractC9138H, "<set-?>");
        this.leaveCollabLiveData = abstractC9138H;
    }

    public final void setManageCollabLiveData(AbstractC9138H<C22933c> abstractC9138H) {
        C19981l.m26525g(abstractC9138H, "<set-?>");
        this.manageCollabLiveData = abstractC9138H;
    }

    public final void setPlaylistCollectionItemView(Playlist playlist) {
        C19981l.m26525g(playlist, "<set-?>");
        this.playlistCollectionItemView = playlist;
    }

    public final void setRemoveCollabLiveData(AbstractC9138H<C22938h> abstractC9138H) {
        C19981l.m26525g(abstractC9138H, "<set-?>");
        this.removeCollabLiveData = abstractC9138H;
    }

    public final void setResultBundle(Bundle bundle) {
        this.resultBundle = bundle;
    }

    public final void setSwipeCancelUIRefreshLiveData(AbstractC9138H<Long> abstractC9138H) {
        C19981l.m26525g(abstractC9138H, "<set-?>");
        this.swipeCancelUIRefreshLiveData = abstractC9138H;
    }

    public final void setSwipeProceedUIRefreshLiveData(AbstractC9138H<Integer> abstractC9138H) {
        C19981l.m26525g(abstractC9138H, "<set-?>");
        this.swipeProceedUIRefreshLiveData = abstractC9138H;
    }

    public final void showQRCode() {
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C11083n(null), 3);
    }

    public final void showShareLink() {
        post(this.collabActionsLiveData, 10);
    }

    public final boolean isSelfProfile(String id2) {
        return C19981l.m26521c(this.currentUserProfileId, id2);
    }
}
