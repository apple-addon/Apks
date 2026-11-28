.class public final Lpa/c;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.remoteclient.QueueCoordinator"
    f = "QueueCoordinator.kt"
    l = {
        0xc6,
        0xc7
    }
    m = "getQueue"
.end annotation


# instance fields
.field public a:Lpa/d;

.field public b:Ljava/util/List;

.field public c:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

.field public d:Z

.field public e:Z

.field public f:I

.field public g:I

.field public h:I

.field public j:I

.field public synthetic k:Ljava/lang/Object;

.field public final synthetic l:Lpa/d;

.field public x:I


# direct methods
.method public constructor <init>(Lpa/d;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lpa/c;->l:Lpa/d;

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
    .locals 6

    .line 1
    iput-object p1, p0, Lpa/c;->k:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lpa/c;->x:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lpa/c;->x:I

    .line 9
    .line 10
    const/4 v3, 0x0

    .line 11
    const/4 v4, 0x0

    .line 12
    iget-object v0, p0, Lpa/c;->l:Lpa/d;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    move-object v5, p0

    .line 17
    invoke-virtual/range {v0 .. v5}, Lpa/d;->c(IZZLjava/util/ArrayList;Lgi/c;)Ljava/io/Serializable;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method
