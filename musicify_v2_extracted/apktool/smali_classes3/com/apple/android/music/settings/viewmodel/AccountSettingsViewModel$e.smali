.class public final Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel$e;
.super Lei/a;
.source "MusicApp"

# interfaces
.implements LNj/D;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel;->loadSocialProfile()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel;)V
    .locals 1

    .line 1
    sget-object v0, LNj/D$a;->a:LNj/D$a;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel$e;->a:Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel;

    .line 4
    .line 5
    invoke-direct {p0, v0}, Lei/a;-><init>(Lei/e$b;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final handleException(Lei/e;Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel$e;->a:Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel;

    .line 5
    .line 6
    invoke-static {p0}, Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel;->access$get_userProfileResult$p(Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    new-instance p1, Lcom/apple/android/music/common/T0;

    .line 11
    .line 12
    sget-object v0, Lcom/apple/android/music/common/U0;->FAIL:Lcom/apple/android/music/common/U0;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-direct {p1, v0, v1, p2}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 16
    .line 17
    .line 18
    invoke-static {p0, p1}, Lcom/apple/android/music/utils/ExtensionsKt;->x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
