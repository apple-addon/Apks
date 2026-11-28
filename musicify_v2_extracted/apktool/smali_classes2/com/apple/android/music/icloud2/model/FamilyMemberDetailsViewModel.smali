.class public final Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;
.super Landroidx/lifecycle/AndroidViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$a;,
        Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$b;,
        Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;,
        Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$d;,
        Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e;,
        Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$f;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00a8\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010\t\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\r\u0008\u0007\u0018\u0000 `2\u00020\u0001:\u0005abcdeB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0015\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\n0\tH\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u001d\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000e\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u001d\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0014J%\u0010\u0018\u001a\u0008\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0016H\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u001f\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u0016H\u0002\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ!\u0010\u001f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0016H\u0002\u00a2\u0006\u0004\u0008\u001f\u0010\u001eJ\u001f\u0010$\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"H\u0002\u00a2\u0006\u0004\u0008$\u0010%J\u0017\u0010&\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"H\u0002\u00a2\u0006\u0004\u0008&\u0010\'J\u0017\u0010*\u001a\u00020\u00062\u0008\u0010)\u001a\u0004\u0018\u00010(\u00a2\u0006\u0004\u0008*\u0010+J%\u0010/\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020\u0016\u00a2\u0006\u0004\u0008/\u00100J\r\u00101\u001a\u00020\u0006\u00a2\u0006\u0004\u00081\u0010\u0008J\u001d\u00104\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"2\u0006\u00103\u001a\u000202\u00a2\u0006\u0004\u00084\u00105J]\u0010>\u001a\u0008\u0012\u0004\u0012\u00020=0\t2\u000c\u00106\u001a\u0008\u0012\u0004\u0012\u00020\n0\t2\u0018\u00108\u001a\u0014\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0006072\u0012\u0010:\u001a\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020\u0006092\u000c\u0010<\u001a\u0008\u0012\u0004\u0012\u00020\u00060;\u00a2\u0006\u0004\u0008>\u0010?R\u0017\u0010A\u001a\u00020@8\u0006\u00a2\u0006\u000c\n\u0004\u0008A\u0010B\u001a\u0004\u0008C\u0010DR\u001a\u0010G\u001a\u0008\u0012\u0004\u0012\u00020F0E8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008G\u0010HR\u001d\u0010J\u001a\u0008\u0012\u0004\u0012\u00020F0I8\u0006\u00a2\u0006\u000c\n\u0004\u0008J\u0010K\u001a\u0004\u0008L\u0010MR\u001a\u0010N\u001a\u0008\u0012\u0004\u0012\u00020\u00160E8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008N\u0010HR\u001d\u0010O\u001a\u0008\u0012\u0004\u0012\u00020\u00160I8\u0006\u00a2\u0006\u000c\n\u0004\u0008O\u0010K\u001a\u0004\u0008P\u0010MR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010QR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010RR\u0016\u0010T\u001a\u00020S8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008T\u0010UR\u0016\u0010V\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008V\u0010WR\u0016\u0010X\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008X\u0010WR\u0018\u0010Z\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008Z\u0010[R\u0018\u0010\\\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\\\u0010]R\u0014\u0010^\u001a\u00020\u00168BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008^\u0010_\u00a8\u0006f"
    }
    d2 = {
        "Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;",
        "Landroidx/lifecycle/AndroidViewModel;",
        "Landroid/app/Application;",
        "application",
        "<init>",
        "(Landroid/app/Application;)V",
        "",
        "rebuildRows",
        "()V",
        "",
        "Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e;",
        "buildRows",
        "()Ljava/util/List;",
        "Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;",
        "invitation",
        "buildInvitationRows",
        "(Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;)Ljava/util/List;",
        "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;",
        "member",
        "buildMemberRows",
        "(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;)Ljava/util/List;",
        "organizerRows",
        "",
        "isSelf",
        "nonOrganizerRows",
        "(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;Z)Ljava/util/List;",
        "sharePurchasesRow",
        "(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;)Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e;",
        "editable",
        "parentGuardianRow",
        "(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;Z)Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e;",
        "leaveFamilyRow",
        "Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;",
        "response",
        "Lcom/apple/android/music/common/viewmodel/FamilyViewModel;",
        "familyViewModel",
        "onMemberUpdated",
        "(Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)V",
        "onActionComplete",
        "(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)V",
        "Landroid/os/Bundle;",
        "arguments",
        "initialize",
        "(Landroid/os/Bundle;)V",
        "Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$d;",
        "toggle",
        "isChecked",
        "setToggle",
        "(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$d;Z)V",
        "onRequestFailed",
        "Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$b;",
        "action",
        "performAction",
        "(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$b;)V",
        "rows",
        "Lkotlin/Function2;",
        "onToggle",
        "Lkotlin/Function1;",
        "onAction",
        "Lkotlin/Function0;",
        "onLearnMore",
        "Lcom/apple/android/music/settings2/model/b;",
        "getPreferenceItems",
        "(Ljava/util/List;Loi/p;Loi/l;Loi/a;)Ljava/util/List;",
        "Lja/E0;",
        "settingsManager",
        "Lja/E0;",
        "getSettingsManager",
        "()Lja/E0;",
        "LQj/j0;",
        "Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;",
        "_state",
        "LQj/j0;",
        "LQj/x0;",
        "state",
        "LQj/x0;",
        "getState",
        "()LQj/x0;",
        "_finished",
        "finished",
        "getFinished",
        "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;",
        "Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;",
        "",
        "organizerDsid",
        "J",
        "familyHasChild",
        "Z",
        "isRestrictedAccount",
        "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;",
        "viewerClassification",
        "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;",
        "pendingToggle",
        "Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$d;",
        "isOrganizer",
        "()Z",
        "Companion",
        "d",
        "e",
        "b",
        "c",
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

.field public static final Companion:Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$a;

.field private static final TAG:Ljava/lang/String; = "FamilyMemberDetailsViewModel"


# instance fields
.field private final _finished:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final _state:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;",
            ">;"
        }
    .end annotation
.end field

.field private familyHasChild:Z

.field private final finished:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private invitation:Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;

.field private isRestrictedAccount:Z

.field private member:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;

.field private organizerDsid:J

.field private pendingToggle:Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$d;

.field private final settingsManager:Lja/E0;

.field private final state:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;",
            ">;"
        }
    .end annotation
.end field

.field private viewerClassification:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->Companion:Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/app/Application;)V
    .locals 1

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
    check-cast p1, Lcom/apple/android/music/AppleMusicApplication;

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/AppleMusicApplication;->e()Lja/E0;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iput-object p1, p0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->settingsManager:Lja/E0;

    .line 16
    .line 17
    new-instance p1, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;

    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    invoke-direct {p1, v0}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;-><init>(I)V

    .line 21
    .line 22
    .line 23
    invoke-static {p1}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iput-object p1, p0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->_state:LQj/j0;

    .line 28
    .line 29
    invoke-static {p1}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    iput-object p1, p0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->state:LQj/x0;

    .line 34
    .line 35
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 36
    .line 37
    invoke-static {p1}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    iput-object p1, p0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->_finished:LQj/j0;

    .line 42
    .line 43
    invoke-static {p1}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    iput-object p1, p0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->finished:LQj/x0;

    .line 48
    .line 49
    return-void
.end method

.method public static synthetic a(Loi/p;Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$e;Z)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->getPreferenceItems$lambda$23$lambda$21(Loi/p;Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e;Z)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getInvitation$p(Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;)Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->invitation:Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getMember$p(Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;)Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->member:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$get_state$p(Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;)LQj/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->_state:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$onActionComplete(Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->onActionComplete(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$onMemberUpdated(Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->onMemberUpdated(Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Loi/l;Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$a;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->getPreferenceItems$lambda$23$lambda$22(Loi/l;Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final buildInvitationRows(Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;",
            ")",
            "Ljava/util/List<",
            "Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;->getMembershipStatus()Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberStatus;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    const/4 v0, -0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    sget-object v1, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$f;->a:[I

    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    aget v0, v1, v0

    .line 24
    .line 25
    :goto_0
    const/4 v1, 0x1

    .line 26
    if-eq v0, v1, :cond_3

    .line 27
    .line 28
    const/4 v1, 0x2

    .line 29
    if-eq v0, v1, :cond_2

    .line 30
    .line 31
    const/4 v1, 0x3

    .line 32
    if-eq v0, v1, :cond_1

    .line 33
    .line 34
    const/4 p1, 0x0

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;->getEmail()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    const v0, 0x7f14053a

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0, v0, p1}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    goto :goto_1

    .line 52
    :cond_2
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;->getEmail()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    const v0, 0x7f140539

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0, v0, p1}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    goto :goto_1

    .line 68
    :cond_3
    const p1, 0x7f140538

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    :goto_1
    invoke-static {}, LBd/c;->i()Lci/b;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    if-eqz p1, :cond_4

    .line 80
    .line 81
    new-instance v1, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$b;

    .line 82
    .line 83
    invoke-direct {v1, p1}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$b;-><init>(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0, v1}, Lci/b;->add(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    :cond_4
    new-instance p1, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$a;

    .line 90
    .line 91
    const v1, 0x7f140549

    .line 92
    .line 93
    .line 94
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    const-string v2, "getString(...)"

    .line 99
    .line 100
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    sget-object v3, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$b;->RESEND_INVITE:Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$b;

    .line 104
    .line 105
    const/16 v4, 0xc

    .line 106
    .line 107
    invoke-direct {p1, v1, v3, v4}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$a;-><init>(Ljava/lang/String;Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$b;I)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v0, p1}, Lci/b;->add(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    new-instance p1, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$a;

    .line 114
    .line 115
    const v1, 0x7f140548

    .line 116
    .line 117
    .line 118
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    sget-object v1, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$b;->REMOVE_INVITE:Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$b;

    .line 126
    .line 127
    const/16 v2, 0x8

    .line 128
    .line 129
    invoke-direct {p1, p0, v1, v2}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$a;-><init>(Ljava/lang/String;Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$b;I)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v0, p1}, Lci/b;->add(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    invoke-static {v0}, LBd/c;->d(Lci/b;)Lci/b;

    .line 136
    .line 137
    .line 138
    move-result-object p0

    .line 139
    return-object p0
.end method

.method private final buildMemberRows(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;)Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;",
            ")",
            "Ljava/util/List<",
            "Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {}, LJ3/F;->b()J

    .line 10
    .line 11
    .line 12
    move-result-wide v1

    .line 13
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->getDsid()J

    .line 14
    .line 15
    .line 16
    move-result-wide v3

    .line 17
    cmp-long v1, v3, v1

    .line 18
    .line 19
    if-nez v1, :cond_0

    .line 20
    .line 21
    const/4 v1, 0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v1, 0x0

    .line 24
    :goto_0
    invoke-static {}, LBd/c;->i()Lci/b;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    new-instance v3, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$b;

    .line 29
    .line 30
    const v4, 0x7f140b28

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    const-string v5, "getString(...)"

    .line 38
    .line 39
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    const v5, 0x7f14043c

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-direct {v3, v4, v0}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v2, v3}, Lci/b;->add(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->getAppleId()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    if-eqz v0, :cond_1

    .line 60
    .line 61
    new-instance v3, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$b;

    .line 62
    .line 63
    invoke-direct {v3, v0}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$b;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v2, v3}, Lci/b;->add(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    :cond_1
    invoke-direct {p0}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->isOrganizer()Z

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    if-eqz v0, :cond_2

    .line 74
    .line 75
    invoke-direct {p0, p1}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->organizerRows(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;)Ljava/util/List;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    check-cast v0, Ljava/util/Collection;

    .line 80
    .line 81
    invoke-virtual {v2, v0}, Lci/b;->addAll(Ljava/util/Collection;)Z

    .line 82
    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_2
    invoke-direct {p0, p1, v1}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->nonOrganizerRows(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;Z)Ljava/util/List;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    check-cast v0, Ljava/util/Collection;

    .line 90
    .line 91
    invoke-virtual {v2, v0}, Lci/b;->addAll(Ljava/util/Collection;)Z

    .line 92
    .line 93
    .line 94
    :goto_1
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->getAgeClassification()Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    sget-object v3, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;->CHILD:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;

    .line 99
    .line 100
    if-eq v0, v3, :cond_3

    .line 101
    .line 102
    invoke-direct {p0, p1, v1}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->leaveFamilyRow(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;Z)Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    if-eqz p0, :cond_3

    .line 107
    .line 108
    invoke-virtual {v2, p0}, Lci/b;->add(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    :cond_3
    invoke-static {v2}, LBd/c;->d(Lci/b;)Lci/b;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    return-object p0
.end method

.method private final buildRows()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->invitation:Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0, v0}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->buildInvitationRows(Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->member:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;

    .line 11
    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_1
    invoke-direct {p0, v0}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->buildMemberRows(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;)Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method private static final getPreferenceItems$lambda$23$lambda$21(Loi/p;Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e;Z)Lkotlin/Unit;
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$e;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$e;->a:Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$d;

    .line 4
    .line 5
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-interface {p0, p1, p2}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 13
    .line 14
    return-object p0
.end method

.method private static final getPreferenceItems$lambda$23$lambda$22(Loi/l;Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e;)Lkotlin/Unit;
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$a;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$a;->b:Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$b;

    .line 4
    .line 5
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    .line 10
    return-object p0
.end method

.method private final isOrganizer()Z
    .locals 4

    .line 1
    invoke-static {}, LJ3/F;->b()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iget-wide v2, p0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->organizerDsid:J

    .line 6
    .line 7
    cmp-long p0, v0, v2

    .line 8
    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    return p0

    .line 13
    :cond_0
    const/4 p0, 0x0

    .line 14
    return p0
.end method

.method private final leaveFamilyRow(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;Z)Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e;
    .locals 7

    .line 1
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-direct {p0}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->isOrganizer()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const-string v2, "getString(...)"

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->getDsid()J

    .line 18
    .line 19
    .line 20
    move-result-wide v3

    .line 21
    iget-wide v5, p0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->organizerDsid:J

    .line 22
    .line 23
    cmp-long p1, v3, v5

    .line 24
    .line 25
    if-nez p1, :cond_0

    .line 26
    .line 27
    new-instance p1, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$a;

    .line 28
    .line 29
    const p2, 0x7f140552

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    invoke-static {p2, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    sget-object v0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$b;->STOP_SHARING:Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$b;

    .line 40
    .line 41
    iget-boolean p0, p0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->familyHasChild:Z

    .line 42
    .line 43
    const/4 v1, 0x1

    .line 44
    xor-int/2addr p0, v1

    .line 45
    invoke-direct {p1, p2, v0, v1, p0}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$a;-><init>(Ljava/lang/String;Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$b;ZZ)V

    .line 46
    .line 47
    .line 48
    return-object p1

    .line 49
    :cond_0
    invoke-direct {p0}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->isOrganizer()Z

    .line 50
    .line 51
    .line 52
    move-result p0

    .line 53
    const/16 p1, 0x8

    .line 54
    .line 55
    if-eqz p0, :cond_1

    .line 56
    .line 57
    new-instance p0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$a;

    .line 58
    .line 59
    const p2, 0x7f140544

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    invoke-static {p2, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    sget-object v0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$b;->REMOVE_FROM_FAMILY:Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$b;

    .line 70
    .line 71
    invoke-direct {p0, p2, v0, p1}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$a;-><init>(Ljava/lang/String;Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$b;I)V

    .line 72
    .line 73
    .line 74
    return-object p0

    .line 75
    :cond_1
    if-eqz p2, :cond_2

    .line 76
    .line 77
    new-instance p0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$a;

    .line 78
    .line 79
    const p2, 0x7f14053f

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    invoke-static {p2, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    sget-object v0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$b;->LEAVE_FAMILY:Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$b;

    .line 90
    .line 91
    invoke-direct {p0, p2, v0, p1}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$a;-><init>(Ljava/lang/String;Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$b;I)V

    .line 92
    .line 93
    .line 94
    return-object p0

    .line 95
    :cond_2
    const/4 p0, 0x0

    .line 96
    return-object p0
.end method

.method private final nonOrganizerRows(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;Z)Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;",
            "Z)",
            "Ljava/util/List<",
            "Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {}, LBd/c;->i()Lci/b;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->getAgeClassification()Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    sget-object v3, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;->ADULT:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;

    .line 18
    .line 19
    if-ne v2, v3, :cond_2

    .line 20
    .line 21
    iget-object v0, p0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->viewerClassification:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;

    .line 22
    .line 23
    const/4 v2, 0x0

    .line 24
    if-ne v0, v3, :cond_1

    .line 25
    .line 26
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->getDsid()J

    .line 27
    .line 28
    .line 29
    move-result-wide v3

    .line 30
    iget-wide v5, p0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->organizerDsid:J

    .line 31
    .line 32
    cmp-long v0, v3, v5

    .line 33
    .line 34
    if-eqz v0, :cond_4

    .line 35
    .line 36
    if-eqz p2, :cond_0

    .line 37
    .line 38
    invoke-direct {p0, p1}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->sharePurchasesRow(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;)Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    if-eqz p2, :cond_0

    .line 43
    .line 44
    invoke-virtual {v1, p2}, Lci/b;->add(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    :cond_0
    invoke-direct {p0, p1, v2}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->parentGuardianRow(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;Z)Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    invoke-virtual {v1, p0}, Lci/b;->add(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    invoke-direct {p0, p1, v2}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->parentGuardianRow(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;Z)Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    invoke-virtual {v1, p0}, Lci/b;->add(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_2
    if-eqz p2, :cond_3

    .line 64
    .line 65
    invoke-direct {p0, p1}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->sharePurchasesRow(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;)Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    if-eqz v2, :cond_3

    .line 70
    .line 71
    invoke-virtual {v1, v2}, Lci/b;->add(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    :cond_3
    iget-object p0, p0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->viewerClassification:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;

    .line 75
    .line 76
    if-eq p0, v3, :cond_4

    .line 77
    .line 78
    if-nez p2, :cond_4

    .line 79
    .line 80
    new-instance p0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$d;

    .line 81
    .line 82
    const p2, 0x7f140b26

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object p2

    .line 89
    const-string v2, "getString(...)"

    .line 90
    .line 91
    invoke-static {p2, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    const v2, 0x7f14043a

    .line 95
    .line 96
    .line 97
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->getHasAskToBuyEnabled()Z

    .line 102
    .line 103
    .line 104
    move-result p1

    .line 105
    invoke-direct {p0, p2, v0, p1}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$d;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v1, p0}, Lci/b;->add(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    :cond_4
    :goto_0
    invoke-static {v1}, LBd/c;->d(Lci/b;)Lci/b;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    return-object p0
.end method

.method private final onActionComplete(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->refreshFamilyMemberDetails()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->_finished:LQj/j0;

    .line 5
    .line 6
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 7
    .line 8
    invoke-interface {p0, p1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private final onMemberUpdated(Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)V
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->pendingToggle:Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$d;

    .line 3
    .line 4
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->getFamilyMembers()Ljava/util/List;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    if-eqz p1, :cond_2

    .line 9
    .line 10
    check-cast p1, Ljava/lang/Iterable;

    .line 11
    .line 12
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    move-object v2, v1

    .line 27
    check-cast v2, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;

    .line 28
    .line 29
    iget-object v3, p0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->member:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;

    .line 30
    .line 31
    if-eqz v3, :cond_0

    .line 32
    .line 33
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->getDsid()J

    .line 34
    .line 35
    .line 36
    move-result-wide v4

    .line 37
    invoke-virtual {v3}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->getDsid()J

    .line 38
    .line 39
    .line 40
    move-result-wide v2

    .line 41
    cmp-long v2, v4, v2

    .line 42
    .line 43
    if-nez v2, :cond_0

    .line 44
    .line 45
    move-object v0, v1

    .line 46
    :cond_1
    check-cast v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;

    .line 47
    .line 48
    :cond_2
    if-nez v0, :cond_3

    .line 49
    .line 50
    iget-object p0, p0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->_finished:LQj/j0;

    .line 51
    .line 52
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 53
    .line 54
    invoke-interface {p0, p1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_3
    iput-object v0, p0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->member:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;

    .line 59
    .line 60
    invoke-direct {p0}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->rebuildRows()V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->refreshFamilyMemberDetails()V

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method private final organizerRows(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;)Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;",
            ")",
            "Ljava/util/List<",
            "Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {}, LBd/c;->i()Lci/b;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->getDsid()J

    .line 14
    .line 15
    .line 16
    move-result-wide v2

    .line 17
    iget-wide v4, p0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->organizerDsid:J

    .line 18
    .line 19
    cmp-long v2, v2, v4

    .line 20
    .line 21
    if-nez v2, :cond_0

    .line 22
    .line 23
    invoke-direct {p0, p1}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->sharePurchasesRow(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;)Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    if-eqz p0, :cond_2

    .line 28
    .line 29
    invoke-virtual {v1, p0}, Lci/b;->add(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->getAgeClassification()Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    sget-object v3, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;->ADULT:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;

    .line 38
    .line 39
    if-ne v2, v3, :cond_1

    .line 40
    .line 41
    const/4 v0, 0x1

    .line 42
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->parentGuardianRow(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;Z)Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    invoke-virtual {v1, p0}, Lci/b;->add(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    new-instance p0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$e;

    .line 51
    .line 52
    sget-object v2, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$d;->ASK_TO_BUY:Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$d;

    .line 53
    .line 54
    const v3, 0x7f140b26

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    const-string v4, "getString(...)"

    .line 62
    .line 63
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    const v5, 0x7f14043a

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v5

    .line 73
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->getHasAskToBuyEnabled()Z

    .line 74
    .line 75
    .line 76
    move-result v6

    .line 77
    invoke-direct {p0, v2, v3, v5, v6}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$e;-><init>(Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$d;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v1, p0}, Lci/b;->add(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->getAgeClassification()Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    sget-object p1, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;->CHILD:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;

    .line 88
    .line 89
    if-ne p0, p1, :cond_2

    .line 90
    .line 91
    new-instance p0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$c;

    .line 92
    .line 93
    const p1, 0x7f14029d

    .line 94
    .line 95
    .line 96
    invoke-virtual {v0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    invoke-static {p1, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    invoke-direct {p0, p1}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$c;-><init>(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v1, p0}, Lci/b;->add(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    :cond_2
    :goto_0
    invoke-static {v1}, LBd/c;->d(Lci/b;)Lci/b;

    .line 110
    .line 111
    .line 112
    move-result-object p0

    .line 113
    return-object p0
.end method

.method private final parentGuardianRow(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;Z)Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e;
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const v0, 0x7f140b27

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const-string v1, "getString(...)"

    .line 17
    .line 18
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->getFirstName()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    if-nez v2, :cond_0

    .line 26
    .line 27
    const-string v2, ""

    .line 28
    .line 29
    :cond_0
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    const v3, 0x7f14043b

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, v3, v2}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    if-eqz p2, :cond_1

    .line 44
    .line 45
    new-instance p2, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$e;

    .line 46
    .line 47
    sget-object v1, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$d;->PARENT_GUARDIAN:Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$d;

    .line 48
    .line 49
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->getHasParentalPrivileges()Z

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    invoke-direct {p2, v1, v0, p0, p1}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$e;-><init>(Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$d;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 54
    .line 55
    .line 56
    return-object p2

    .line 57
    :cond_1
    new-instance p2, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$d;

    .line 58
    .line 59
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->getHasParentalPrivileges()Z

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    invoke-direct {p2, v0, p0, p1}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$d;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 64
    .line 65
    .line 66
    return-object p2
.end method

.method private final rebuildRows()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->_state:LQj/j0;

    .line 2
    .line 3
    :cond_0
    invoke-interface {v0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    move-object v2, v1

    .line 8
    check-cast v2, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;

    .line 9
    .line 10
    invoke-direct {p0}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->buildRows()Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    const/4 v4, 0x2

    .line 15
    const/4 v5, 0x0

    .line 16
    invoke-static {v2, v3, v5, v4}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;->a(Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;Ljava/util/List;ZI)Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-interface {v0, v1, v2}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    return-void
.end method

.method private final sharePurchasesRow(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;)Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e;
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->isRestrictedAccount:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    return-object v1

    .line 7
    :cond_0
    new-instance v0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$e;

    .line 8
    .line 9
    sget-object v2, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$d;->SHARE_PURCHASES:Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$d;

    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    const v3, 0x7f140551

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    const-string v3, "getString(...)"

    .line 27
    .line 28
    invoke-static {p0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->getHasSharePurchasesEnabled()Z

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    invoke-direct {v0, v2, p0, v1, p1}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$e;-><init>(Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$d;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 36
    .line 37
    .line 38
    return-object v0
.end method


# virtual methods
.method public final getFinished()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->finished:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPreferenceItems(Ljava/util/List;Loi/p;Loi/l;Loi/a;)Ljava/util/List;
    .locals 22
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e;",
            ">;",
            "Loi/p<",
            "-",
            "Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$d;",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$b;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/util/List<",
            "Lcom/apple/android/music/settings2/model/b;",
            ">;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    const-string v3, "rows"

    .line 8
    .line 9
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v3, "onToggle"

    .line 13
    .line 14
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string v3, "onAction"

    .line 18
    .line 19
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string v3, "onLearnMore"

    .line 23
    .line 24
    move-object/from16 v10, p4

    .line 25
    .line 26
    invoke-static {v10, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual/range {p0 .. p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    invoke-virtual {v3}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    new-instance v12, Ljava/util/ArrayList;

    .line 38
    .line 39
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 40
    .line 41
    .line 42
    new-instance v13, Ljava/util/ArrayList;

    .line 43
    .line 44
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 45
    .line 46
    .line 47
    check-cast v0, Ljava/lang/Iterable;

    .line 48
    .line 49
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 54
    .line 55
    .line 56
    move-result v4

    .line 57
    if-eqz v4, :cond_6

    .line 58
    .line 59
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    check-cast v4, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e;

    .line 64
    .line 65
    instance-of v5, v4, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$b;

    .line 66
    .line 67
    if-eqz v5, :cond_0

    .line 68
    .line 69
    new-instance v14, Lcom/apple/android/music/settings2/model/b$b$b;

    .line 70
    .line 71
    check-cast v4, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$b;

    .line 72
    .line 73
    iget-object v15, v4, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$b;->a:Ljava/lang/String;

    .line 74
    .line 75
    const/16 v19, 0x0

    .line 76
    .line 77
    const/16 v20, 0x0

    .line 78
    .line 79
    iget-object v4, v4, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$b;->b:Ljava/lang/String;

    .line 80
    .line 81
    const/16 v17, 0x0

    .line 82
    .line 83
    const/16 v18, 0x0

    .line 84
    .line 85
    const/16 v21, 0x3fa

    .line 86
    .line 87
    move-object/from16 v16, v4

    .line 88
    .line 89
    invoke-direct/range {v14 .. v21}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v12, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    goto/16 :goto_2

    .line 96
    .line 97
    :cond_0
    instance-of v5, v4, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$e;

    .line 98
    .line 99
    if-eqz v5, :cond_1

    .line 100
    .line 101
    move-object v5, v4

    .line 102
    check-cast v5, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$e;

    .line 103
    .line 104
    iget-object v6, v5, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$e;->b:Ljava/lang/String;

    .line 105
    .line 106
    new-instance v14, Lcom/apple/android/music/settings2/model/b$b$e;

    .line 107
    .line 108
    new-instance v7, LSa/P;

    .line 109
    .line 110
    check-cast v4, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$e;

    .line 111
    .line 112
    invoke-direct {v7, v1, v4}, LSa/P;-><init>(Loi/p;Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$e;)V

    .line 113
    .line 114
    .line 115
    const/16 v20, 0x8

    .line 116
    .line 117
    const/16 v18, 0x0

    .line 118
    .line 119
    iget-boolean v15, v5, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$e;->d:Z

    .line 120
    .line 121
    iget-object v4, v5, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$e;->c:Ljava/lang/String;

    .line 122
    .line 123
    move-object/from16 v17, v4

    .line 124
    .line 125
    move-object/from16 v16, v6

    .line 126
    .line 127
    move-object/from16 v19, v7

    .line 128
    .line 129
    invoke-direct/range {v14 .. v20}, Lcom/apple/android/music/settings2/model/b$b$e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLoi/l;I)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v12, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    goto :goto_2

    .line 136
    :cond_1
    instance-of v5, v4, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$d;

    .line 137
    .line 138
    if-eqz v5, :cond_3

    .line 139
    .line 140
    new-instance v14, Lcom/apple/android/music/settings2/model/b$b$b;

    .line 141
    .line 142
    check-cast v4, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$d;

    .line 143
    .line 144
    iget-object v15, v4, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$d;->a:Ljava/lang/String;

    .line 145
    .line 146
    iget-boolean v5, v4, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$d;->c:Z

    .line 147
    .line 148
    if-eqz v5, :cond_2

    .line 149
    .line 150
    const v5, 0x7f14054b

    .line 151
    .line 152
    .line 153
    goto :goto_1

    .line 154
    :cond_2
    const v5, 0x7f14054a

    .line 155
    .line 156
    .line 157
    :goto_1
    invoke-virtual {v3, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v18

    .line 161
    const/16 v19, 0x0

    .line 162
    .line 163
    const/16 v20, 0x0

    .line 164
    .line 165
    iget-object v4, v4, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$d;->b:Ljava/lang/String;

    .line 166
    .line 167
    const/16 v17, 0x0

    .line 168
    .line 169
    const/16 v21, 0x3ea

    .line 170
    .line 171
    move-object/from16 v16, v4

    .line 172
    .line 173
    invoke-direct/range {v14 .. v21}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    .line 174
    .line 175
    .line 176
    invoke-virtual {v12, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 177
    .line 178
    .line 179
    goto :goto_2

    .line 180
    :cond_3
    instance-of v5, v4, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$a;

    .line 181
    .line 182
    if-eqz v5, :cond_4

    .line 183
    .line 184
    new-instance v14, Lcom/apple/android/music/settings2/model/b$b$b;

    .line 185
    .line 186
    move-object v5, v4

    .line 187
    check-cast v5, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$a;

    .line 188
    .line 189
    iget-object v15, v5, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$a;->a:Ljava/lang/String;

    .line 190
    .line 191
    new-instance v6, LTa/Y;

    .line 192
    .line 193
    check-cast v4, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$a;

    .line 194
    .line 195
    const/4 v7, 0x1

    .line 196
    invoke-direct {v6, v2, v7, v4}, LTa/Y;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 197
    .line 198
    .line 199
    const/16 v18, 0x0

    .line 200
    .line 201
    const/16 v19, 0x0

    .line 202
    .line 203
    const/16 v16, 0x0

    .line 204
    .line 205
    iget-boolean v4, v5, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$a;->d:Z

    .line 206
    .line 207
    const/16 v21, 0x1b6

    .line 208
    .line 209
    move/from16 v17, v4

    .line 210
    .line 211
    move-object/from16 v20, v6

    .line 212
    .line 213
    invoke-direct/range {v14 .. v21}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    .line 214
    .line 215
    .line 216
    invoke-virtual {v13, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 217
    .line 218
    .line 219
    goto :goto_2

    .line 220
    :cond_4
    instance-of v5, v4, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$c;

    .line 221
    .line 222
    if-eqz v5, :cond_5

    .line 223
    .line 224
    move-object v5, v4

    .line 225
    new-instance v4, Lcom/apple/android/music/settings2/model/b$b$b;

    .line 226
    .line 227
    check-cast v5, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$c;

    .line 228
    .line 229
    iget-object v5, v5, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$c;->a:Ljava/lang/String;

    .line 230
    .line 231
    const/4 v8, 0x0

    .line 232
    const/4 v9, 0x0

    .line 233
    const/4 v6, 0x0

    .line 234
    const/4 v7, 0x0

    .line 235
    const/16 v11, 0x1be

    .line 236
    .line 237
    invoke-direct/range {v4 .. v11}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    .line 238
    .line 239
    .line 240
    invoke-virtual {v12, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 241
    .line 242
    .line 243
    :goto_2
    move-object/from16 v10, p4

    .line 244
    .line 245
    goto/16 :goto_0

    .line 246
    .line 247
    :cond_5
    new-instance v0, Lai/n;

    .line 248
    .line 249
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 250
    .line 251
    .line 252
    throw v0

    .line 253
    :cond_6
    invoke-static {}, LBd/c;->i()Lci/b;

    .line 254
    .line 255
    .line 256
    move-result-object v0

    .line 257
    invoke-virtual {v12}, Ljava/util/ArrayList;->isEmpty()Z

    .line 258
    .line 259
    .line 260
    move-result v1

    .line 261
    const/16 v2, 0x3b

    .line 262
    .line 263
    const/4 v3, 0x0

    .line 264
    if-nez v1, :cond_7

    .line 265
    .line 266
    new-instance v1, Lcom/apple/android/music/settings2/model/b$a;

    .line 267
    .line 268
    invoke-direct {v1, v3, v12, v3, v2}, Lcom/apple/android/music/settings2/model/b$a;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/CharSequence;I)V

    .line 269
    .line 270
    .line 271
    invoke-virtual {v0, v1}, Lci/b;->add(Ljava/lang/Object;)Z

    .line 272
    .line 273
    .line 274
    :cond_7
    invoke-virtual {v13}, Ljava/util/ArrayList;->isEmpty()Z

    .line 275
    .line 276
    .line 277
    move-result v1

    .line 278
    if-nez v1, :cond_8

    .line 279
    .line 280
    new-instance v1, Lcom/apple/android/music/settings2/model/b$a;

    .line 281
    .line 282
    invoke-direct {v1, v3, v13, v3, v2}, Lcom/apple/android/music/settings2/model/b$a;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/CharSequence;I)V

    .line 283
    .line 284
    .line 285
    invoke-virtual {v0, v1}, Lci/b;->add(Ljava/lang/Object;)Z

    .line 286
    .line 287
    .line 288
    :cond_8
    invoke-static {v0}, LBd/c;->d(Lci/b;)Lci/b;

    .line 289
    .line 290
    .line 291
    move-result-object v0

    .line 292
    return-object v0
.end method

.method public final getSettingsManager()Lja/E0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->settingsManager:Lja/E0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getState()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->state:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final initialize(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    const-string v0, "key_icloud_is_family_organizer_dsid"

    .line 5
    .line 6
    const-wide/16 v1, 0x0

    .line 7
    .line 8
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    iput-wide v0, p0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->organizerDsid:J

    .line 13
    .line 14
    const-string v0, "intent_key_family_has_u13"

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    iput-boolean v0, p0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->familyHasChild:Z

    .line 22
    .line 23
    sget-object v0, Lcom/apple/android/music/utils/G;->d:Ljava/lang/String;

    .line 24
    .line 25
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    iput-boolean v0, p0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->isRestrictedAccount:Z

    .line 30
    .line 31
    const-string v0, "key_family_member_details"

    .line 32
    .line 33
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    instance-of v1, v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;

    .line 38
    .line 39
    const/4 v2, 0x0

    .line 40
    if-eqz v1, :cond_1

    .line 41
    .line 42
    check-cast v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    move-object v0, v2

    .line 46
    :goto_0
    iput-object v0, p0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->member:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;

    .line 47
    .line 48
    const-string v0, "key_family_pending_member_details"

    .line 49
    .line 50
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    instance-of v1, v0, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;

    .line 55
    .line 56
    if-eqz v1, :cond_2

    .line 57
    .line 58
    check-cast v0, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_2
    move-object v0, v2

    .line 62
    :goto_1
    iput-object v0, p0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->invitation:Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;

    .line 63
    .line 64
    const-string v0, "key_intent_viewing_member_ageclassififcation"

    .line 65
    .line 66
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    if-eqz p1, :cond_5

    .line 71
    .line 72
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    if-lez v0, :cond_3

    .line 77
    .line 78
    goto :goto_2

    .line 79
    :cond_3
    move-object p1, v2

    .line 80
    :goto_2
    if-eqz p1, :cond_5

    .line 81
    .line 82
    :try_start_0
    invoke-static {p1}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;->valueOf(Ljava/lang/String;)Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;

    .line 83
    .line 84
    .line 85
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 86
    goto :goto_3

    .line 87
    :catchall_0
    move-exception p1

    .line 88
    invoke-static {p1}, Lai/r;->a(Ljava/lang/Throwable;)Lai/q$a;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    :goto_3
    invoke-static {p1}, Lai/q;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 93
    .line 94
    .line 95
    instance-of v0, p1, Lai/q$a;

    .line 96
    .line 97
    if-eqz v0, :cond_4

    .line 98
    .line 99
    goto :goto_4

    .line 100
    :cond_4
    move-object v2, p1

    .line 101
    :goto_4
    check-cast v2, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;

    .line 102
    .line 103
    :cond_5
    iput-object v2, p0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->viewerClassification:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;

    .line 104
    .line 105
    invoke-direct {p0}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->rebuildRows()V

    .line 106
    .line 107
    .line 108
    return-void
.end method

.method public final onRequestFailed()V
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->pendingToggle:Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$d;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v4, 0x1

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    iget-object v5, v0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->_state:LQj/j0;

    .line 11
    .line 12
    :cond_0
    invoke-interface {v5}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    move-object v1, v0

    .line 17
    check-cast v1, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;

    .line 18
    .line 19
    invoke-static {v1, v3, v2, v4}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;->a(Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;Ljava/util/List;ZI)Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-interface {v5, v0, v1}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    iput-object v3, v0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->pendingToggle:Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$d;

    .line 31
    .line 32
    iget-object v6, v0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->member:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;

    .line 33
    .line 34
    if-nez v6, :cond_2

    .line 35
    .line 36
    :goto_0
    return-void

    .line 37
    :cond_2
    sget-object v5, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$f;->b:[I

    .line 38
    .line 39
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    aget v1, v5, v1

    .line 44
    .line 45
    if-eq v1, v4, :cond_5

    .line 46
    .line 47
    const/4 v5, 0x2

    .line 48
    if-eq v1, v5, :cond_4

    .line 49
    .line 50
    const/4 v5, 0x3

    .line 51
    if-ne v1, v5, :cond_3

    .line 52
    .line 53
    invoke-virtual {v6}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->getHasAskToBuyEnabled()Z

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    xor-int/lit8 v18, v1, 0x1

    .line 58
    .line 59
    const/16 v21, 0x0

    .line 60
    .line 61
    const/16 v22, 0x0

    .line 62
    .line 63
    const/4 v7, 0x0

    .line 64
    const/4 v8, 0x0

    .line 65
    const/4 v9, 0x0

    .line 66
    const-wide/16 v10, 0x0

    .line 67
    .line 68
    const/4 v12, 0x0

    .line 69
    const/4 v13, 0x0

    .line 70
    const/4 v14, 0x0

    .line 71
    const/4 v15, 0x0

    .line 72
    const/16 v16, 0x0

    .line 73
    .line 74
    const/16 v17, 0x0

    .line 75
    .line 76
    const/16 v19, 0x0

    .line 77
    .line 78
    const/16 v20, 0x0

    .line 79
    .line 80
    const/16 v23, 0x7bff

    .line 81
    .line 82
    const/16 v24, 0x0

    .line 83
    .line 84
    invoke-static/range {v6 .. v24}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->copy$default(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZILjava/util/List;ILjava/lang/Object;)Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    goto :goto_1

    .line 89
    :cond_3
    new-instance v0, Lai/n;

    .line 90
    .line 91
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 92
    .line 93
    .line 94
    throw v0

    .line 95
    :cond_4
    invoke-virtual {v6}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->getHasParentalPrivileges()Z

    .line 96
    .line 97
    .line 98
    move-result v1

    .line 99
    xor-int/lit8 v17, v1, 0x1

    .line 100
    .line 101
    const/16 v21, 0x0

    .line 102
    .line 103
    const/16 v22, 0x0

    .line 104
    .line 105
    const/4 v7, 0x0

    .line 106
    const/4 v8, 0x0

    .line 107
    const/4 v9, 0x0

    .line 108
    const-wide/16 v10, 0x0

    .line 109
    .line 110
    const/4 v12, 0x0

    .line 111
    const/4 v13, 0x0

    .line 112
    const/4 v14, 0x0

    .line 113
    const/4 v15, 0x0

    .line 114
    const/16 v16, 0x0

    .line 115
    .line 116
    const/16 v18, 0x0

    .line 117
    .line 118
    const/16 v19, 0x0

    .line 119
    .line 120
    const/16 v20, 0x0

    .line 121
    .line 122
    const/16 v23, 0x7dff

    .line 123
    .line 124
    const/16 v24, 0x0

    .line 125
    .line 126
    invoke-static/range {v6 .. v24}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->copy$default(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZILjava/util/List;ILjava/lang/Object;)Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    goto :goto_1

    .line 131
    :cond_5
    invoke-virtual {v6}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->getHasSharePurchasesEnabled()Z

    .line 132
    .line 133
    .line 134
    move-result v1

    .line 135
    xor-int/lit8 v20, v1, 0x1

    .line 136
    .line 137
    const/16 v21, 0x0

    .line 138
    .line 139
    const/16 v22, 0x0

    .line 140
    .line 141
    const/4 v7, 0x0

    .line 142
    const/4 v8, 0x0

    .line 143
    const/4 v9, 0x0

    .line 144
    const-wide/16 v10, 0x0

    .line 145
    .line 146
    const/4 v12, 0x0

    .line 147
    const/4 v13, 0x0

    .line 148
    const/4 v14, 0x0

    .line 149
    const/4 v15, 0x0

    .line 150
    const/16 v16, 0x0

    .line 151
    .line 152
    const/16 v17, 0x0

    .line 153
    .line 154
    const/16 v18, 0x0

    .line 155
    .line 156
    const/16 v19, 0x0

    .line 157
    .line 158
    const/16 v23, 0x6fff

    .line 159
    .line 160
    const/16 v24, 0x0

    .line 161
    .line 162
    invoke-static/range {v6 .. v24}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->copy$default(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZILjava/util/List;ILjava/lang/Object;)Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;

    .line 163
    .line 164
    .line 165
    move-result-object v1

    .line 166
    :goto_1
    iput-object v1, v0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->member:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;

    .line 167
    .line 168
    iget-object v1, v0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->_state:LQj/j0;

    .line 169
    .line 170
    :cond_6
    invoke-interface {v1}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object v5

    .line 174
    move-object v6, v5

    .line 175
    check-cast v6, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;

    .line 176
    .line 177
    invoke-static {v6, v3, v2, v4}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;->a(Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;Ljava/util/List;ZI)Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;

    .line 178
    .line 179
    .line 180
    move-result-object v6

    .line 181
    invoke-interface {v1, v5, v6}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 182
    .line 183
    .line 184
    move-result v5

    .line 185
    if-eqz v5, :cond_6

    .line 186
    .line 187
    invoke-direct {v0}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->rebuildRows()V

    .line 188
    .line 189
    .line 190
    return-void
.end method

.method public final performAction(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$b;)V
    .locals 5

    .line 1
    const-string v0, "familyViewModel"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "action"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->_state:LQj/j0;

    .line 12
    .line 13
    invoke-interface {v0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;

    .line 18
    .line 19
    iget-boolean v0, v0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;->b:Z

    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->_state:LQj/j0;

    .line 25
    .line 26
    :cond_1
    invoke-interface {v0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    move-object v2, v1

    .line 31
    check-cast v2, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;

    .line 32
    .line 33
    const/4 v3, 0x1

    .line 34
    const/4 v4, 0x0

    .line 35
    invoke-static {v2, v4, v3, v3}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;->a(Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;Ljava/util/List;ZI)Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-interface {v0, v1, v2}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-eqz v1, :cond_1

    .line 44
    .line 45
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    new-instance v1, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$g;

    .line 50
    .line 51
    invoke-direct {v1, p2, p0, p1, v4}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$g;-><init>(Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$b;Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)V

    .line 52
    .line 53
    .line 54
    const/4 p0, 0x3

    .line 55
    invoke-static {v0, v4, v4, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public final setToggle(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$d;Z)V
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    const-string v3, "familyViewModel"

    .line 8
    .line 9
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v3, "toggle"

    .line 13
    .line 14
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iget-object v4, v0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->member:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;

    .line 18
    .line 19
    if-nez v4, :cond_0

    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    sget-object v3, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$f;->b:[I

    .line 23
    .line 24
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 25
    .line 26
    .line 27
    move-result v5

    .line 28
    aget v3, v3, v5

    .line 29
    .line 30
    const/4 v5, 0x3

    .line 31
    const/4 v6, 0x1

    .line 32
    if-eq v3, v6, :cond_3

    .line 33
    .line 34
    const/4 v7, 0x2

    .line 35
    if-eq v3, v7, :cond_2

    .line 36
    .line 37
    if-ne v3, v5, :cond_1

    .line 38
    .line 39
    const/16 v19, 0x0

    .line 40
    .line 41
    const/16 v20, 0x0

    .line 42
    .line 43
    move v3, v5

    .line 44
    const/4 v5, 0x0

    .line 45
    move v7, v6

    .line 46
    const/4 v6, 0x0

    .line 47
    move v8, v7

    .line 48
    const/4 v7, 0x0

    .line 49
    move v10, v8

    .line 50
    const-wide/16 v8, 0x0

    .line 51
    .line 52
    move v11, v10

    .line 53
    const/4 v10, 0x0

    .line 54
    move v12, v11

    .line 55
    const/4 v11, 0x0

    .line 56
    move v13, v12

    .line 57
    const/4 v12, 0x0

    .line 58
    move v14, v13

    .line 59
    const/4 v13, 0x0

    .line 60
    move v15, v14

    .line 61
    const/4 v14, 0x0

    .line 62
    move/from16 v16, v15

    .line 63
    .line 64
    const/4 v15, 0x0

    .line 65
    const/16 v17, 0x0

    .line 66
    .line 67
    const/16 v18, 0x0

    .line 68
    .line 69
    const/16 v21, 0x7bff

    .line 70
    .line 71
    const/16 v22, 0x0

    .line 72
    .line 73
    move/from16 v3, v16

    .line 74
    .line 75
    move/from16 v16, p3

    .line 76
    .line 77
    invoke-static/range {v4 .. v22}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->copy$default(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZILjava/util/List;ILjava/lang/Object;)Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    goto :goto_0

    .line 82
    :cond_1
    new-instance v0, Lai/n;

    .line 83
    .line 84
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 85
    .line 86
    .line 87
    throw v0

    .line 88
    :cond_2
    move v3, v6

    .line 89
    const/16 v19, 0x0

    .line 90
    .line 91
    const/16 v20, 0x0

    .line 92
    .line 93
    const/4 v5, 0x0

    .line 94
    const/4 v6, 0x0

    .line 95
    const/4 v7, 0x0

    .line 96
    const-wide/16 v8, 0x0

    .line 97
    .line 98
    const/4 v10, 0x0

    .line 99
    const/4 v11, 0x0

    .line 100
    const/4 v12, 0x0

    .line 101
    const/4 v13, 0x0

    .line 102
    const/4 v14, 0x0

    .line 103
    const/16 v16, 0x0

    .line 104
    .line 105
    const/16 v17, 0x0

    .line 106
    .line 107
    const/16 v18, 0x0

    .line 108
    .line 109
    const/16 v21, 0x7dff

    .line 110
    .line 111
    const/16 v22, 0x0

    .line 112
    .line 113
    move/from16 v15, p3

    .line 114
    .line 115
    invoke-static/range {v4 .. v22}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->copy$default(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZILjava/util/List;ILjava/lang/Object;)Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;

    .line 116
    .line 117
    .line 118
    move-result-object v4

    .line 119
    goto :goto_0

    .line 120
    :cond_3
    move v3, v6

    .line 121
    const/16 v19, 0x0

    .line 122
    .line 123
    const/16 v20, 0x0

    .line 124
    .line 125
    const/4 v5, 0x0

    .line 126
    const/4 v6, 0x0

    .line 127
    const/4 v7, 0x0

    .line 128
    const-wide/16 v8, 0x0

    .line 129
    .line 130
    const/4 v10, 0x0

    .line 131
    const/4 v11, 0x0

    .line 132
    const/4 v12, 0x0

    .line 133
    const/4 v13, 0x0

    .line 134
    const/4 v14, 0x0

    .line 135
    const/4 v15, 0x0

    .line 136
    const/16 v16, 0x0

    .line 137
    .line 138
    const/16 v17, 0x0

    .line 139
    .line 140
    const/16 v21, 0x6fff

    .line 141
    .line 142
    const/16 v22, 0x0

    .line 143
    .line 144
    move/from16 v18, p3

    .line 145
    .line 146
    invoke-static/range {v4 .. v22}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->copy$default(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZILjava/util/List;ILjava/lang/Object;)Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;

    .line 147
    .line 148
    .line 149
    move-result-object v4

    .line 150
    :goto_0
    iput-object v4, v0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->member:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;

    .line 151
    .line 152
    iput-object v2, v0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->pendingToggle:Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$d;

    .line 153
    .line 154
    iget-object v2, v0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->_state:LQj/j0;

    .line 155
    .line 156
    :cond_4
    invoke-interface {v2}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object v5

    .line 160
    move-object v6, v5

    .line 161
    check-cast v6, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;

    .line 162
    .line 163
    const/4 v7, 0x0

    .line 164
    invoke-static {v6, v7, v3, v3}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;->a(Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;Ljava/util/List;ZI)Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;

    .line 165
    .line 166
    .line 167
    move-result-object v6

    .line 168
    invoke-interface {v2, v5, v6}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    move-result v5

    .line 172
    if-eqz v5, :cond_4

    .line 173
    .line 174
    invoke-direct {v0}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->rebuildRows()V

    .line 175
    .line 176
    .line 177
    invoke-static {v0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 178
    .line 179
    .line 180
    move-result-object v2

    .line 181
    new-instance v3, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$h;

    .line 182
    .line 183
    invoke-direct {v3, v1, v4, v0, v7}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$h;-><init>(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 184
    .line 185
    .line 186
    const/4 v5, 0x3

    .line 187
    invoke-static {v2, v7, v7, v3, v5}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 188
    .line 189
    .line 190
    return-void
.end method
