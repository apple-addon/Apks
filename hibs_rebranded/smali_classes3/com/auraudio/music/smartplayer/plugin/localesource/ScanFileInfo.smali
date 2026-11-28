.class public Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFileInfo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Parcelable;


# instance fields
.field progress:F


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
.method public describeContents()I
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public getProgress()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFileInfo;->progress:F

    .line 2
    .line 3
    return v0
.end method

.method public setProgress(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFileInfo;->progress:F

    .line 2
    .line 3
    return-void
.end method

.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 0

    .line 1
    iget p2, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFileInfo;->progress:F

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeFloat(F)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
