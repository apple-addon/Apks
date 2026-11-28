.class public final LC9/A;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.mediaapi.utils.MergeUtilsKt"
    f = "MergeUtils.kt"
    l = {
        0x30,
        0x53
    }
    m = "mergeResponses"
.end annotation


# instance fields
.field public a:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

.field public b:Ljava/lang/Object;

.field public c:Ljava/util/Set;

.field public d:Ljava/util/Set;

.field public e:Ljava/util/Iterator;

.field public f:Ljava/util/Iterator;

.field public g:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public h:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public synthetic j:Ljava/lang/Object;

.field public k:I


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iput-object p1, p0, LC9/A;->j:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LC9/A;->k:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LC9/A;->k:I

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    invoke-static {p1, p1, p1, p1, p0}, LC9/E;->r(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Ljava/util/Set;Ljava/util/Set;Lgi/c;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method
