.class public final Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;
.super Landroidx/lifecycle/AndroidViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$a;,
        Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$b;,
        Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$c;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010%\n\u0002\u0008\u0002\n\u0002\u0010#\n\u0002\u0008\u0007\u0008\u0007\u0018\u0000 C2\u00020\u0001:\u0003DEFB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u000f\u0010\r\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\r\u0010\u0008J\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0082@\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J \u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0086@\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001a\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJW\u0010)\u001a\u0008\u0012\u0004\u0012\u00020(0\u001e2\u000c\u0010 \u001a\u0008\u0012\u0004\u0012\u00020\u001f0\u001e2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u00060!2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00060!2\u000c\u0010\'\u001a\u0008\u0012\u0004\u0012\u00020\u00060&\u00a2\u0006\u0004\u0008)\u0010*R\u0017\u0010,\u001a\u00020+8\u0006\u00a2\u0006\u000c\n\u0004\u0008,\u0010-\u001a\u0004\u0008.\u0010/R\u001a\u00102\u001a\u0008\u0012\u0004\u0012\u000201008\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00082\u00103R\u001d\u00105\u001a\u0008\u0012\u0004\u0012\u000201048\u0006\u00a2\u0006\u000c\n\u0004\u00085\u00106\u001a\u0004\u00087\u00108R\u0018\u00109\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00089\u0010:R\u0016\u0010;\u001a\u00020\t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008;\u0010<R \u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00100=8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008>\u0010?R\u001a\u0010A\u001a\u0008\u0012\u0004\u0012\u00020\u000e0@8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008A\u0010B\u00a8\u0006G"
    }
    d2 = {
        "Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;",
        "Landroidx/lifecycle/AndroidViewModel;",
        "Landroid/app/Application;",
        "application",
        "<init>",
        "(Landroid/app/Application;)V",
        "",
        "rebuildItems",
        "()V",
        "",
        "isOrganizer",
        "resolveCanAddMember",
        "(Z)Z",
        "requestMissingProfileImages",
        "",
        "dsid",
        "",
        "loadProfileImage",
        "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lcom/apple/android/music/common/viewmodel/FamilyViewModel;",
        "familyViewModel",
        "Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;",
        "response",
        "Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$b;",
        "onFamilyMemberDetails",
        "(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;",
        "payment",
        "onSharedPaymentDetails",
        "(Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;)V",
        "",
        "Lcom/apple/android/music/icloud2/model/a;",
        "items",
        "Lkotlin/Function1;",
        "Lcom/apple/android/music/icloud2/model/a$b;",
        "onMemberClick",
        "Lcom/apple/android/music/icloud2/model/a$c;",
        "onPendingInviteClick",
        "Lkotlin/Function0;",
        "onAddMemberClick",
        "Lcom/apple/android/music/settings2/model/b;",
        "getPreferenceItems",
        "(Ljava/util/List;Loi/l;Loi/l;Loi/a;)Ljava/util/List;",
        "Lja/E0;",
        "settingsManager",
        "Lja/E0;",
        "getSettingsManager",
        "()Lja/E0;",
        "LQj/j0;",
        "Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$c;",
        "_state",
        "LQj/j0;",
        "LQj/x0;",
        "state",
        "LQj/x0;",
        "getState",
        "()LQj/x0;",
        "latestResponse",
        "Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;",
        "serverAllowsAddMember",
        "Z",
        "",
        "profileImages",
        "Ljava/util/Map;",
        "",
        "requestedProfileImages",
        "Ljava/util/Set;",
        "Companion",
        "c",
        "b",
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

.field public static final Companion:Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$a;

.field private static final TAG:Ljava/lang/String; = "FamilyInfoViewModel"


# instance fields
.field private final _state:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$c;",
            ">;"
        }
    .end annotation
.end field

.field private latestResponse:Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;

.field private final profileImages:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Long;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final requestedProfileImages:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field private serverAllowsAddMember:Z

.field private final settingsManager:Lja/E0;

.field private final state:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$c;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;->Companion:Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$a;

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
    iput-object p1, p0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;->settingsManager:Lja/E0;

    .line 16
    .line 17
    new-instance p1, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$c;

    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    invoke-direct {p1, v0}, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$c;-><init>(I)V

    .line 21
    .line 22
    .line 23
    invoke-static {p1}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iput-object p1, p0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;->_state:LQj/j0;

    .line 28
    .line 29
    invoke-static {p1}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    iput-object p1, p0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;->state:LQj/x0;

    .line 34
    .line 35
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 36
    .line 37
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 38
    .line 39
    .line 40
    iput-object p1, p0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;->profileImages:Ljava/util/Map;

    .line 41
    .line 42
    new-instance p1, Ljava/util/LinkedHashSet;

    .line 43
    .line 44
    invoke-direct {p1}, Ljava/util/LinkedHashSet;-><init>()V

    .line 45
    .line 46
    .line 47
    iput-object p1, p0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;->requestedProfileImages:Ljava/util/Set;

    .line 48
    .line 49
    return-void
.end method

