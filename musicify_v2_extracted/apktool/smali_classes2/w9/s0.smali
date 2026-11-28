.class public final Lw9/s0;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.mediaapi.network.MediaApiImpl"
    f = "MediaApiImpl.kt"
    l = {
        0x638,
        0x639,
        0x649,
        0x652,
        0x66c,
        0x674
    }
    m = "getMusicSummariesShareAsset"
.end annotation


# instance fields
.field public a:Loi/l;

.field public b:Lcom/apple/android/music/mediaapi/repository/ErrorResponseFactory;

.field public c:Lw9/a2;

.field public d:Ljava/lang/Object;

.field public e:Ljava/lang/Exception;

.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Lw9/Q;

.field public j:I


# direct methods
.method public constructor <init>(Lw9/Q;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lw9/s0;->h:Lw9/Q;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    iput-object p1, p0, Lw9/s0;->g:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lw9/s0;->j:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lw9/s0;->j:I

    .line 9
    .line 10
    const/4 v4, 0x0

    .line 11
    const/4 v5, 0x0

    .line 12
    iget-object v0, p0, Lw9/s0;->h:Lw9/Q;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    const/4 v6, 0x0

    .line 18
    const/4 v7, 0x0

    .line 19
    move-object v8, p0

    .line 20
    invoke-virtual/range {v0 .. v8}, Lw9/Q;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lgi/c;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method
