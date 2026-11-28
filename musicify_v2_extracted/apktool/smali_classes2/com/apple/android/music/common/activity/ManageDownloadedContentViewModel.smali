.class public Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;
.super Landroidx/lifecycle/AndroidViewModel;
.source "MusicApp"


# annotations
.annotation runtime Ljava/lang/Deprecated;
.end annotation


# instance fields
.field isEditMode:Z

.field isSelectAll:Z

.field public parentContentId:J

.field selectedItemCount:I

.field startedManageDownloadedSession:Z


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
    iput-boolean p1, p0, Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;->isEditMode:Z

    .line 6
    .line 7
    iput-boolean p1, p0, Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;->isSelectAll:Z

    .line 8
    .line 9
    iput-boolean p1, p0, Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;->startedManageDownloadedSession:Z

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public getSelectedItemCount()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;->selectedItemCount:I

    .line 2
    .line 3
    return p0
.end method

.method public isEditMode()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;->isEditMode:Z

    .line 2
    .line 3
    return p0
.end method

.method public isSelectAll()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;->isSelectAll:Z

    .line 2
    .line 3
    return p0
.end method

.method public isStartedManageDownloadedSession()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;->startedManageDownloadedSession:Z

    .line 2
    .line 3
    return p0
.end method

.method public setEditMode(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;->isEditMode:Z

    .line 2
    .line 3
    return-void
.end method

.method public setSelectAll(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;->isSelectAll:Z

    .line 2
    .line 3
    return-void
.end method

.method public setSelectedItemCount(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;->selectedItemCount:I

    .line 2
    .line 3
    return-void
.end method

.method public setStartedManageDownloadedSession(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;->startedManageDownloadedSession:Z

    .line 2
    .line 3
    return-void
.end method
