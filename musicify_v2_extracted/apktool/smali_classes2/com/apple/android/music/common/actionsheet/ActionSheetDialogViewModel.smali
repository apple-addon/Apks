.class public final Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;
.super Landroidx/lifecycle/AndroidViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\t\u0008\u0007\u0018\u0000 \'2\u00020\u0001:\u0001(B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\u00082\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000bH\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0019\u0010\u0010\u001a\u00020\r2\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000bH\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u000fJ\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J=\u0010\u001d\u001a\u00020\r2\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000b2\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\n\u0008\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\r2\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\u0008\u001f\u0010\u000fR$\u0010!\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008!\u0010\"\u001a\u0004\u0008#\u0010$\"\u0004\u0008%\u0010&\u00a8\u0006)"
    }
    d2 = {
        "Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;",
        "Landroidx/lifecycle/AndroidViewModel;",
        "Landroid/app/Application;",
        "application",
        "<init>",
        "(Landroid/app/Application;)V",
        "Lcom/apple/android/music/model/BaseContentItem;",
        "item",
        "",
        "isItemAllowedInML",
        "(Lcom/apple/android/music/model/BaseContentItem;)Z",
        "Lcom/apple/android/music/common/activity/BaseActivity;",
        "activity",
        "",
        "showMaxPinItemsReachedDialog",
        "(Lcom/apple/android/music/common/activity/BaseActivity;)V",
        "showAutomaticallyDownloadLibraryPinsConfirmDialog",
        "Landroid/content/Context;",
        "context",
        "Ljava/util/Locale;",
        "desiredLocale",
        "Landroid/content/res/Resources;",
        "getLocalizedResources",
        "(Landroid/content/Context;Ljava/util/Locale;)Landroid/content/res/Resources;",
        "",
        "defaultPinAction",
        "pinOperation",
        "LF9/o$b;",
        "callback",
        "setPinLibraryItemStatus",
        "(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/BaseContentItem;IILF9/o$b;)V",
        "showDownloadLibraryPinDialog",
        "Lcom/apple/android/music/common/actionsheet/t;",
        "dataSource",
        "Lcom/apple/android/music/common/actionsheet/t;",
        "getDataSource",
        "()Lcom/apple/android/music/common/actionsheet/t;",
        "setDataSource",
        "(Lcom/apple/android/music/common/actionsheet/t;)V",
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

.field public static final Companion:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$a;

.field private static final SHOW_DOWNLOAD_PINNED_ITEMS_DIALOG_AT_SECOND_ITEM:I = 0x2

.field private static final TAG:Ljava/lang/String; = "ActionSheetDialogViewModel"


# instance fields
.field private dataSource:Lcom/apple/android/music/common/actionsheet/t;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;->Companion:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$a;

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
    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;->showAutomaticallyDownloadLibraryPinsConfirmDialog$lambda$7(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$showAutomaticallyDownloadLibraryPinsConfirmDialog(Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;Lcom/apple/android/music/common/activity/BaseActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;->showAutomaticallyDownloadLibraryPinsConfirmDialog(Lcom/apple/android/music/common/activity/BaseActivity;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$showMaxPinItemsReachedDialog(Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;Lcom/apple/android/music/common/activity/BaseActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;->showMaxPinItemsReachedDialog(Lcom/apple/android/music/common/activity/BaseActivity;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/common/activity/BaseActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;->showMaxPinItemsReachedDialog$lambda$3$lambda$2(Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/common/activity/BaseActivity;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;->showAutomaticallyDownloadLibraryPinsConfirmDialog$lambda$5(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final getLocalizedResources(Landroid/content/Context;Ljava/util/Locale;)Landroid/content/res/Resources;
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v0, "getConfiguration(...)"

    .line 10
    .line 11
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    new-instance v0, Landroid/content/res/Configuration;

    .line 15
    .line 16
    invoke-direct {v0, p0}, Landroid/content/res/Configuration;-><init>(Landroid/content/res/Configuration;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, p2}, Landroid/content/res/Configuration;->setLocale(Ljava/util/Locale;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1, v0}, Landroid/content/Context;->createConfigurationContext(Landroid/content/res/Configuration;)Landroid/content/Context;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    const-string p1, "getResources(...)"

    .line 31
    .line 32
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    return-object p0
.end method

.method private final isItemAllowedInML(Lcom/apple/android/music/model/BaseContentItem;)Z
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-static {}, LA/b;->g()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    sget-object p0, LQb/a;->a:LQb/a;

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    invoke-static {}, LQb/a;->h()Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    if-eqz p0, :cond_0

    .line 19
    .line 20
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    invoke-static {p0}, LF9/o;->r(I)Z

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    if-eqz p0, :cond_0

    .line 29
    .line 30
    const/4 p0, 0x1

    .line 31
    return p0

    .line 32
    :cond_0
    const/4 p0, 0x0

    .line 33
    return p0
.end method

.method public static synthetic setPinLibraryItemStatus$default(Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/BaseContentItem;IILF9/o$b;ILjava/lang/Object;)V
    .locals 6

    .line 1
    and-int/lit8 p6, p6, 0x10

    .line 2
    .line 3
    if-eqz p6, :cond_0

    .line 4
    .line 5
    const/4 p5, 0x0

    .line 6
    :cond_0
    move-object v0, p0

    .line 7
    move-object v1, p1

    .line 8
    move-object v2, p2

    .line 9
    move v3, p3

    .line 10
    move v4, p4

    .line 11
    move-object v5, p5

    .line 12
    invoke-virtual/range {v0 .. v5}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;->setPinLibraryItemStatus(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/BaseContentItem;IILF9/o$b;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method private final showAutomaticallyDownloadLibraryPinsConfirmDialog(Lcom/apple/android/music/common/activity/BaseActivity;)V
    .locals 8

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sget-object v1, Lcom/apple/android/music/commerce/fragments/b$e;->HORIZONTAL:Lcom/apple/android/music/commerce/fragments/b$e;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    const v3, 0x7f140600

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-object v3, v2

    .line 21
    :goto_0
    if-eqz p1, :cond_1

    .line 22
    .line 23
    const v4, 0x7f1405ff

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move-object v4, v2

    .line 32
    :goto_1
    new-instance v5, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 33
    .line 34
    if-eqz p1, :cond_2

    .line 35
    .line 36
    const v6, 0x7f140797

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v6

    .line 43
    goto :goto_2

    .line 44
    :cond_2
    move-object v6, v2

    .line 45
    :goto_2
    new-instance v7, Lcom/apple/android/music/common/actionsheet/y;

    .line 46
    .line 47
    invoke-direct {v7, p0, p1}, Lcom/apple/android/music/common/actionsheet/y;-><init>(Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;Lcom/apple/android/music/common/activity/BaseActivity;)V

    .line 48
    .line 49
    .line 50
    invoke-direct {v5, v6, v7}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    new-instance v5, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 57
    .line 58
    if-eqz p1, :cond_3

    .line 59
    .line 60
    const v2, 0x7f14028a

    .line 61
    .line 62
    .line 63
    invoke-virtual {p1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    :cond_3
    new-instance v6, Lcom/apple/android/music/common/actionsheet/z;

    .line 68
    .line 69
    const/4 v7, 0x0

    .line 70
    invoke-direct {v6, p1, p0, v7}, Lcom/apple/android/music/common/actionsheet/z;-><init>(Lcom/apple/android/music/common/R0$a;Ljava/lang/Object;I)V

    .line 71
    .line 72
    .line 73
    invoke-direct {v5, v2, v6}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    if-eqz p1, :cond_5

    .line 80
    .line 81
    new-instance p0, Lcom/apple/android/music/commerce/fragments/b$c;

    .line 82
    .line 83
    invoke-direct {p0}, Lcom/apple/android/music/commerce/fragments/b$c;-><init>()V

    .line 84
    .line 85
    .line 86
    iput-object v3, p0, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 87
    .line 88
    iput-object v4, p0, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 89
    .line 90
    iput-object v0, p0, Lcom/apple/android/music/commerce/fragments/b$c;->c:Ljava/util/ArrayList;

    .line 91
    .line 92
    const/4 v0, 0x1

    .line 93
    iput-boolean v0, p0, Lcom/apple/android/music/commerce/fragments/b$c;->d:Z

    .line 94
    .line 95
    if-eqz v1, :cond_4

    .line 96
    .line 97
    iput-object v1, p0, Lcom/apple/android/music/commerce/fragments/b$c;->f:Lcom/apple/android/music/commerce/fragments/b$e;

    .line 98
    .line 99
    :cond_4
    invoke-virtual {p1, p0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->l0(Lcom/apple/android/music/commerce/fragments/b$c;)V

    .line 100
    .line 101
    .line 102
    :cond_5
    return-void
.end method

.method private static final showAutomaticallyDownloadLibraryPinsConfirmDialog$lambda$5(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;Landroid/view/View;)V
    .locals 12

    .line 1
    sget-object p2, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-static {p2}, LL6/a;->d(Landroid/content/Context;)LL6/a;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-virtual {p2, v0}, LL6/a;->c(Z)V

    .line 13
    .line 14
    .line 15
    sget-object p2, Lja/Y;->a:Lja/Y;

    .line 16
    .line 17
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    invoke-static {}, Lja/Y;->j()Lja/E0;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 25
    .line 26
    sget-object v1, Lja/Y;->b:LO2/e$a;

    .line 27
    .line 28
    invoke-virtual {p2, v1, v0}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    if-eqz p0, :cond_0

    .line 32
    .line 33
    new-instance v11, Ljava/util/HashMap;

    .line 34
    .line 35
    invoke-direct {v11}, Ljava/util/HashMap;-><init>()V

    .line 36
    .line 37
    .line 38
    sget-object p2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 39
    .line 40
    invoke-virtual {p2}, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->getActionName()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    const-string v1, "actionType"

    .line 45
    .line 46
    invoke-virtual {v11, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    const-string v0, "targetId"

    .line 50
    .line 51
    const-string v1, "NotNow"

    .line 52
    .line 53
    invoke-virtual {v11, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 57
    .line 58
    const-string v1, "US"

    .line 59
    .line 60
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    invoke-direct {p1, p0, v0}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;->getLocalizedResources(Landroid/content/Context;Ljava/util/Locale;)Landroid/content/res/Resources;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    const v0, 0x7f140600

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    const-string v1, "getString(...)"

    .line 75
    .line 76
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    const-string v2, " "

    .line 80
    .line 81
    const-string v3, ""

    .line 82
    .line 83
    invoke-static {v0, v2, v3}, LGj/w;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v5

    .line 87
    const v0, 0x7f1405ff

    .line 88
    .line 89
    .line 90
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v6

    .line 94
    invoke-static {v6, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    sget-object p1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickDialogId;->DOWNLOAD_PINS:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickDialogId;

    .line 98
    .line 99
    invoke-virtual {p1}, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickDialogId;->getId()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    sget-object p1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickDialogType;->OK_CANCEL:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickDialogType;

    .line 104
    .line 105
    invoke-virtual {p1}, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickDialogType;->getDialogType()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v4

    .line 109
    const-string p1, "Turn On"

    .line 110
    .line 111
    const-string v0, "Not Now"

    .line 112
    .line 113
    filled-new-array {p1, v0}, [Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v7

    .line 117
    sget-object p1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 118
    .line 119
    invoke-virtual {p1}, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->getTargetName()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v9

    .line 123
    invoke-virtual {p2}, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->getActionName()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v10

    .line 127
    const-string v8, "NotNow"

    .line 128
    .line 129
    move-object v2, p0

    .line 130
    invoke-static/range {v2 .. v11}, Lcom/apple/android/music/metrics/b;->y(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)V

    .line 131
    .line 132
    .line 133
    :cond_0
    return-void
.end method

.method private static final showAutomaticallyDownloadLibraryPinsConfirmDialog$lambda$7(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;Landroid/view/View;)V
    .locals 12

    .line 1
    sget-object p2, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-static {p2}, LL6/a;->d(Landroid/content/Context;)LL6/a;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    const/4 v0, 0x1

    .line 12
    invoke-virtual {p2, v0}, LL6/a;->c(Z)V

    .line 13
    .line 14
    .line 15
    sget-object p2, Lja/Y;->a:Lja/Y;

    .line 16
    .line 17
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    invoke-static {}, Lja/Y;->j()Lja/E0;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 25
    .line 26
    sget-object v1, Lja/Y;->b:LO2/e$a;

    .line 27
    .line 28
    invoke-virtual {p2, v1, v0}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    if-eqz p0, :cond_0

    .line 32
    .line 33
    new-instance v11, Ljava/util/HashMap;

    .line 34
    .line 35
    invoke-direct {v11}, Ljava/util/HashMap;-><init>()V

    .line 36
    .line 37
    .line 38
    sget-object p2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 39
    .line 40
    invoke-virtual {p2}, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->getActionName()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    const-string v1, "actionType"

    .line 45
    .line 46
    invoke-virtual {v11, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    const-string v0, "targetId"

    .line 50
    .line 51
    const-string v1, "TurnOn"

    .line 52
    .line 53
    invoke-virtual {v11, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 57
    .line 58
    const-string v1, "US"

    .line 59
    .line 60
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    invoke-direct {p1, p0, v0}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;->getLocalizedResources(Landroid/content/Context;Ljava/util/Locale;)Landroid/content/res/Resources;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    const v0, 0x7f140600

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    const-string v1, "getString(...)"

    .line 75
    .line 76
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    const-string v2, " "

    .line 80
    .line 81
    const-string v3, ""

    .line 82
    .line 83
    invoke-static {v0, v2, v3}, LGj/w;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v5

    .line 87
    const v0, 0x7f1405ff

    .line 88
    .line 89
    .line 90
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v6

    .line 94
    invoke-static {v6, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    sget-object p1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickDialogId;->DOWNLOAD_PINS:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickDialogId;

    .line 98
    .line 99
    invoke-virtual {p1}, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickDialogId;->getId()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    sget-object p1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickDialogType;->OK_CANCEL:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickDialogType;

    .line 104
    .line 105
    invoke-virtual {p1}, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickDialogType;->getDialogType()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v4

    .line 109
    const-string p1, "Turn On"

    .line 110
    .line 111
    const-string v0, "Not Now"

    .line 112
    .line 113
    filled-new-array {p1, v0}, [Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v7

    .line 117
    sget-object p1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 118
    .line 119
    invoke-virtual {p1}, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->getTargetName()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v9

    .line 123
    invoke-virtual {p2}, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->getActionName()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v10

    .line 127
    const-string v8, "TurnOn"

    .line 128
    .line 129
    move-object v2, p0

    .line 130
    invoke-static/range {v2 .. v11}, Lcom/apple/android/music/metrics/b;->y(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)V

    .line 131
    .line 132
    .line 133
    :cond_0
    return-void
.end method

.method private final showMaxPinItemsReachedDialog(Lcom/apple/android/music/common/activity/BaseActivity;)V
    .locals 4

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance v0, Ljava/util/ArrayList;

    .line 4
    .line 5
    const/4 v1, 0x2

    .line 6
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 7
    .line 8
    .line 9
    new-instance v1, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 10
    .line 11
    const v2, 0x7f1407a7

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    new-instance v3, Lcom/apple/android/music/common/actionsheet/x;

    .line 19
    .line 20
    invoke-direct {v3, p0, p1, p1}, Lcom/apple/android/music/common/actionsheet/x;-><init>(Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/common/activity/BaseActivity;)V

    .line 21
    .line 22
    .line 23
    invoke-direct {v1, v2, v3}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 24
    .line 25
    .line 26
    invoke-static {v0, v1}, LI6/P;->d(Ljava/util/ArrayList;Lcom/apple/android/music/commerce/fragments/b$d;)Lcom/apple/android/music/commerce/fragments/b$c;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    const v1, 0x7f14060e

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    iput-object v1, p0, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 38
    .line 39
    const v1, 0x7f14060d

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    iput-object v1, p0, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 47
    .line 48
    iput-object v0, p0, Lcom/apple/android/music/commerce/fragments/b$c;->c:Ljava/util/ArrayList;

    .line 49
    .line 50
    invoke-virtual {p1, p0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->l0(Lcom/apple/android/music/commerce/fragments/b$c;)V

    .line 51
    .line 52
    .line 53
    :cond_0
    return-void
.end method

.method private static final showMaxPinItemsReachedDialog$lambda$3$lambda$2(Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/common/activity/BaseActivity;Landroid/view/View;)V
    .locals 10

    .line 1
    new-instance v9, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v9}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object p3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 7
    .line 8
    invoke-virtual {p3}, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->getActionName()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "actionType"

    .line 13
    .line 14
    invoke-virtual {v9, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    const-string v0, "targetId"

    .line 18
    .line 19
    const-string v1, "OK"

    .line 20
    .line 21
    invoke-virtual {v9, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 25
    .line 26
    const-string v2, "US"

    .line 27
    .line 28
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;->getLocalizedResources(Landroid/content/Context;Ljava/util/Locale;)Landroid/content/res/Resources;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    const p1, 0x7f14060e

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    const-string v0, "getString(...)"

    .line 43
    .line 44
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    const-string v2, " "

    .line 48
    .line 49
    const-string v3, ""

    .line 50
    .line 51
    invoke-static {p1, v2, v3}, LGj/w;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    const p1, 0x7f14060d

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    invoke-static {v4, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    sget-object p0, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickDialogId;->PINNED_CONTENT:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickDialogId;

    .line 66
    .line 67
    invoke-virtual {p0}, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickDialogId;->getId()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    sget-object p1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickDialogType;->OK:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickDialogType;

    .line 72
    .line 73
    invoke-virtual {p1}, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickDialogType;->getDialogType()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    filled-new-array {v1}, [Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v5

    .line 81
    sget-object p1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 82
    .line 83
    invoke-virtual {p1}, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->getTargetName()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v7

    .line 87
    invoke-virtual {p3}, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->getActionName()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v8

    .line 91
    const-string v6, "OK"

    .line 92
    .line 93
    move-object v1, p0

    .line 94
    move-object v0, p2

    .line 95
    invoke-static/range {v0 .. v9}, Lcom/apple/android/music/metrics/b;->y(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)V

    .line 96
    .line 97
    .line 98
    return-void
.end method


# virtual methods
.method public final getDataSource()Lcom/apple/android/music/common/actionsheet/t;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;->dataSource:Lcom/apple/android/music/common/actionsheet/t;

    .line 2
    .line 3
    return-object p0
.end method

.method public final setDataSource(Lcom/apple/android/music/common/actionsheet/t;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;->dataSource:Lcom/apple/android/music/common/actionsheet/t;

    .line 2
    .line 3
    return-void
.end method

.method public final setPinLibraryItemStatus(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/BaseContentItem;IILF9/o$b;)V
    .locals 10

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x1

    .line 14
    if-ne v0, v1, :cond_2

    .line 15
    .line 16
    if-nez p2, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-direct {p0, p2}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;->isItemAllowedInML(Lcom/apple/android/music/model/BaseContentItem;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 27
    .line 28
    .line 29
    move-result-object v8

    .line 30
    sget-object v0, LNj/D$a;->a:LNj/D$a;

    .line 31
    .line 32
    new-instance v9, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$b;

    .line 33
    .line 34
    invoke-direct {v9, v0}, Lei/a;-><init>(Lei/e$b;)V

    .line 35
    .line 36
    .line 37
    new-instance v0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$c;

    .line 38
    .line 39
    const/4 v7, 0x0

    .line 40
    move-object v2, p0

    .line 41
    move-object v3, p1

    .line 42
    move-object v4, p2

    .line 43
    move v5, p3

    .line 44
    move v1, p4

    .line 45
    move-object v6, p5

    .line 46
    invoke-direct/range {v0 .. v7}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$c;-><init>(ILcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/BaseContentItem;ILF9/o$b;Lkotlin/coroutines/Continuation;)V

    .line 47
    .line 48
    .line 49
    const/4 v1, 0x2

    .line 50
    const/4 v2, 0x0

    .line 51
    invoke-static {v8, v9, v2, v0, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 52
    .line 53
    .line 54
    :cond_2
    :goto_0
    return-void
.end method

.method public final showDownloadLibraryPinDialog(Lcom/apple/android/music/common/activity/BaseActivity;)V
    .locals 4

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-static {v0}, LNj/H;->g(LNj/G;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    :goto_0
    return-void

    .line 15
    :cond_1
    sget-object v0, Lja/Y;->a:Lja/Y;

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    invoke-static {}, Lja/Y;->j()Lja/E0;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 25
    .line 26
    sget-object v2, Lja/Y;->g:LO2/e$a;

    .line 27
    .line 28
    invoke-virtual {v0, v2, v1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sget-object v1, LNj/D$a;->a:LNj/D$a;

    .line 36
    .line 37
    new-instance v2, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$d;

    .line 38
    .line 39
    invoke-direct {v2, v1}, Lei/a;-><init>(Lei/e$b;)V

    .line 40
    .line 41
    .line 42
    new-instance v1, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$e;

    .line 43
    .line 44
    const/4 v3, 0x0

    .line 45
    invoke-direct {v1, p0, p1, v3}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$e;-><init>(Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;Lcom/apple/android/music/common/activity/BaseActivity;Lkotlin/coroutines/Continuation;)V

    .line 46
    .line 47
    .line 48
    const/4 p0, 0x2

    .line 49
    invoke-static {v0, v2, v3, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 50
    .line 51
    .line 52
    return-void
.end method
