.class public Lcom/apple/android/music/library/model/LibraryStateInterpretor;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;
    }
.end annotation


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

.method public static generateState(Lcom/apple/android/music/library/model/LibraryState;)Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_CATEGORIES:Lcom/apple/android/music/library/model/LibraryState;

    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    if-ne p0, v1, :cond_0

    .line 10
    .line 11
    iput-boolean v2, v0, Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;->isLibrarySectionEditMode:Z

    .line 12
    .line 13
    return-object v0

    .line 14
    :cond_0
    sget-object v1, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_PINS:Lcom/apple/android/music/library/model/LibraryState;

    .line 15
    .line 16
    if-ne p0, v1, :cond_1

    .line 17
    .line 18
    iput-boolean v2, v0, Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;->isLibraryPinsEditMode:Z

    .line 19
    .line 20
    return-object v0

    .line 21
    :cond_1
    sget-object v1, Lcom/apple/android/music/library/model/LibraryState;->ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC:Lcom/apple/android/music/library/model/LibraryState;

    .line 22
    .line 23
    if-ne p0, v1, :cond_2

    .line 24
    .line 25
    iput-boolean v2, v0, Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;->isAddMusicMode:Z

    .line 26
    .line 27
    iput-boolean v2, v0, Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;->isDownloadMode:Z

    .line 28
    .line 29
    return-object v0

    .line 30
    :cond_2
    sget-object v1, Lcom/apple/android/music/library/model/LibraryState;->ADD_MUSIC_TO_PLAYLIST:Lcom/apple/android/music/library/model/LibraryState;

    .line 31
    .line 32
    if-ne p0, v1, :cond_3

    .line 33
    .line 34
    iput-boolean v2, v0, Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;->isAddMusicMode:Z

    .line 35
    .line 36
    return-object v0

    .line 37
    :cond_3
    sget-object v1, Lcom/apple/android/music/library/model/LibraryState;->DOWNLOADED_MUSIC:Lcom/apple/android/music/library/model/LibraryState;

    .line 38
    .line 39
    if-ne p0, v1, :cond_4

    .line 40
    .line 41
    iput-boolean v2, v0, Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;->isDownloadMode:Z

    .line 42
    .line 43
    :cond_4
    return-object v0
.end method

.method public static interpretState(Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;)Lcom/apple/android/music/library/model/LibraryState;
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;->isDownloadMode:Z

    iget-boolean v1, p0, Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;->isAddMusicMode:Z

    iget-boolean p0, p0, Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;->isLibrarySectionEditMode:Z

    invoke-static {v0, v1, p0}, Lcom/apple/android/music/library/model/LibraryStateInterpretor;->interpretState(ZZZ)Lcom/apple/android/music/library/model/LibraryState;

    move-result-object p0

    return-object p0
.end method

.method public static interpretState(ZZZ)Lcom/apple/android/music/library/model/LibraryState;
    .locals 0

    if-eqz p2, :cond_0

    .line 2
    sget-object p0, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_CATEGORIES:Lcom/apple/android/music/library/model/LibraryState;

    return-object p0

    :cond_0
    if-eqz p1, :cond_2

    if-eqz p0, :cond_1

    .line 3
    sget-object p0, Lcom/apple/android/music/library/model/LibraryState;->ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC:Lcom/apple/android/music/library/model/LibraryState;

    return-object p0

    .line 4
    :cond_1
    sget-object p0, Lcom/apple/android/music/library/model/LibraryState;->ADD_MUSIC_TO_PLAYLIST:Lcom/apple/android/music/library/model/LibraryState;

    return-object p0

    :cond_2
    if-eqz p0, :cond_3

    .line 5
    sget-object p0, Lcom/apple/android/music/library/model/LibraryState;->DOWNLOADED_MUSIC:Lcom/apple/android/music/library/model/LibraryState;

    return-object p0

    .line 6
    :cond_3
    sget-object p0, Lcom/apple/android/music/library/model/LibraryState;->NORMAL:Lcom/apple/android/music/library/model/LibraryState;

    return-object p0
.end method
