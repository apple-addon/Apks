.class public Lcom/apple/android/music/common/ExplicitSettingViewModel;
.super Landroidx/lifecycle/AndroidViewModel;
.source "MusicApp"


# instance fields
.field private currentExplicitSettingUsed:Ljava/lang/Boolean;


# direct methods
.method public constructor <init>(Landroid/app/Application;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Landroidx/lifecycle/AndroidViewModel;-><init>(Landroid/app/Application;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    iput-object p1, p0, Lcom/apple/android/music/common/ExplicitSettingViewModel;->currentExplicitSettingUsed:Ljava/lang/Boolean;

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public getCurrentExplicitSettingUsed()Ljava/lang/Boolean;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/ExplicitSettingViewModel;->currentExplicitSettingUsed:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public setCurrentExplicitSettingUsed(Z)V
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lcom/apple/android/music/common/ExplicitSettingViewModel;->currentExplicitSettingUsed:Ljava/lang/Boolean;

    .line 6
    .line 7
    return-void
.end method
