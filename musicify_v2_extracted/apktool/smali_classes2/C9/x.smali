.class public final LC9/x;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.mediaapi.utils.MergeUtilsKt"
    f = "MergeUtils.kt"
    l = {
        0x220
    }
    m = "mergeNestedCanvasEntities"
.end annotation


# instance fields
.field public a:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public b:Ljava/util/Iterator;

.field public c:I

.field public d:I

.field public synthetic e:Ljava/lang/Object;

.field public f:I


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
    iput-object p1, p0, LC9/x;->e:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LC9/x;->f:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LC9/x;->f:I

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    invoke-static {p1, p0}, LC9/E;->o([Lcom/apple/android/music/mediaapi/models/MediaEntity;Lgi/c;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method
