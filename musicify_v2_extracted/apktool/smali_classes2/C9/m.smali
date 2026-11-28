.class public final LC9/m;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.mediaapi.utils.MergeUtilsKt"
    f = "MergeUtils.kt"
    l = {
        0x76,
        0x7a,
        0x7d,
        0x95,
        0x97
    }
    m = "mergeEntities"
.end annotation


# instance fields
.field public a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public c:Ljava/lang/Object;

.field public d:Ljava/lang/Object;

.field public e:Lkotlin/jvm/internal/F;

.field public f:Lkotlin/jvm/internal/F;

.field public g:Lkotlin/jvm/internal/F;

.field public h:Lkotlin/jvm/internal/F;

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
    iput-object p1, p0, LC9/m;->j:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LC9/m;->k:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LC9/m;->k:I

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    invoke-static {p1, p1, p1, p1, p0}, LC9/E;->d(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Set;Ljava/util/Set;Lgi/c;)Ljava/io/Serializable;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method
