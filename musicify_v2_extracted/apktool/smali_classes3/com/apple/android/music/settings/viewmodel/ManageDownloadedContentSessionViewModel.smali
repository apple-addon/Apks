.class public Lcom/apple/android/music/settings/viewmodel/ManageDownloadedContentSessionViewModel;
.super Landroidx/lifecycle/AndroidViewModel;
.source "MusicApp"


# annotations
.annotation runtime Ljava/lang/Deprecated;
.end annotation


# instance fields
.field private idsToRequery:Ljava/util/HashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashSet<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field private viewModelStartedContentSession:Landroidx/lifecycle/b0;


# direct methods
.method public constructor <init>(Landroid/app/Application;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Landroidx/lifecycle/AndroidViewModel;-><init>(Landroid/app/Application;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Ljava/util/HashSet;

    .line 5
    .line 6
    invoke-direct {p1}, Ljava/util/HashSet;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/android/music/settings/viewmodel/ManageDownloadedContentSessionViewModel;->idsToRequery:Ljava/util/HashSet;

    .line 10
    .line 11
    return-void
.end method

.method private isStartedManageDownloadContentSession()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings/viewmodel/ManageDownloadedContentSessionViewModel;->viewModelStartedContentSession:Landroidx/lifecycle/b0;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x1

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    return p0
.end method

.method private onSessionEnd()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/settings/viewmodel/ManageDownloadedContentSessionViewModel;->idsToRequery:Ljava/util/HashSet;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/HashSet;->clear()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput-object v0, p0, Lcom/apple/android/music/settings/viewmodel/ManageDownloadedContentSessionViewModel;->viewModelStartedContentSession:Landroidx/lifecycle/b0;

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public addItemNeedRequery(J)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings/viewmodel/ManageDownloadedContentSessionViewModel;->idsToRequery:Ljava/util/HashSet;

    .line 2
    .line 3
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public isViewModelStartedDownladedContentSession(Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;)Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings/viewmodel/ManageDownloadedContentSessionViewModel;->viewModelStartedContentSession:Landroidx/lifecycle/b0;

    .line 2
    .line 3
    if-ne p0, p1, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x1

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    return p0
.end method

.method public itemNeedRequery(J)Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings/viewmodel/ManageDownloadedContentSessionViewModel;->idsToRequery:Ljava/util/HashSet;

    .line 2
    .line 3
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public removeItemNeedRequery(J)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings/viewmodel/ManageDownloadedContentSessionViewModel;->idsToRequery:Ljava/util/HashSet;

    .line 2
    .line 3
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public tryEndSession(Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/settings/viewmodel/ManageDownloadedContentSessionViewModel;->viewModelStartedContentSession:Landroidx/lifecycle/b0;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/apple/android/music/settings/viewmodel/ManageDownloadedContentSessionViewModel;->onSessionEnd()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public tryStartSession(Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/settings/viewmodel/ManageDownloadedContentSessionViewModel;->viewModelStartedContentSession:Landroidx/lifecycle/b0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iput-object p1, p0, Lcom/apple/android/music/settings/viewmodel/ManageDownloadedContentSessionViewModel;->viewModelStartedContentSession:Landroidx/lifecycle/b0;

    .line 6
    .line 7
    :cond_0
    return-void
.end method
