.class public Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/library/model/LibraryStateInterpretor;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "State"
.end annotation


# instance fields
.field isAddMusicMode:Z

.field isDownloadMode:Z

.field isLibraryPinsEditMode:Z

.field isLibrarySectionEditMode:Z


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public isAddMusicMode()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;->isAddMusicMode:Z

    .line 2
    .line 3
    return p0
.end method

.method public isDownloadMode()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;->isDownloadMode:Z

    .line 2
    .line 3
    return p0
.end method

.method public isLibraryPinsEditMode()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;->isLibraryPinsEditMode:Z

    .line 2
    .line 3
    return p0
.end method

.method public isLibrarySectionEditMode()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;->isLibrarySectionEditMode:Z

    .line 2
    .line 3
    return p0
.end method

.method public setAddMusicMode(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;->isAddMusicMode:Z

    .line 2
    .line 3
    return-void
.end method

.method public setDownloadMode(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;->isDownloadMode:Z

    .line 2
    .line 3
    return-void
.end method

.method public setLibraryPinsEditMode(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;->isLibraryPinsEditMode:Z

    .line 2
    .line 3
    return-void
.end method

.method public setLibrarySectionEditMode(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;->isLibrarySectionEditMode:Z

    .line 2
    .line 3
    return-void
.end method
