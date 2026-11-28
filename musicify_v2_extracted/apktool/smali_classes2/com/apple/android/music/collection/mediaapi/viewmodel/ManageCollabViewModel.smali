.class public final Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;
.super Landroidx/lifecycle/AndroidViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00b4\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\t\n\u0002\u0010\u000e\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010 \n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0008\r\u0008\u0007\u0018\u0000 \u0092\u00012\u00020\u0001:\u0002\u0093\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00082\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u0013\u0010\u0010J\r\u0010\u0014\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u0014\u0010\u0010J\u0015\u0010\u0017\u001a\u00020\u00082\u0006\u0010\u0016\u001a\u00020\u0015\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u0019\u0010\u0010J\u001d\u0010\u001c\u001a\u00020\u00082\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u001e\u0010\u0010J\u0015\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u000b\u00a2\u0006\u0004\u0008!\u0010\"J\r\u0010#\u001a\u00020\u0008\u00a2\u0006\u0004\u0008#\u0010\u0010J\r\u0010$\u001a\u00020\u000b\u00a2\u0006\u0004\u0008$\u0010\u0012J\u0017\u0010$\u001a\u00020\u000b2\u0008\u0010%\u001a\u0004\u0018\u00010\u0015\u00a2\u0006\u0004\u0008$\u0010&J\u0017\u0010)\u001a\u00020\u00082\u0008\u0010(\u001a\u0004\u0018\u00010\'\u00a2\u0006\u0004\u0008)\u0010*J\u000f\u0010+\u001a\u00020\u0008H\u0014\u00a2\u0006\u0004\u0008+\u0010\u0010J-\u00103\u001a\u0002022\u0006\u0010-\u001a\u00020,2\n\u0008\u0002\u0010/\u001a\u0004\u0018\u00010.2\n\u0008\u0002\u00101\u001a\u0004\u0018\u000100\u00a2\u0006\u0004\u00083\u00104J)\u00106\u001a\u0002022\u0006\u0010-\u001a\u00020,2\u0008\u00105\u001a\u0004\u0018\u00010\u00152\u0008\u0010/\u001a\u0004\u0018\u00010.\u00a2\u0006\u0004\u00086\u00107J\u0015\u00109\u001a\u00020\u00082\u0006\u00108\u001a\u000200\u00a2\u0006\u0004\u00089\u0010:J\u0015\u0010=\u001a\u00020\u00082\u0006\u0010<\u001a\u00020;\u00a2\u0006\u0004\u0008=\u0010>J\u0010\u0010?\u001a\u00020\u0008H\u0082@\u00a2\u0006\u0004\u0008?\u0010@J\u000f\u0010A\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008A\u0010\u0010J\'\u0010E\u001a\u00020\u0008\"\u0004\u0008\u0000\u0010B*\u0008\u0012\u0004\u0012\u00028\u00000C2\u0006\u0010D\u001a\u00028\u0000H\u0002\u00a2\u0006\u0004\u0008E\u0010FJ\'\u0010G\u001a\u00020\u0008\"\u0004\u0008\u0000\u0010B*\u0008\u0012\u0004\u0012\u00028\u00000C2\u0006\u0010D\u001a\u00028\u0000H\u0002\u00a2\u0006\u0004\u0008G\u0010FR\u001e\u0010I\u001a\n\u0012\u0004\u0012\u00020\'\u0018\u00010H8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008I\u0010JR\u0018\u0010L\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008L\u0010MR$\u0010N\u001a\u0004\u0018\u00010\'8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008N\u0010O\u001a\u0004\u0008P\u0010Q\"\u0004\u0008R\u0010*R\"\u0010S\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008S\u0010T\u001a\u0004\u0008S\u0010\u0012\"\u0004\u0008U\u0010\u000eR\"\u0010W\u001a\u00020V8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\u0008W\u0010X\u001a\u0004\u0008Y\u0010Z\"\u0004\u0008[\u0010\\R(\u0010]\u001a\u0008\u0012\u0004\u0012\u0002000C8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008]\u0010^\u001a\u0004\u0008_\u0010`\"\u0004\u0008a\u0010bR(\u0010d\u001a\u0008\u0012\u0004\u0012\u00020c0C8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008d\u0010^\u001a\u0004\u0008e\u0010`\"\u0004\u0008f\u0010bR(\u0010h\u001a\u0008\u0012\u0004\u0012\u00020g0C8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008h\u0010^\u001a\u0004\u0008i\u0010`\"\u0004\u0008j\u0010bR(\u0010l\u001a\u0008\u0012\u0004\u0012\u00020k0C8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008l\u0010^\u001a\u0004\u0008m\u0010`\"\u0004\u0008n\u0010bR(\u0010o\u001a\u0008\u0012\u0004\u0012\u0002000C8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008o\u0010^\u001a\u0004\u0008p\u0010`\"\u0004\u0008q\u0010bR(\u0010r\u001a\u0008\u0012\u0004\u0012\u00020.0C8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008r\u0010^\u001a\u0004\u0008s\u0010`\"\u0004\u0008t\u0010bR(\u0010v\u001a\u0008\u0012\u0004\u0012\u00020u0C8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008v\u0010^\u001a\u0004\u0008w\u0010`\"\u0004\u0008x\u0010bR.\u0010y\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\'0H0C8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008y\u0010^\u001a\u0004\u0008z\u0010`\"\u0004\u0008{\u0010bR%\u0010|\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0013\n\u0004\u0008|\u0010}\u001a\u0004\u0008~\u0010\u007f\"\u0005\u0008\u0080\u0001\u0010\nR\u001b\u0010\u0081\u0001\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0081\u0001\u0010\u0082\u0001R\u0018\u0010\u0084\u0001\u001a\u00030\u0083\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0084\u0001\u0010\u0085\u0001R<\u0010\u0088\u0001\u001a\u0016\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000b0\u0087\u00010\u0086\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0017\n\u0005\u0008\u0088\u0001\u0010J\u001a\u0006\u0008\u0089\u0001\u0010\u008a\u0001\"\u0006\u0008\u008b\u0001\u0010\u008c\u0001R\u001b\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u008d\u0001\u0010\u008e\u0001R,\u0010\u008f\u0001\u001a\u0008\u0012\u0004\u0012\u00020\'0C8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\u0008\u008f\u0001\u0010^\u001a\u0005\u0008\u0090\u0001\u0010`\"\u0005\u0008\u0091\u0001\u0010b\u00a8\u0006\u0094\u0001"
    }
    d2 = {
        "Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;",
        "Landroidx/lifecycle/AndroidViewModel;",
        "Landroid/app/Application;",
        "application",
        "<init>",
        "(Landroid/app/Application;)V",
        "Landroid/os/Bundle;",
        "arguments",
        "",
        "parseArguments",
        "(Landroid/os/Bundle;)V",
        "",
        "includePending",
        "queryPlaylistCollaborators",
        "(Z)V",
        "getCollaboratorsListReadOnly",
        "()V",
        "isHost",
        "()Z",
        "endCollaboration",
        "leaveCollaboration",
        "",
        "socialProfileId",
        "removeCollaborator",
        "(Ljava/lang/String;)V",
        "showQRCode",
        "socialProfileid",
        "approve",
        "actOnCollabRequest",
        "(Ljava/lang/String;Z)V",
        "showShareLink",
        "newVal",
        "LNj/r0;",
        "changeInvitationType",
        "(Z)LNj/r0;",
        "resetCollabLinkAndShowShareLink",
        "isSelfProfile",
        "id",
        "(Ljava/lang/String;)Z",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "it",
        "actOnProfileButtonClick",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V",
        "onCleared",
        "Landroid/content/Context;",
        "context",
        "",
        "modelId",
        "",
        "position",
        "Lcom/apple/android/music/commerce/fragments/b$c;",
        "getRemoveCollabDialogBuilder",
        "(Landroid/content/Context;Ljava/lang/Long;Ljava/lang/Integer;)Lcom/apple/android/music/commerce/fragments/b$c;",
        "collaboratorId",
        "getLeaveCollabDialogBuilder",
        "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Long;)Lcom/apple/android/music/commerce/fragments/b$c;",
        "event",
        "postCollabEvent",
        "(I)V",
        "Lcom/apple/android/music/mediaapi/models/SocialProfile;",
        "collaborator",
        "onCollaboratorSelected",
        "(Lcom/apple/android/music/mediaapi/models/SocialProfile;)V",
        "resetCollabInviteURL",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "startListeningCloudServiceEvents",
        "T",
        "Landroidx/lifecycle/H;",
        "value",
        "post",
        "(Landroidx/lifecycle/H;Ljava/lang/Object;)V",
        "set",
        "",
        "collabList",
        "Ljava/util/List;",
        "LAh/b;",
        "entityChangeDisposable",
        "LAh/b;",
        "collaboratorItem",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "getCollaboratorItem",
        "()Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "setCollaboratorItem",
        "isCollaboratorDetailPage",
        "Z",
        "setCollaboratorDetailPage",
        "Lcom/apple/android/music/model/Playlist;",
        "playlistCollectionItemView",
        "Lcom/apple/android/music/model/Playlist;",
        "getPlaylistCollectionItemView",
        "()Lcom/apple/android/music/model/Playlist;",
        "setPlaylistCollectionItemView",
        "(Lcom/apple/android/music/model/Playlist;)V",
        "collabActionsLiveData",
        "Landroidx/lifecycle/H;",
        "getCollabActionsLiveData",
        "()Landroidx/lifecycle/H;",
        "setCollabActionsLiveData",
        "(Landroidx/lifecycle/H;)V",
        "Lr9/d;",
        "endCollabLiveData",
        "getEndCollabLiveData",
        "setEndCollabLiveData",
        "Lr9/g;",
        "leaveCollabLiveData",
        "getLeaveCollabLiveData",
        "setLeaveCollabLiveData",
        "Lr9/h;",
        "removeCollabLiveData",
        "getRemoveCollabLiveData",
        "setRemoveCollabLiveData",
        "swipeProceedUIRefreshLiveData",
        "getSwipeProceedUIRefreshLiveData",
        "setSwipeProceedUIRefreshLiveData",
        "swipeCancelUIRefreshLiveData",
        "getSwipeCancelUIRefreshLiveData",
        "setSwipeCancelUIRefreshLiveData",
        "Lr9/c;",
        "manageCollabLiveData",
        "getManageCollabLiveData",
        "setManageCollabLiveData",
        "collaboratorsListLiveData",
        "getCollaboratorsListLiveData",
        "setCollaboratorsListLiveData",
        "resultBundle",
        "Landroid/os/Bundle;",
        "getResultBundle",
        "()Landroid/os/Bundle;",
        "setResultBundle",
        "collaborationInviteExpiryInMilliSec",
        "Ljava/lang/Long;",
        "Lq9/l;",
        "collaborationImpl",
        "Lq9/l;",
        "",
        "Lkotlin/Pair;",
        "actOnRequestList",
        "getActOnRequestList",
        "()Ljava/util/List;",
        "setActOnRequestList",
        "(Ljava/util/List;)V",
        "currentUserProfileId",
        "Ljava/lang/String;",
        "collaboratorSelectedLiveData",
        "getCollaboratorSelectedLiveData",
        "setCollaboratorSelectedLiveData",
        "Companion",
        "a",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I = 0x8

.field public static final COLLAB_ERROR_MAX_COLLABORATOR:I = 0xc

.field public static final Companion:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$a;

.field public static final REFRESH_DATA:I = 0x8

.field public static final REFRESH_UI:I = 0x7

.field public static final SHOW_END_COLLAB_DIALOG:I = 0x6

.field public static final SHOW_LEAVE_COLLAB_DIALOG:I = 0x4

.field public static final SHOW_LOADER:I = 0x1

.field public static final SHOW_OFFLINE_DIALOG:I = 0xb

.field public static final SHOW_QRCODE:I = 0x9

.field public static final SHOW_REMOVE_COLLAB_DIALOG:I = 0x5

.field public static final SHOW_SHARELINK:I = 0xa

.field private static final TAG:Ljava/lang/String; = "ManageCollabViewModel"


# instance fields
.field private actOnRequestList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ">;>;"
        }
    .end annotation
