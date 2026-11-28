.class public Lcom/apple/android/music/model/Offer;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;


# instance fields
.field public available:Z

.field public duration:J

.field public expectedReleaseDate:Ljava/util/Date;

.field public hasHD:Z

.field public isPrerelease:Z


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/apple/android/music/model/Offer;->available:Z

    .line 6
    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    iput-wide v0, p0, Lcom/apple/android/music/model/Offer;->duration:J

    .line 10
    .line 11
    return-void
.end method
