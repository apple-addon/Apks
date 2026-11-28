.class public final Lcom/apple/android/music/common/K;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public a:J

.field public b:J

.field public c:I

.field public d:Ljava/lang/String;

.field public e:Z

.field public f:Z

.field public g:J

.field public h:Lcom/apple/android/music/model/ArtworkVariantType;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x3

    .line 5
    iput v0, p0, Lcom/apple/android/music/common/K;->c:I

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/common/K;->f:Z

    .line 9
    .line 10
    sget-object v0, Lcom/apple/android/music/model/ArtworkVariantType;->DEFAULT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 11
    .line 12
    iput-object v0, p0, Lcom/apple/android/music/common/K;->h:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 13
    .line 14
    return-void
.end method
