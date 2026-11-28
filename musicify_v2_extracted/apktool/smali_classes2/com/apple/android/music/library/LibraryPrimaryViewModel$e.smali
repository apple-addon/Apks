.class public Lcom/apple/android/music/library/LibraryPrimaryViewModel$e;
.super Lcom/apple/android/music/model/BaseCollectionItemView;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/library/LibraryPrimaryViewModel;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "e"
.end annotation


# instance fields
.field public a:F

.field public b:Z

.field public c:Z

.field public d:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/model/BaseCollectionItemView;-><init>()V

    .line 2
    .line 3
    .line 4
    const/high16 v0, -0x40800000    # -1.0f

    .line 5
    .line 6
    iput v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel$e;->a:F

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-boolean v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel$e;->b:Z

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    iput-boolean v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel$e;->c:Z

    .line 13
    .line 14
    iput-boolean v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel$e;->d:Z

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final getContentType()I
    .locals 0

    .line 1
    const/16 p0, 0x28

    .line 2
    .line 3
    return p0
.end method

.method public final getProgress()F
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel$e;->a:F

    .line 2
    .line 3
    return p0
.end method

.method public final isAvailable()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel$e;->b:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isDownloaded()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel$e;->d:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isInLibrary()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel$e;->c:Z

    .line 2
    .line 3
    return p0
.end method

.method public final setInLibrary(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel$e;->c:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setProgress(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel$e;->a:F

    .line 2
    .line 3
    return-void
.end method