.method public static synthetic a(Loi/l;Lcom/apple/android/music/icloud2/model/a$b;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;->getPreferenceItems$lambda$16$lambda$14(Loi/l;Lcom/apple/android/music/icloud2/model/a;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getProfileImages$p(Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;)Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;->profileImages:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$loadProfileImage(Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;->loadProfileImage(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$rebuildItems(Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;->rebuildItems()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Loi/l;Lcom/apple/android/music/icloud2/model/a$c;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;->getPreferenceItems$lambda$16$lambda$15(Loi/l;Lcom/apple/android/music/icloud2/model/a;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final getPreferenceItems$lambda$16$lambda$14(Loi/l;Lcom/apple/android/music/icloud2/model/a;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 5
    .line 6
    return-object p0
.end method

.method private static final getPreferenceItems$lambda$16$lambda$15(Loi/l;Lcom/apple/android/music/icloud2/model/a;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 5
    .line 6
    return-object p0
.end method

.method private final loadProfileImage(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object p0, LNj/Y;->a:LXj/c;

    .line 2
    .line 3
    sget-object p0, LXj/b;->b:LXj/b;

    .line 4
    .line 5
    new-instance v0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$d;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-direct {v0, p1, p2, v1}, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$d;-><init>(JLkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0, v0, p3}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method private final rebuildItems()V
    .locals 26

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;->latestResponse:Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    goto/16 :goto_d

    .line 8
    .line 9
    :cond_0
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->getFamily()Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamily;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    if-eqz v2, :cond_1

    .line 14
    .line 15
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamily;->getOrganizer()J

    .line 16
    .line 17
    .line 18
    move-result-wide v2

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    const-wide/16 v2, 0x0

    .line 21
    .line 22
    :goto_0
    invoke-static {}, LJ3/F;->b()J

    .line 23
    .line 24
    .line 25
    move-result-wide v4

    .line 26
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 27
    .line 28
    .line 29
    move-result-object v6

    .line 30
    invoke-virtual {v6}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 31
    .line 32
    .line 33
    move-result-object v6

    .line 34
    invoke-interface {v6}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->shouldSwapNameOrder()Z

    .line 35
    .line 36
    .line 37
    move-result v6

    .line 38
    invoke-virtual {v0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 39
    .line 40
    .line 41
    move-result-object v7

    .line 42
    invoke-virtual {v7}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 43
    .line 44
    .line 45
    move-result-object v7

    .line 46
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->getFamilyMembers()Ljava/util/List;

    .line 47
    .line 48
    .line 49
    move-result-object v8

    .line 50
    sget-object v9, Lbi/x;->a:Lbi/x;

    .line 51
    .line 52
    if-nez v8, :cond_2

    .line 53
    .line 54
    move-object v8, v9

    .line 55
    :cond_2
    check-cast v8, Ljava/lang/Iterable;

    .line 56
    .line 57
    new-instance v10, Ljava/util/ArrayList;

    .line 58
    .line 59
    const/16 v11, 0xa

    .line 60
    .line 61
    invoke-static {v8, v11}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 62
    .line 63
    .line 64
    move-result v11

    .line 65
    invoke-direct {v10, v11}, Ljava/util/ArrayList;-><init>(I)V

    .line 66
    .line 67
    .line 68
    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 69
    .line 70
    .line 71
    move-result-object v8

    .line 72
    :goto_1
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 73
    .line 74
    .line 75
    move-result v11

    .line 76
    const-string v14, "getString(...)"

    .line 77
    .line 78
    if-eqz v11, :cond_7

    .line 79
    .line 80
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v11

    .line 84
    check-cast v11, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;

    .line 85
    .line 86
    invoke-static {v11, v6}, Lc9/c;->a(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;Z)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v15

    .line 90
    invoke-virtual {v11}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->getDsid()J

    .line 91
    .line 92
    .line 93
    move-result-wide v16

    .line 94
    invoke-virtual {v11}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->getDsid()J

    .line 95
    .line 96
    .line 97
    move-result-wide v18

    .line 98
    cmp-long v18, v18, v4

    .line 99
    .line 100
    const-string v13, " "

    .line 101
    .line 102
    if-nez v18, :cond_3

    .line 103
    .line 104
    const v12, 0x7f140557

    .line 105
    .line 106
    .line 107
    invoke-virtual {v7, v12}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v12

    .line 111
    invoke-static {v15, v13, v12}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v12

    .line 115
    goto :goto_2

    .line 116
    :cond_3
    move-object v12, v15

    .line 117
    :goto_2
    sget-object v20, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 118
    .line 119
    move-object/from16 v23, v1

    .line 120
    .line 121
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    invoke-virtual {v11}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->getDsid()J

    .line 126
    .line 127
    .line 128
    move-result-wide v20

    .line 129
    cmp-long v20, v20, v2

    .line 130
    .line 131
    if-nez v20, :cond_4

    .line 132
    .line 133
    const v13, 0x7f14097b

    .line 134
    .line 135
    .line 136
    invoke-virtual {v1, v13}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    invoke-static {v1, v14}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    move-object/from16 v19, v1

    .line 144
    .line 145
    move-wide/from16 v24, v2

    .line 146
    .line 147
    goto :goto_6

    .line 148
    :cond_4
    invoke-virtual {v11}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->getAgeClassification()Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;

    .line 149
    .line 150
    .line 151
    move-result-object v20

    .line 152
    if-nez v20, :cond_5

    .line 153
    .line 154
    move-wide/from16 v24, v2

    .line 155
    .line 156
    const/4 v2, -0x1

    .line 157
    :goto_3
    const/4 v3, 0x1

    .line 158
    goto :goto_4

    .line 159
    :cond_5
    sget-object v19, Lc9/c$a;->a:[I

    .line 160
    .line 161
    invoke-virtual/range {v20 .. v20}, Ljava/lang/Enum;->ordinal()I

    .line 162
    .line 163
    .line 164
    move-result v20

    .line 165
    aget v19, v19, v20

    .line 166
    .line 167
    move-wide/from16 v24, v2

    .line 168
    .line 169
    move/from16 v2, v19

    .line 170
    .line 171
    goto :goto_3

    .line 172
    :goto_4
    if-eq v2, v3, :cond_6

    .line 173
    .line 174
    const/4 v3, 0x2

    .line 175
    if-eq v2, v3, :cond_6

    .line 176
    .line 177
    const v2, 0x7f14096c

    .line 178
    .line 179
    .line 180
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v1

    .line 184
    invoke-static {v1, v14}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    :goto_5
    move-object/from16 v19, v1

    .line 188
    .line 189
    goto :goto_6

    .line 190
    :cond_6
    const v2, 0x7f1402f1

    .line 191
    .line 192
    .line 193
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object v1

    .line 197
    invoke-virtual {v11}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->getAge()I

    .line 198
    .line 199
    .line 200
    move-result v2

    .line 201
    new-instance v3, Ljava/lang/StringBuilder;

    .line 202
    .line 203
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 204
    .line 205
    .line 206
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 207
    .line 208
    .line 209
    invoke-virtual {v3, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 210
    .line 211
    .line 212
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 213
    .line 214
    .line 215
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    move-result-object v1

    .line 219
    goto :goto_5

    .line 220
    :goto_6
    invoke-static {v15}, Lc9/c;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object v20

    .line 224
    iget-object v1, v0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;->profileImages:Ljava/util/Map;

    .line 225
    .line 226
    invoke-virtual {v11}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->getDsid()J

    .line 227
    .line 228
    .line 229
    move-result-wide v2

    .line 230
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 231
    .line 232
    .line 233
    move-result-object v2

    .line 234
    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    move-result-object v1

    .line 238
    move-object/from16 v21, v1

    .line 239
    .line 240
    check-cast v21, Ljava/lang/String;

    .line 241
    .line 242
    new-instance v15, Lcom/apple/android/music/icloud2/model/a$b;

    .line 243
    .line 244
    move-object/from16 v22, v11

    .line 245
    .line 246
    move-object/from16 v18, v12

    .line 247
    .line 248
    invoke-direct/range {v15 .. v22}, Lcom/apple/android/music/icloud2/model/a$b;-><init>(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;)V

    .line 249
    .line 250
    .line 251
    invoke-virtual {v10, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 252
    .line 253
    .line 254
    move-object/from16 v1, v23

    .line 255
    .line 256
    move-wide/from16 v2, v24

    .line 257
    .line 258
    goto/16 :goto_1

    .line 259
    .line 260
    :cond_7
    move-object/from16 v23, v1

    .line 261
    .line 262
    move-wide/from16 v24, v2

    .line 263
    .line 264
    const/4 v3, 0x1

    .line 265
    invoke-virtual/range {v23 .. v23}, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->getFamilyInvitations()Ljava/util/List;

    .line 266
    .line 267
    .line 268
    move-result-object v1

    .line 269
    if-nez v1, :cond_8

    .line 270
    .line 271
    goto :goto_7

    .line 272
    :cond_8
    move-object v9, v1

    .line 273
    :goto_7
    check-cast v9, Ljava/lang/Iterable;

    .line 274
    .line 275
    new-instance v1, Ljava/util/ArrayList;

    .line 276
    .line 277
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 278
    .line 279
    .line 280
    invoke-interface {v9}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 281
    .line 282
    .line 283
    move-result-object v2

    .line 284
    :cond_9
    :goto_8
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 285
    .line 286
    .line 287
    move-result v6

    .line 288
    if-eqz v6, :cond_d

    .line 289
    .line 290
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 291
    .line 292
    .line 293
    move-result-object v6

    .line 294
    check-cast v6, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;

    .line 295
    .line 296
    invoke-virtual {v6}, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;->getEmail()Ljava/lang/String;

    .line 297
    .line 298
    .line 299
    move-result-object v8

    .line 300
    const/4 v9, 0x0

    .line 301
    if-nez v8, :cond_a

    .line 302
    .line 303
    goto :goto_b

    .line 304
    :cond_a
    invoke-virtual {v6}, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;->getMembershipStatus()Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberStatus;

    .line 305
    .line 306
    .line 307
    move-result-object v11

    .line 308
    if-nez v11, :cond_b

    .line 309
    .line 310
    const/4 v11, -0x1

    .line 311
    goto :goto_9

    .line 312
    :cond_b
    sget-object v12, Lc9/d;->a:[I

    .line 313
    .line 314
    invoke-virtual {v11}, Ljava/lang/Enum;->ordinal()I

    .line 315
    .line 316
    .line 317
    move-result v11

    .line 318
    aget v11, v12, v11

    .line 319
    .line 320
    :goto_9
    packed-switch v11, :pswitch_data_0

    .line 321
    .line 322
    .line 323
    move-object v11, v9

    .line 324
    goto :goto_a

    .line 325
    :pswitch_0
    const v11, 0x7f1405b8

    .line 326
    .line 327
    .line 328
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 329
    .line 330
    .line 331
    move-result-object v11

    .line 332
    goto :goto_a

    .line 333
    :pswitch_1
    const v11, 0x7f1405b7

    .line 334
    .line 335
    .line 336
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 337
    .line 338
    .line 339
    move-result-object v11

    .line 340
    goto :goto_a

    .line 341
    :pswitch_2
    const v11, 0x7f1405b9

    .line 342
    .line 343
    .line 344
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 345
    .line 346
    .line 347
    move-result-object v11

    .line 348
    :goto_a
    if-eqz v11, :cond_c

    .line 349
    .line 350
    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    .line 351
    .line 352
    .line 353
    move-result v9

    .line 354
    new-instance v11, Lcom/apple/android/music/icloud2/model/a$c;

    .line 355
    .line 356
    invoke-virtual {v7, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 357
    .line 358
    .line 359
    move-result-object v9

    .line 360
    invoke-static {v9, v14}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 361
    .line 362
    .line 363
    invoke-static {v8}, Lc9/c;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 364
    .line 365
    .line 366
    move-result-object v12

    .line 367
    invoke-direct {v11, v8, v9, v12, v6}, Lcom/apple/android/music/icloud2/model/a$c;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;)V

    .line 368
    .line 369
    .line 370
    move-object v9, v11

    .line 371
    :cond_c
    :goto_b
    if-eqz v9, :cond_9

    .line 372
    .line 373
    invoke-virtual {v1, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 374
    .line 375
    .line 376
    goto :goto_8

    .line 377
    :cond_d
    cmp-long v2, v24, v4

    .line 378
    .line 379
    if-nez v2, :cond_e

    .line 380
    .line 381
    move v8, v3

    .line 382
    goto :goto_c

    .line 383
    :cond_e
    const/4 v12, 0x0

    .line 384
    move v8, v12

    .line 385
    :goto_c
    invoke-direct {v0, v8}, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;->resolveCanAddMember(Z)Z

    .line 386
    .line 387
    .line 388
    move-result v7

    .line 389
    invoke-static {}, LBd/c;->i()Lci/b;

    .line 390
    .line 391
    .line 392
    move-result-object v2

    .line 393
    invoke-virtual {v2, v10}, Lci/b;->addAll(Ljava/util/Collection;)Z

    .line 394
    .line 395
    .line 396
    invoke-virtual {v2, v1}, Lci/b;->addAll(Ljava/util/Collection;)Z

    .line 397
    .line 398
    .line 399
    if-eqz v7, :cond_f

    .line 400
    .line 401
    sget-object v1, Lcom/apple/android/music/icloud2/model/a$a;->a:Lcom/apple/android/music/icloud2/model/a$a;

    .line 402
    .line 403
    invoke-virtual {v2, v1}, Lci/b;->add(Ljava/lang/Object;)Z

    .line 404
    .line 405
    .line 406
    :cond_f
    invoke-static {v2}, LBd/c;->d(Lci/b;)Lci/b;

    .line 407
    .line 408
    .line 409
    move-result-object v3

    .line 410
    iget-object v0, v0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;->_state:LQj/j0;

    .line 411
    .line 412
    :cond_10
    invoke-interface {v0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 413
    .line 414
    .line 415
    move-result-object v1

    .line 416
    move-object v2, v1

    .line 417
    check-cast v2, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$c;

    .line 418
    .line 419
    const/4 v5, 0x0

    .line 420
    const/4 v6, 0x0

    .line 421
    const/4 v4, 0x0

    .line 422
    const/16 v9, 0x1e

    .line 423
    .line 424
    invoke-static/range {v2 .. v9}, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$c;->a(Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$c;Lci/b;Lc9/e;ZLjava/lang/Boolean;ZZI)Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$c;

    .line 425
    .line 426
    .line 427
    move-result-object v2

    .line 428
    invoke-interface {v0, v1, v2}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 429
    .line 430
    .line 431
    move-result v1

    .line 432
    if-eqz v1, :cond_10

    .line 433
    .line 434
    :goto_d
    return-void

    .line 435
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method private final requestMissingProfileImages()V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;->latestResponse:Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->getFamilyMembers()Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object v0, v1

    .line 12
    :goto_0
    if-nez v0, :cond_1

    .line 13
    .line 14
    sget-object v0, Lbi/x;->a:Lbi/x;

    .line 15
    .line 16
    :cond_1
    check-cast v0, Ljava/lang/Iterable;

    .line 17
    .line 18
    new-instance v2, Ljava/util/ArrayList;

    .line 19
    .line 20
    const/16 v3, 0xa

    .line 21
    .line 22
    invoke-static {v0, v3}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 27
    .line 28
    .line 29
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-eqz v3, :cond_2

    .line 38
    .line 39
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    check-cast v3, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;

    .line 44
    .line 45
    invoke-virtual {v3}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->getDsid()J

    .line 46
    .line 47
    .line 48
    move-result-wide v3

    .line 49
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_2
    new-instance v0, Ljava/util/ArrayList;

    .line 58
    .line 59
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    :cond_3
    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 67
    .line 68
    .line 69
    move-result v3

    .line 70
    if-eqz v3, :cond_4

    .line 71
    .line 72
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v3

    .line 76
    move-object v4, v3

    .line 77
    check-cast v4, Ljava/lang/Number;

    .line 78
    .line 79
    invoke-virtual {v4}, Ljava/lang/Number;->longValue()J

    .line 80
    .line 81
    .line 82
    move-result-wide v4

    .line 83
    const-wide/16 v6, 0x0

    .line 84
    .line 85
    cmp-long v6, v4, v6

    .line 86
    .line 87
    if-eqz v6, :cond_3

    .line 88
    .line 89
    iget-object v6, p0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;->requestedProfileImages:Ljava/util/Set;

    .line 90
    .line 91
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 92
    .line 93
    .line 94
    move-result-object v4

    .line 95
    invoke-interface {v6, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v4

    .line 99
    if-nez v4, :cond_3

    .line 100
    .line 101
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    goto :goto_2

    .line 105
    :cond_4
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 106
    .line 107
    .line 108
    move-result v2

    .line 109
    if-eqz v2, :cond_5

    .line 110
    .line 111
    return-void

    .line 112
    :cond_5
    iget-object v2, p0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;->requestedProfileImages:Ljava/util/Set;

    .line 113
    .line 114
    invoke-interface {v2, v0}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    .line 115
    .line 116
    .line 117
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    new-instance v3, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$f;

    .line 122
    .line 123
    invoke-direct {v3, v0, p0, v1}, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$f;-><init>(Ljava/util/ArrayList;Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;Lkotlin/coroutines/Continuation;)V

    .line 124
    .line 125
    .line 126
    const/4 p0, 0x3

    .line 127
    invoke-static {v2, v1, v1, v3, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 128
    .line 129
    .line 130
    return-void
.end method

.method private final resolveCanAddMember(Z)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;->_state:LQj/j0;

    .line 2
    .line 3
    invoke-interface {v0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    if-nez p1, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-boolean p1, p0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;->serverAllowsAddMember:Z

    .line 14
    .line 15
    if-nez p1, :cond_1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    sget-object p1, LQb/a;->a:LQb/a;

    .line 19
    .line 20
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    invoke-static {}, LQb/a;->j()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_2

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_2
    iget-object p0, p0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;->_state:LQj/j0;

    .line 31
    .line 32
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    check-cast p0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$c;

    .line 37
    .line 38
    iget-boolean p1, p0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$c;->d:Z

    .line 39
    .line 40
    if-nez p1, :cond_4

    .line 41
    .line 42
    iget-object p0, p0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$c;->e:Ljava/lang/Boolean;

    .line 43
    .line 44
    if-eqz p0, :cond_3

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_3
    :goto_0
    const/4 p0, 0x0

    .line 48
    return p0

    .line 49
    :cond_4
    :goto_1
    const/4 p0, 0x1

    .line 50
    return p0
.end method


# virtual methods
.method public final getPreferenceItems(Ljava/util/List;Loi/l;Loi/l;Loi/a;)Ljava/util/List;
    .locals 21
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/icloud2/model/a;",
            ">;",
            "Loi/l<",
            "-",
            "Lcom/apple/android/music/icloud2/model/a$b;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Lcom/apple/android/music/icloud2/model/a$c;",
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
    const-string v3, "items"

    .line 8
    .line 9
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v3, "onMemberClick"

    .line 13
    .line 14
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string v3, "onPendingInviteClick"

    .line 18
    .line 19
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string v3, "onAddMemberClick"

    .line 23
    .line 24
    move-object/from16 v10, p4

    .line 25
    .line 26
    invoke-static {v10, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    new-instance v3, Ljava/util/ArrayList;

    .line 30
    .line 31
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 32
    .line 33
    .line 34
    check-cast v0, Ljava/lang/Iterable;

    .line 35
    .line 36
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    const/4 v12, 0x0

    .line 41
    move-object v4, v12

    .line 42
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 43
    .line 44
    .line 45
    move-result v5

    .line 46
    if-eqz v5, :cond_3

    .line 47
    .line 48
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v5

    .line 52
    check-cast v5, Lcom/apple/android/music/icloud2/model/a;

    .line 53
    .line 54
    instance-of v6, v5, Lcom/apple/android/music/icloud2/model/a$b;

    .line 55
    .line 56
    if-eqz v6, :cond_0

    .line 57
    .line 58
    new-instance v13, Lcom/apple/android/music/settings2/model/b$b$a;

    .line 59
    .line 60
    move-object v6, v5

    .line 61
    check-cast v6, Lcom/apple/android/music/icloud2/model/a$b;

    .line 62
    .line 63
    iget-object v14, v6, Lcom/apple/android/music/icloud2/model/a$b;->b:Ljava/lang/String;

    .line 64
    .line 65
    new-instance v7, Lc9/b;

    .line 66
    .line 67
    check-cast v5, Lcom/apple/android/music/icloud2/model/a$b;

    .line 68
    .line 69
    const/4 v8, 0x0

    .line 70
    invoke-direct {v7, v1, v8, v5}, Lc9/b;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    const/16 v20, 0x2ca

    .line 74
    .line 75
    const/16 v18, 0x0

    .line 76
    .line 77
    iget-object v15, v6, Lcom/apple/android/music/icloud2/model/a$b;->c:Ljava/lang/String;

    .line 78
    .line 79
    iget-object v5, v6, Lcom/apple/android/music/icloud2/model/a$b;->d:Ljava/lang/String;

    .line 80
    .line 81
    iget-object v6, v6, Lcom/apple/android/music/icloud2/model/a$b;->e:Ljava/lang/String;

    .line 82
    .line 83
    move-object/from16 v16, v5

    .line 84
    .line 85
    move-object/from16 v17, v6

    .line 86
    .line 87
    move-object/from16 v19, v7

    .line 88
    .line 89
    invoke-direct/range {v13 .. v20}, Lcom/apple/android/music/settings2/model/b$b$a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/a;I)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v3, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_0
    instance-of v6, v5, Lcom/apple/android/music/icloud2/model/a$c;

    .line 97
    .line 98
    if-eqz v6, :cond_1

    .line 99
    .line 100
    new-instance v13, Lcom/apple/android/music/settings2/model/b$b$a;

    .line 101
    .line 102
    move-object v6, v5

    .line 103
    check-cast v6, Lcom/apple/android/music/icloud2/model/a$c;

    .line 104
    .line 105
    iget-object v14, v6, Lcom/apple/android/music/icloud2/model/a$c;->a:Ljava/lang/String;

    .line 106
    .line 107
    new-instance v7, LBa/F;

    .line 108
    .line 109
    check-cast v5, Lcom/apple/android/music/icloud2/model/a$c;

    .line 110
    .line 111
    const/4 v8, 0x3

    .line 112
    invoke-direct {v7, v2, v8, v5}, LBa/F;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    const/16 v17, 0x0

    .line 116
    .line 117
    const/16 v18, 0x0

    .line 118
    .line 119
    iget-object v15, v6, Lcom/apple/android/music/icloud2/model/a$c;->b:Ljava/lang/String;

    .line 120
    .line 121
    iget-object v5, v6, Lcom/apple/android/music/icloud2/model/a$c;->c:Ljava/lang/String;

    .line 122
    .line 123
    const/16 v20, 0x2ca

    .line 124
    .line 125
    move-object/from16 v16, v5

    .line 126
    .line 127
    move-object/from16 v19, v7

    .line 128
    .line 129
    invoke-direct/range {v13 .. v20}, Lcom/apple/android/music/settings2/model/b$b$a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/a;I)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v3, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    goto :goto_1

    .line 136
    :cond_1
    sget-object v4, Lcom/apple/android/music/icloud2/model/a$a;->a:Lcom/apple/android/music/icloud2/model/a$a;

    .line 137
    .line 138
    invoke-static {v5, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    move-result v4

    .line 142
    if-eqz v4, :cond_2

    .line 143
    .line 144
    new-instance v4, Lcom/apple/android/music/settings2/model/b$b$b;

    .line 145
    .line 146
    invoke-virtual/range {p0 .. p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 147
    .line 148
    .line 149
    move-result-object v5

    .line 150
    invoke-virtual {v5}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 151
    .line 152
    .line 153
    move-result-object v5

    .line 154
    const v6, 0x7f140177

    .line 155
    .line 156
    .line 157
    invoke-virtual {v5, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v5

    .line 161
    const-string v6, "getString(...)"

    .line 162
    .line 163
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    const/4 v8, 0x0

    .line 167
    const/4 v9, 0x0

    .line 168
    const/4 v6, 0x0

    .line 169
    const/4 v7, 0x0

    .line 170
    const/16 v11, 0x1be

    .line 171
    .line 172
    invoke-direct/range {v4 .. v11}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    .line 173
    .line 174
    .line 175
    :goto_1
    move-object/from16 v10, p4

    .line 176
    .line 177
    goto/16 :goto_0

    .line 178
    .line 179
    :cond_2
    new-instance v0, Lai/n;

    .line 180
    .line 181
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 182
    .line 183
    .line 184
    throw v0

    .line 185
    :cond_3
    invoke-static {}, LBd/c;->i()Lci/b;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    .line 190
    .line 191
    .line 192
    move-result v1

    .line 193
    const/16 v2, 0x3b

    .line 194
    .line 195
    if-nez v1, :cond_4

    .line 196
    .line 197
    new-instance v1, Lcom/apple/android/music/settings2/model/b$a;

    .line 198
    .line 199
    invoke-direct {v1, v12, v3, v12, v2}, Lcom/apple/android/music/settings2/model/b$a;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/CharSequence;I)V

    .line 200
    .line 201
    .line 202
    invoke-virtual {v0, v1}, Lci/b;->add(Ljava/lang/Object;)Z

    .line 203
    .line 204
    .line 205
    :cond_4
    if-eqz v4, :cond_5

    .line 206
    .line 207
    new-instance v1, Lcom/apple/android/music/settings2/model/b$a;

    .line 208
    .line 209
    invoke-static {v4}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 210
    .line 211
    .line 212
    move-result-object v3

    .line 213
    invoke-direct {v1, v12, v3, v12, v2}, Lcom/apple/android/music/settings2/model/b$a;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/CharSequence;I)V

    .line 214
    .line 215
    .line 216
    invoke-virtual {v0, v1}, Lci/b;->add(Ljava/lang/Object;)Z

    .line 217
    .line 218
    .line 219
    :cond_5
    invoke-static {v0}, LBd/c;->d(Lci/b;)Lci/b;

    .line 220
    .line 221
    .line 222
    move-result-object v0

    .line 223
    return-object v0
.end method

.method public final getSettingsManager()Lja/E0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;->settingsManager:Lja/E0;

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
            "Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$c;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;->state:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final onFamilyMemberDetails(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/common/viewmodel/FamilyViewModel;",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$b;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    instance-of v3, v2, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$e;

    .line 8
    .line 9
    if-eqz v3, :cond_0

    .line 10
    .line 11
    move-object v3, v2

    .line 12
    check-cast v3, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$e;

    .line 13
    .line 14
    iget v4, v3, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$e;->d:I

    .line 15
    .line 16
    const/high16 v5, -0x80000000

    .line 17
    .line 18
    and-int v6, v4, v5

    .line 19
    .line 20
    if-eqz v6, :cond_0

    .line 21
    .line 22
    sub-int/2addr v4, v5

    .line 23
    iput v4, v3, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$e;->d:I

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    new-instance v3, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$e;

    .line 27
    .line 28
    invoke-direct {v3, v0, v2}, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$e;-><init>(Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;Lkotlin/coroutines/Continuation;)V

    .line 29
    .line 30
    .line 31
    :goto_0
    iget-object v2, v3, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$e;->b:Ljava/lang/Object;

    .line 32
    .line 33
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 34
    .line 35
    iget v5, v3, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$e;->d:I

    .line 36
    .line 37
    const/4 v6, 0x0

    .line 38
    const/4 v7, 0x1

    .line 39
    if-eqz v5, :cond_2

    .line 40
    .line 41
    if-ne v5, v7, :cond_1

    .line 42
    .line 43
    iget-object v0, v3, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$e;->a:Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;

    .line 44
    .line 45
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    goto/16 :goto_2

    .line 49
    .line 50
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 51
    .line 52
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 53
    .line 54
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw v0

    .line 58
    :cond_2
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual/range {p2 .. p2}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudBaseResponse;->isSuccess()Z

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    if-nez v2, :cond_4

    .line 66
    .line 67
    invoke-virtual/range {p2 .. p2}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudBaseResponse;->getStatus()I

    .line 68
    .line 69
    .line 70
    iget-object v2, v0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;->_state:LQj/j0;

    .line 71
    .line 72
    :cond_3
    invoke-interface {v2}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    move-object v3, v0

    .line 77
    check-cast v3, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$c;

    .line 78
    .line 79
    const/4 v8, 0x0

    .line 80
    const/4 v9, 0x0

    .line 81
    const/4 v4, 0x0

    .line 82
    const/4 v5, 0x0

    .line 83
    const/4 v6, 0x0

    .line 84
    const/4 v7, 0x0

    .line 85
    const/16 v10, 0x7b

    .line 86
    .line 87
    invoke-static/range {v3 .. v10}, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$c;->a(Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$c;Lci/b;Lc9/e;ZLjava/lang/Boolean;ZZI)Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$c;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    invoke-interface {v2, v0, v1}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    if-eqz v0, :cond_3

    .line 96
    .line 97
    sget-object v0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$b$c;->a:Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$b$c;

    .line 98
    .line 99
    return-object v0

    .line 100
    :cond_4
    invoke-virtual/range {p2 .. p2}, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->isMemberOfFamily()Z

    .line 101
    .line 102
    .line 103
    move-result v2

    .line 104
    if-nez v2, :cond_7

    .line 105
    .line 106
    iget-object v2, v0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;->_state:LQj/j0;

    .line 107
    .line 108
    :cond_5
    invoke-interface {v2}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    move-object v3, v0

    .line 113
    check-cast v3, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$c;

    .line 114
    .line 115
    const/4 v8, 0x0

    .line 116
    const/4 v9, 0x0

    .line 117
    const/4 v4, 0x0

    .line 118
    const/4 v5, 0x0

    .line 119
    const/4 v6, 0x0

    .line 120
    const/4 v7, 0x0

    .line 121
    const/16 v10, 0x7b

    .line 122
    .line 123
    invoke-static/range {v3 .. v10}, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$c;->a(Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$c;Lci/b;Lc9/e;ZLjava/lang/Boolean;ZZI)Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$c;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    invoke-interface {v2, v0, v1}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    move-result v0

    .line 131
    if-eqz v0, :cond_5

    .line 132
    .line 133
    invoke-virtual/range {p2 .. p2}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudBaseResponse;->getStatusMessage()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    if-nez v0, :cond_6

    .line 138
    .line 139
    sget-object v0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$b$a;->a:Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$b$a;

    .line 140
    .line 141
    return-object v0

    .line 142
    :cond_6
    new-instance v0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$b$b;

    .line 143
    .line 144
    invoke-virtual/range {p2 .. p2}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudBaseResponse;->getTitle()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    invoke-virtual/range {p2 .. p2}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudBaseResponse;->getStatusMessage()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v2

    .line 152
    invoke-direct {v0, v1, v2}, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    return-object v0

    .line 156
    :cond_7
    move-object/from16 v5, p2

    .line 157
    .line 158
    iput-object v5, v0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;->latestResponse:Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;

    .line 159
    .line 160
    invoke-virtual {v5}, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->isShowAddMemberButton()Z

    .line 161
    .line 162
    .line 163
    move-result v2

    .line 164
    iput-boolean v2, v0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;->serverAllowsAddMember:Z

    .line 165
    .line 166
    invoke-virtual {v5}, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->getFamily()Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamily;

    .line 167
    .line 168
    .line 169
    move-result-object v2

    .line 170
    if-eqz v2, :cond_8

    .line 171
    .line 172
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamily;->getOrganizer()J

    .line 173
    .line 174
    .line 175
    move-result-wide v8

    .line 176
    new-instance v2, Ljava/lang/Long;

    .line 177
    .line 178
    invoke-direct {v2, v8, v9}, Ljava/lang/Long;-><init>(J)V

    .line 179
    .line 180
    .line 181
    goto :goto_1

    .line 182
    :cond_8
    move-object v2, v6

    .line 183
    :goto_1
    invoke-virtual {v1, v2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->setOrganizerDsid(Ljava/lang/Long;)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {v5}, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->getMaximumChildAccountAge()I

    .line 187
    .line 188
    .line 189
    move-result v2

    .line 190
    invoke-virtual {v1, v2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->setMaximumChildAge(I)V

    .line 191
    .line 192
    .line 193
    sget-object v1, Lja/L0;->a:Lja/L0;

    .line 194
    .line 195
    iput-object v0, v3, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$e;->a:Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;

    .line 196
    .line 197
    iput v7, v3, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$e;->d:I

    .line 198
    .line 199
    invoke-static {}, Lja/L0;->a()Lja/E0;

    .line 200
    .line 201
    .line 202
    move-result-object v1

    .line 203
    sget-object v2, Lja/L0;->j:LO2/e$a;

    .line 204
    .line 205
    invoke-virtual {v1, v2, v3}, Lja/E0;->f(LO2/e$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object v2

    .line 209
    if-ne v2, v4, :cond_9

    .line 210
    .line 211
    return-object v4

    .line 212
    :cond_9
    :goto_2
    check-cast v2, Ljava/lang/String;

    .line 213
    .line 214
    if-eqz v2, :cond_c

    .line 215
    .line 216
    const-string v1, "true"

    .line 217
    .line 218
    invoke-virtual {v2, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 219
    .line 220
    .line 221
    move-result v1

    .line 222
    if-eqz v1, :cond_a

    .line 223
    .line 224
    sget-object v6, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 225
    .line 226
    goto :goto_3

    .line 227
    :cond_a
    const-string v1, "false"

    .line 228
    .line 229
    invoke-virtual {v2, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 230
    .line 231
    .line 232
    move-result v1

    .line 233
    if-eqz v1, :cond_b

    .line 234
    .line 235
    sget-object v6, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 236
    .line 237
    :cond_b
    :goto_3
    if-eqz v6, :cond_c

    .line 238
    .line 239
    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    .line 240
    .line 241
    .line 242
    move-result v7

    .line 243
    :cond_c
    move v11, v7

    .line 244
    iget-object v1, v0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;->_state:LQj/j0;

    .line 245
    .line 246
    :cond_d
    invoke-interface {v1}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 247
    .line 248
    .line 249
    move-result-object v2

    .line 250
    move-object v8, v2

    .line 251
    check-cast v8, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$c;

    .line 252
    .line 253
    const/4 v13, 0x0

    .line 254
    const/4 v14, 0x0

    .line 255
    const/4 v9, 0x0

    .line 256
    const/4 v10, 0x0

    .line 257
    const/4 v12, 0x0

    .line 258
    const/16 v15, 0x73

    .line 259
    .line 260
    invoke-static/range {v8 .. v15}, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$c;->a(Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$c;Lci/b;Lc9/e;ZLjava/lang/Boolean;ZZI)Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$c;

    .line 261
    .line 262
    .line 263
    move-result-object v3

    .line 264
    invoke-interface {v1, v2, v3}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 265
    .line 266
    .line 267
    move-result v2

    .line 268
    if-eqz v2, :cond_d

    .line 269
    .line 270
    invoke-direct {v0}, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;->rebuildItems()V

    .line 271
    .line 272
    .line 273
    invoke-direct {v0}, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;->requestMissingProfileImages()V

    .line 274
    .line 275
    .line 276
    sget-object v0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$b$c;->a:Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$b$c;

    .line 277
    .line 278
    return-object v0
.end method

.method public final onSharedPaymentDetails(Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;)V
    .locals 11

    .line 1
    const-string v0, "payment"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;->getVerificationType()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const-string v1, "SKIP"

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget-object v1, p0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;->_state:LQj/j0;

    .line 17
    .line 18
    :cond_0
    invoke-interface {v1}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    move-object v3, v2

    .line 23
    check-cast v3, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$c;

    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;->getCreditCardImageUrl()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    const/4 v5, 0x0

    .line 30
    if-eqz v4, :cond_1

    .line 31
    .line 32
    invoke-static {v4}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 33
    .line 34
    .line 35
    move-result v6

    .line 36
    if-nez v6, :cond_1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    move-object v4, v5

    .line 40
    :goto_0
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;->getCardDetails()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v6

    .line 44
    if-eqz v6, :cond_2

    .line 45
    .line 46
    invoke-static {v6}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 47
    .line 48
    .line 49
    move-result v7

    .line 50
    if-nez v7, :cond_2

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_2
    move-object v6, v5

    .line 54
    :goto_1
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;->getCardFooter()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v7

    .line 58
    if-eqz v7, :cond_3

    .line 59
    .line 60
    invoke-static {v7}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 61
    .line 62
    .line 63
    move-result v8

    .line 64
    if-nez v8, :cond_3

    .line 65
    .line 66
    move-object v5, v7

    .line 67
    :cond_3
    new-instance v7, Lc9/e;

    .line 68
    .line 69
    invoke-direct {v7, v4, v6, v5}, Lc9/e;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    move-object v5, v7

    .line 73
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 74
    .line 75
    .line 76
    move-result-object v7

    .line 77
    const/4 v8, 0x0

    .line 78
    const/4 v9, 0x0

    .line 79
    const/4 v4, 0x0

    .line 80
    const/4 v6, 0x0

    .line 81
    const/16 v10, 0x6d

    .line 82
    .line 83
    invoke-static/range {v3 .. v10}, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$c;->a(Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$c;Lci/b;Lc9/e;ZLjava/lang/Boolean;ZZI)Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$c;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    invoke-interface {v1, v2, v3}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v2

    .line 91
    if-eqz v2, :cond_0

    .line 92
    .line 93
    invoke-direct {p0}, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;->rebuildItems()V

    .line 94
    .line 95
    .line 96
    return-void
.end method