.end field

.field private collabActionsLiveData:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private collabList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field

.field private final collaborationImpl:Lq9/l;

.field private collaborationInviteExpiryInMilliSec:Ljava/lang/Long;

.field private collaboratorItem:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field private collaboratorSelectedLiveData:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field

.field private collaboratorsListLiveData:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;"
        }
    .end annotation
.end field

.field private currentUserProfileId:Ljava/lang/String;

.field private endCollabLiveData:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Lr9/d;",
            ">;"
        }
    .end annotation
.end field

.field private entityChangeDisposable:LAh/b;

.field private isCollaboratorDetailPage:Z

.field private leaveCollabLiveData:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Lr9/g;",
            ">;"
        }
    .end annotation
.end field

.field private manageCollabLiveData:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Lr9/c;",
            ">;"
        }
    .end annotation
.end field

.field public playlistCollectionItemView:Lcom/apple/android/music/model/Playlist;

.field private removeCollabLiveData:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Lr9/h;",
            ">;"
        }
    .end annotation
.end field

.field private resultBundle:Landroid/os/Bundle;

.field private swipeCancelUIRefreshLiveData:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field private swipeProceedUIRefreshLiveData:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->Companion:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/app/Application;)V
    .locals 2

    .line 1
    const-string v0, "application"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, Landroidx/lifecycle/AndroidViewModel;-><init>(Landroid/app/Application;)V

    .line 7
    .line 8
    .line 9
    new-instance p1, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 10
    .line 11
    invoke-direct {p1}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->collabActionsLiveData:Landroidx/lifecycle/H;

    .line 15
    .line 16
    new-instance p1, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 17
    .line 18
    invoke-direct {p1}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->endCollabLiveData:Landroidx/lifecycle/H;

    .line 22
    .line 23
    new-instance p1, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 24
    .line 25
    invoke-direct {p1}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->leaveCollabLiveData:Landroidx/lifecycle/H;

    .line 29
    .line 30
    new-instance p1, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 31
    .line 32
    invoke-direct {p1}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;-><init>()V

    .line 33
    .line 34
    .line 35
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->removeCollabLiveData:Landroidx/lifecycle/H;

    .line 36
    .line 37
    new-instance p1, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 38
    .line 39
    invoke-direct {p1}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;-><init>()V

    .line 40
    .line 41
    .line 42
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->swipeProceedUIRefreshLiveData:Landroidx/lifecycle/H;

    .line 43
    .line 44
    new-instance p1, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 45
    .line 46
    invoke-direct {p1}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;-><init>()V

    .line 47
    .line 48
    .line 49
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->swipeCancelUIRefreshLiveData:Landroidx/lifecycle/H;

    .line 50
    .line 51
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 52
    .line 53
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 54
    .line 55
    .line 56
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->manageCollabLiveData:Landroidx/lifecycle/H;

    .line 57
    .line 58
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 59
    .line 60
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 61
    .line 62
    .line 63
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->collaboratorsListLiveData:Landroidx/lifecycle/H;

    .line 64
    .line 65
    const-wide/16 v0, 0x0

    .line 66
    .line 67
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->collaborationInviteExpiryInMilliSec:Ljava/lang/Long;

    .line 72
    .line 73
    new-instance p1, Lq9/l;

    .line 74
    .line 75
    invoke-direct {p1}, Lq9/l;-><init>()V

    .line 76
    .line 77
    .line 78
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->collaborationImpl:Lq9/l;

    .line 79
    .line 80
    new-instance p1, Ljava/util/ArrayList;

    .line 81
    .line 82
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 83
    .line 84
    .line 85
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->actOnRequestList:Ljava/util/List;

    .line 86
    .line 87
    new-instance p1, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 88
    .line 89
    invoke-direct {p1}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;-><init>()V

    .line 90
    .line 91
    .line 92
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->collaboratorSelectedLiveData:Landroidx/lifecycle/H;

    .line 93
    .line 94
    return-void
