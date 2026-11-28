.class public final Lxa/e;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lgi/c;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.room.datasource.PathRoomPositionalDataSource"
    f = "PathRoomPositionalDataSource.kt"
    l = {
        0x14b,
        0x150,
        0x154
    }
    m = "retryIO"
.end annotation


# instance fields
.field public a:J

.field public b:F

.field public c:Loi/l;

.field public d:Lkotlin/jvm/internal/E;

.field public e:I

.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Lxa/b;

.field public j:I


# direct methods
.method public constructor <init>(Lxa/b;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lxa/e;->h:Lxa/b;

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
    iput-object p1, p0, Lxa/e;->g:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lxa/e;->j:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lxa/e;->j:I

    .line 9
    .line 10
    const-wide/16 v2, 0x0

    .line 11
    .line 12
    const-wide/16 v4, 0x0

    .line 13
    .line 14
    iget-object v0, p0, Lxa/e;->h:Lxa/b;

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    const/4 v6, 0x0

    .line 18
    const/4 v7, 0x0

    .line 19
    move-object v8, p0

    .line 20
    invoke-static/range {v0 .. v8}, Lxa/b;->i(Lxa/b;IJJFLxa/b$c$a;Lgi/c;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method
