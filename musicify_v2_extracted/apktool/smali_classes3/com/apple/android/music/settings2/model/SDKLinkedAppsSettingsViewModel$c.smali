.class public final Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$c;
.super Lei/a;
.source "MusicApp"

# interfaces
.implements LNj/D;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;->loadLinkedApps()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;)V
    .locals 1

    .line 1
    sget-object v0, LNj/D$a;->a:LNj/D$a;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$c;->a:Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;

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
    .locals 4

    .line 1
    invoke-static {}, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$c;->a:Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;

    .line 5
    .line 6
    invoke-static {p0}, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;->access$get_state$p(Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;)LQj/j0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    :cond_0
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    move-object p2, p1

    .line 15
    check-cast p2, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;

    .line 16
    .line 17
    sget-object v0, Lbi/x;->a:Lbi/x;

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    const/4 v2, 0x0

    .line 21
    const/16 v3, 0xe

    .line 22
    .line 23
    invoke-static {p2, v0, v1, v2, v3}, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;->a(Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;Ljava/util/List;ZLjava/util/Set;I)Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    invoke-interface {p0, p1, p2}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_0

    .line 32
    .line 33
    return-void
.end method