.end method

.method public static synthetic a(Ljava/lang/Long;Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getLeaveCollabDialogBuilder$lambda$8(Ljava/lang/Long;Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$getCollabList$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->collabList:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getCollaborationImpl$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;)Lq9/l;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->collaborationImpl:Lq9/l;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$post(Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;Landroidx/lifecycle/H;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->post(Landroidx/lifecycle/H;Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$resetCollabInviteURL(Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->resetCollabInviteURL(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$set(Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;Landroidx/lifecycle/H;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->set(Landroidx/lifecycle/H;Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$setCollabList$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;Ljava/util/List;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->collabList:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public static synthetic b(Ljava/lang/Long;Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getRemoveCollabDialogBuilder$lambda$4(Ljava/lang/Long;Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/Integer;Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getRemoveCollabDialogBuilder$lambda$6(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/Integer;Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(Ljava/lang/String;Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getLeaveCollabDialogBuilder$lambda$9(Ljava/lang/String;Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final getLeaveCollabDialogBuilder$lambda$8(Ljava/lang/Long;Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;Landroid/view/View;)V
    .locals 2

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Number;->longValue()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    iget-object p0, p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->swipeCancelUIRefreshLiveData:Landroidx/lifecycle/H;

    .line 8
    .line 9
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->post(Landroidx/lifecycle/H;Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method private static final getLeaveCollabDialogBuilder$lambda$9(Ljava/lang/String;Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->leaveCollaboration()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic getRemoveCollabDialogBuilder$default(Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;Landroid/content/Context;Ljava/lang/Long;Ljava/lang/Integer;ILjava/lang/Object;)Lcom/apple/android/music/commerce/fragments/b$c;
    .locals 1

    .line 1
    and-int/lit8 p5, p4, 0x2

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p5, :cond_0

    .line 5
    .line 6
    move-object p2, v0

    .line 7
    :cond_0
    and-int/lit8 p4, p4, 0x4

    .line 8
    .line 9
    if-eqz p4, :cond_1

    .line 10
    .line 11
    move-object p3, v0

    .line 12
    :cond_1
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getRemoveCollabDialogBuilder(Landroid/content/Context;Ljava/lang/Long;Ljava/lang/Integer;)Lcom/apple/android/music/commerce/fragments/b$c;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method private static final getRemoveCollabDialogBuilder$lambda$4(Ljava/lang/Long;Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;Landroid/view/View;)V
    .locals 2

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Number;->longValue()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    iget-object p0, p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->swipeCancelUIRefreshLiveData:Landroidx/lifecycle/H;

    .line 8
    .line 9
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->post(Landroidx/lifecycle/H;Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method private static final getRemoveCollabDialogBuilder$lambda$6(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/Integer;Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;Landroid/view/View;)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    :cond_0
    if-eqz p1, :cond_1

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    iget-object p3, p2, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->swipeProceedUIRefreshLiveData:Landroidx/lifecycle/H;

    .line 13
    .line 14
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-direct {p2, p3, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->post(Landroidx/lifecycle/H;Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    :cond_1
    if-eqz p0, :cond_2

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    goto :goto_0

    .line 28
    :cond_2
    const/4 p0, 0x0

    .line 29
    :goto_0
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p2, p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->removeCollaborator(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method private final post(Landroidx/lifecycle/H;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/lifecycle/H<",
            "TT;>;TT;)V"
        }
    .end annotation

    .line 1
    const-string p0, "null cannot be cast to non-null type androidx.lifecycle.MutableLiveData<T of com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.post>"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    check-cast p1, Landroidx/lifecycle/MutableLiveData;

    .line 7
    .line 8
    invoke-virtual {p1, p2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public static synthetic queryPlaylistCollaborators$default(Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;ZILjava/lang/Object;)V
    .locals 0

    .line 1
    const/4 p3, 0x1

    .line 2
    and-int/2addr p2, p3

    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    move p1, p3

    .line 6
    :cond_0
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->queryPlaylistCollaborators(Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private final resetCollabInviteURL(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$l;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$l;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$l;->d:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$l;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$l;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$l;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$l;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$l;->d:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$l;->a:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 37
    .line 38
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->collaborationImpl:Lq9/l;

    .line 54
    .line 55
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getPlaylistCollectionItemView()Lcom/apple/android/music/model/Playlist;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    invoke-virtual {v2}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 60
    .line 61
    .line 62
    move-result-wide v4

    .line 63
    iput-object p0, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$l;->a:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 64
    .line 65
    iput v3, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$l;->d:I

    .line 66
    .line 67
    invoke-virtual {p1, v4, v5, v0}, Lq9/l;->j(JLgi/c;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    if-ne p1, v1, :cond_3

    .line 72
    .line 73
    return-object v1

    .line 74
    :cond_3
    :goto_1
    check-cast p1, Lr9/i;

    .line 75
    .line 76
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    iget-object v0, p1, Lr9/i;->a:Lcom/apple/android/music/mediaapi/models/Error;

    .line 80
    .line 81
    if-nez v0, :cond_5

    .line 82
    .line 83
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getPlaylistCollectionItemView()Lcom/apple/android/music/model/Playlist;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    iget-object v1, p1, Lr9/i;->b:Ljava/lang/String;

    .line 88
    .line 89
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setCollaborationInviteUrl(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    iget-object p1, p1, Lr9/i;->c:Ljava/lang/Long;

    .line 93
    .line 94
    if-eqz p1, :cond_4

    .line 95
    .line 96
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 97
    .line 98
    .line 99
    move-result-wide v0

    .line 100
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getPlaylistCollectionItemView()Lcom/apple/android/music/model/Playlist;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    invoke-virtual {p1, v0, v1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setCollaborationInviteExpiry(J)V

    .line 105
    .line 106
    .line 107
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getPlaylistCollectionItemView()Lcom/apple/android/music/model/Playlist;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    invoke-virtual {p0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->getCollaborationInviteUrl()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    :cond_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 115
    .line 116
    return-object p0
.end method

.method private final set(Landroidx/lifecycle/H;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/lifecycle/H<",
            "TT;>;TT;)V"
        }
    .end annotation

    .line 1
    const-string p0, "null cannot be cast to non-null type androidx.lifecycle.MutableLiveData<T of com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.set>"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    check-cast p1, Landroidx/lifecycle/MutableLiveData;

    .line 7
    .line 8
    invoke-virtual {p1, p2}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private final startListeningCloudServiceEvents()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 15
    .line 16
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    iget-object v0, v0, Lcom/apple/android/medialibrary/library/a;->s:LXh/b;

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Lzh/i;->i(Lzh/l;)LKh/p;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$o;

    .line 27
    .line 28
    invoke-direct {v1, p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$o;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;)V

    .line 29
    .line 30
    .line 31
    new-instance v2, Lcom/apple/android/music/common/D0;

    .line 32
    .line 33
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v2}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    invoke-virtual {v0, v1, v2}, Lzh/i;->j(LDh/e;LDh/e;)LHh/i;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->entityChangeDisposable:LAh/b;

    .line 45
    .line 46
    :cond_0
    return-void
.end method


# virtual methods
.method public final actOnCollabRequest(Ljava/lang/String;Z)V
    .locals 2

    .line 1
    const-string v0, "socialProfileid"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lkotlin/Pair;

    .line 7
    .line 8
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    invoke-direct {v0, p1, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    filled-new-array {v0}, [Lkotlin/Pair;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->collabActionsLiveData:Landroidx/lifecycle/H;

    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-direct {p0, p2, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->post(Landroidx/lifecycle/H;Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$b;

    .line 34
    .line 35
    const/4 v1, 0x0

    .line 36
    invoke-direct {v0, p0, p1, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$b;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;[Lkotlin/Pair;Lkotlin/coroutines/Continuation;)V

    .line 37
    .line 38
    .line 39
    const/4 p0, 0x3

    .line 40
    invoke-static {p2, v1, v1, v0, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public final actOnProfileButtonClick(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 4

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    instance-of v0, p1, Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sget-object v1, LNj/D$a;->a:LNj/D$a;

    .line 12
    .line 13
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$c;

    .line 14
    .line 15
    invoke-direct {v2, v1}, Lei/a;-><init>(Lei/e$b;)V

    .line 16
    .line 17
    .line 18
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$d;

    .line 19
    .line 20
    const/4 v3, 0x0

    .line 21
    invoke-direct {v1, p1, p0, v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$d;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;Lkotlin/coroutines/Continuation;)V

    .line 22
    .line 23
    .line 24
    const/4 p0, 0x2

    .line 25
    invoke-static {v0, v2, v3, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method public final changeInvitationType(Z)LNj/r0;
    .locals 3

    .line 1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$e;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, p1, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$e;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;ZLkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x3

    .line 12
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public final endCollaboration()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getPlaylistCollectionItemView()Lcom/apple/android/music/model/Playlist;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->collabActionsLiveData:Landroidx/lifecycle/H;

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-direct {p0, v0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->post(Landroidx/lifecycle/H;Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$f;

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$f;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;Lkotlin/coroutines/Continuation;)V

    .line 26
    .line 27
    .line 28
    const/4 p0, 0x3

    .line 29
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public final getActOnRequestList()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->actOnRequestList:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getCollabActionsLiveData()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->collabActionsLiveData:Landroidx/lifecycle/H;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getCollaboratorItem()Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->collaboratorItem:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getCollaboratorSelectedLiveData()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->collaboratorSelectedLiveData:Landroidx/lifecycle/H;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getCollaboratorsListLiveData()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->collaboratorsListLiveData:Landroidx/lifecycle/H;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getCollaboratorsListReadOnly()V
    .locals 3

    .line 1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$g;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$g;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;Lkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x3

    .line 12
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final getEndCollabLiveData()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lr9/d;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->endCollabLiveData:Landroidx/lifecycle/H;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getLeaveCollabDialogBuilder(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Long;)Lcom/apple/android/music/commerce/fragments/b$c;
    .locals 5

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/util/ArrayList;

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 10
    .line 11
    .line 12
    new-instance v1, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 13
    .line 14
    const v2, 0x7f140295

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    new-instance v3, LOa/b;

    .line 22
    .line 23
    const/4 v4, 0x1

    .line 24
    invoke-direct {v3, p3, v4, p0}, LOa/b;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    invoke-direct {v1, v2, v3}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    new-instance p3, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 34
    .line 35
    const v1, 0x7f140348

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/k;

    .line 43
    .line 44
    const/4 v3, 0x0

    .line 45
    invoke-direct {v2, p2, v3, p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/k;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    invoke-direct {p3, v1, v2}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 49
    .line 50
    .line 51
    invoke-static {v0, p3}, LI6/P;->d(Ljava/util/ArrayList;Lcom/apple/android/music/commerce/fragments/b$d;)Lcom/apple/android/music/commerce/fragments/b$c;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    const p2, 0x7f1405d0

    .line 56
    .line 57
    .line 58
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    iput-object p2, p0, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 63
    .line 64
    const p2, 0x7f1405cf

    .line 65
    .line 66
    .line 67
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    iput-object p1, p0, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 72
    .line 73
    iput-object v0, p0, Lcom/apple/android/music/commerce/fragments/b$c;->c:Ljava/util/ArrayList;

    .line 74
    .line 75
    return-object p0
.end method

.method public final getLeaveCollabLiveData()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lr9/g;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->leaveCollabLiveData:Landroidx/lifecycle/H;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getManageCollabLiveData()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lr9/c;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->manageCollabLiveData:Landroidx/lifecycle/H;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPlaylistCollectionItemView()Lcom/apple/android/music/model/Playlist;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->playlistCollectionItemView:Lcom/apple/android/music/model/Playlist;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string p0, "playlistCollectionItemView"

    .line 7
    .line 8
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    throw p0
.end method

.method public final getRemoveCollabDialogBuilder(Landroid/content/Context;Ljava/lang/Long;Ljava/lang/Integer;)Lcom/apple/android/music/commerce/fragments/b$c;
    .locals 4

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/util/ArrayList;

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 10
    .line 11
    .line 12
    new-instance v1, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 13
    .line 14
    const v2, 0x7f140295

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/viewmodel/l;

    .line 22
    .line 23
    invoke-direct {v3, p2, p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/l;-><init>(Ljava/lang/Long;Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;)V

    .line 24
    .line 25
    .line 26
    invoke-direct {v1, v2, v3}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    if-nez p3, :cond_0

    .line 33
    .line 34
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->collaboratorItem:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->manageCollabLiveData:Landroidx/lifecycle/H;

    .line 38
    .line 39
    invoke-virtual {p2}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    check-cast p2, Lr9/c;

    .line 44
    .line 45
    if-eqz p2, :cond_1

    .line 46
    .line 47
    iget-object p2, p2, Lr9/c;->a:Ljava/util/ArrayList;

    .line 48
    .line 49
    if-eqz p2, :cond_1

    .line 50
    .line 51
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    invoke-static {v1, p2}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    check-cast p2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_1
    const/4 p2, 0x0

    .line 63
    :goto_0
    new-instance v1, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 64
    .line 65
    const v2, 0x7f140349

    .line 66
    .line 67
    .line 68
    invoke-virtual {p1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/viewmodel/m;

    .line 73
    .line 74
    invoke-direct {v3, p2, p3, p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/m;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/Integer;Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;)V

    .line 75
    .line 76
    .line 77
    invoke-direct {v1, v2, v3}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 78
    .line 79
    .line 80
    invoke-static {v0, v1}, LI6/P;->d(Ljava/util/ArrayList;Lcom/apple/android/music/commerce/fragments/b$d;)Lcom/apple/android/music/commerce/fragments/b$c;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    const p2, 0x7f140873

    .line 85
    .line 86
    .line 87
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p2

    .line 91
    iput-object p2, p0, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 92
    .line 93
    const p2, 0x7f140872

    .line 94
    .line 95
    .line 96
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    iput-object p1, p0, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 101
    .line 102
    iput-object v0, p0, Lcom/apple/android/music/commerce/fragments/b$c;->c:Ljava/util/ArrayList;

    .line 103
    .line 104
    return-object p0
.end method

.method public final getRemoveCollabLiveData()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lr9/h;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->removeCollabLiveData:Landroidx/lifecycle/H;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getResultBundle()Landroid/os/Bundle;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->resultBundle:Landroid/os/Bundle;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSwipeCancelUIRefreshLiveData()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->swipeCancelUIRefreshLiveData:Landroidx/lifecycle/H;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSwipeProceedUIRefreshLiveData()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->swipeProceedUIRefreshLiveData:Landroidx/lifecycle/H;

    .line 2
    .line 3
    return-object p0
.end method

.method public final isCollaboratorDetailPage()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->isCollaboratorDetailPage:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isHost()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getPlaylistCollectionItemView()Lcom/apple/android/music/model/Playlist;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->isOwner()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getPlaylistCollectionItemView()Lcom/apple/android/music/model/Playlist;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->isCollaborative()Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    if-eqz p0, :cond_0

    .line 20
    .line 21
    const/4 p0, 0x1

    .line 22
    return p0

    .line 23
    :cond_0
    const/4 p0, 0x0

    .line 24
    return p0
.end method

.method public final isSelfProfile()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->collaboratorItem:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    if-eqz v0, :cond_1

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->currentUserProfileId:Ljava/lang/String;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p0

    return p0

    :cond_1
    const/4 p0, 0x1

    return p0
.end method

.method public final isSelfProfile(Ljava/lang/String;)Z
    .locals 0

    .line 3
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->currentUserProfileId:Ljava/lang/String;

    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p0

    return p0
.end method

.method public final leaveCollaboration()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getPlaylistCollectionItemView()Lcom/apple/android/music/model/Playlist;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->collabActionsLiveData:Landroidx/lifecycle/H;

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-direct {p0, v0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->post(Landroidx/lifecycle/H;Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$h;

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$h;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;Lkotlin/coroutines/Continuation;)V

    .line 26
    .line 27
    .line 28
    const/4 p0, 0x3

    .line 29
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public onCleared()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroidx/lifecycle/b0;->onCleared()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->entityChangeDisposable:LAh/b;

    .line 5
    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    invoke-interface {p0}, LAh/b;->dispose()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final onCollaboratorSelected(Lcom/apple/android/music/mediaapi/models/SocialProfile;)V
    .locals 1

    .line 1
    const-string v0, "collaborator"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->collaboratorSelectedLiveData:Landroidx/lifecycle/H;

    .line 7
    .line 8
    invoke-direct {p0, v0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->post(Landroidx/lifecycle/H;Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final parseArguments(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    const-string v1, "mediaentity_item_collaborator"

    .line 5
    .line 6
    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object v1, v0

    .line 12
    :goto_0
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 13
    .line 14
    iput-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->collaboratorItem:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 15
    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    const/4 v1, 0x0

    .line 21
    :goto_1
    iput-boolean v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->isCollaboratorDetailPage:Z

    .line 22
    .line 23
    sget-object v1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 24
    .line 25
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 26
    .line 27
    .line 28
    invoke-static {}, LXa/c;->c()Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/model/UserProfile;->getSocialProfileId()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    goto :goto_2

    .line 39
    :cond_2
    move-object v1, v0

    .line 40
    :goto_2
    iput-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->currentUserProfileId:Ljava/lang/String;

    .line 41
    .line 42
    if-eqz p1, :cond_3

    .line 43
    .line 44
    const-string v1, "collection_item_view"

    .line 45
    .line 46
    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    goto :goto_3

    .line 51
    :cond_3
    move-object p1, v0

    .line 52
    :goto_3
    instance-of v1, p1, Lcom/apple/android/music/model/Playlist;

    .line 53
    .line 54
    if-eqz v1, :cond_4

    .line 55
    .line 56
    move-object v0, p1

    .line 57
    check-cast v0, Lcom/apple/android/music/model/Playlist;

    .line 58
    .line 59
    :cond_4
    if-eqz v0, :cond_5

    .line 60
    .line 61
    invoke-virtual {p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->setPlaylistCollectionItemView(Lcom/apple/android/music/model/Playlist;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getPlaylistCollectionItemView()Lcom/apple/android/music/model/Playlist;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-virtual {p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->getCollaborationInviteExpiry()J

    .line 69
    .line 70
    .line 71
    move-result-wide v0

    .line 72
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->collaborationInviteExpiryInMilliSec:Ljava/lang/Long;

    .line 77
    .line 78
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getPlaylistCollectionItemView()Lcom/apple/android/music/model/Playlist;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    invoke-virtual {p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->getCollaborationInviteUrl()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->startListeningCloudServiceEvents()V

    .line 86
    .line 87
    .line 88
    return-void

    .line 89
    :cond_5
    new-instance p0, Ljava/lang/RuntimeException;

    .line 90
    .line 91
    const-string p1, "No pl passed in!"

    .line 92
    .line 93
    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    throw p0
.end method

.method public final postCollabEvent(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->collabActionsLiveData:Landroidx/lifecycle/H;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {p0, v0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->post(Landroidx/lifecycle/H;Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final queryPlaylistCollaborators(Z)V
    .locals 4

    .line 1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, LNj/D$a;->a:LNj/D$a;

    .line 6
    .line 7
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$i;

    .line 8
    .line 9
    invoke-direct {v2, v1}, Lei/a;-><init>(Lei/e$b;)V

    .line 10
    .line 11
    .line 12
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$j;

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    invoke-direct {v1, p0, p1, v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$j;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;ZLkotlin/coroutines/Continuation;)V

    .line 16
    .line 17
    .line 18
    const/4 p0, 0x2

    .line 19
    invoke-static {v0, v2, v3, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final removeCollaborator(Ljava/lang/String;)V
    .locals 3

    .line 1
    const-string v0, "socialProfileId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getPlaylistCollectionItemView()Lcom/apple/android/music/model/Playlist;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->collabActionsLiveData:Landroidx/lifecycle/H;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-direct {p0, v0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->post(Landroidx/lifecycle/H;Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$k;

    .line 28
    .line 29
    const/4 v2, 0x0

    .line 30
    invoke-direct {v1, p0, p1, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$k;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 31
    .line 32
    .line 33
    const/4 p0, 0x3

    .line 34
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public final resetCollabLinkAndShowShareLink()V
    .locals 3

    .line 1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$m;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$m;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;Lkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x3

    .line 12
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final setActOnRequestList(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->actOnRequestList:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method

.method public final setCollabActionsLiveData(Landroidx/lifecycle/H;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->collabActionsLiveData:Landroidx/lifecycle/H;

    .line 7
    .line 8
    return-void
.end method

.method public final setCollaboratorDetailPage(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->isCollaboratorDetailPage:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setCollaboratorItem(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->collaboratorItem:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-void
.end method

.method public final setCollaboratorSelectedLiveData(Landroidx/lifecycle/H;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->collaboratorSelectedLiveData:Landroidx/lifecycle/H;

    .line 7
    .line 8
    return-void
.end method

.method public final setCollaboratorsListLiveData(Landroidx/lifecycle/H;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/H<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->collaboratorsListLiveData:Landroidx/lifecycle/H;

    .line 7
    .line 8
    return-void
.end method

.method public final setEndCollabLiveData(Landroidx/lifecycle/H;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/H<",
            "Lr9/d;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->endCollabLiveData:Landroidx/lifecycle/H;

    .line 7
    .line 8
    return-void
.end method

.method public final setLeaveCollabLiveData(Landroidx/lifecycle/H;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/H<",
            "Lr9/g;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->leaveCollabLiveData:Landroidx/lifecycle/H;

    .line 7
    .line 8
    return-void
.end method

.method public final setManageCollabLiveData(Landroidx/lifecycle/H;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/H<",
            "Lr9/c;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->manageCollabLiveData:Landroidx/lifecycle/H;

    .line 7
    .line 8
    return-void
.end method

.method public final setPlaylistCollectionItemView(Lcom/apple/android/music/model/Playlist;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->playlistCollectionItemView:Lcom/apple/android/music/model/Playlist;

    .line 7
    .line 8
    return-void
.end method

.method public final setRemoveCollabLiveData(Landroidx/lifecycle/H;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/H<",
            "Lr9/h;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->removeCollabLiveData:Landroidx/lifecycle/H;

    .line 7
    .line 8
    return-void
.end method

.method public final setResultBundle(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->resultBundle:Landroid/os/Bundle;

    .line 2
    .line 3
    return-void
.end method

.method public final setSwipeCancelUIRefreshLiveData(Landroidx/lifecycle/H;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Long;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->swipeCancelUIRefreshLiveData:Landroidx/lifecycle/H;

    .line 7
    .line 8
    return-void
.end method

.method public final setSwipeProceedUIRefreshLiveData(Landroidx/lifecycle/H;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->swipeProceedUIRefreshLiveData:Landroidx/lifecycle/H;

    .line 7
    .line 8
    return-void
.end method

.method public final showQRCode()V
    .locals 3

    .line 1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$n;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$n;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;Lkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x3

    .line 12
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final showShareLink()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->collabActionsLiveData:Landroidx/lifecycle/H;

    .line 2
    .line 3
    const/16 v1, 0xa

    .line 4
    .line 5
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-direct {p0, v0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->post(Landroidx/lifecycle/H;Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
