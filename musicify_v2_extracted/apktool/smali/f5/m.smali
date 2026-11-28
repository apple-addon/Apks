.class public final Lf5/m;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<R:",
        "Ljava/lang/Object;",
        ">",
        "Lgi/c;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.room.coroutines.PooledConnectionImpl"
    f = "ConnectionPoolImpl.kt"
    l = {
        0x22a
    }
    m = "usePrepared"
.end annotation


# instance fields
.field public a:Lf5/i;

.field public b:Ljava/lang/String;

.field public c:Loi/l;

.field public d:Lf5/e;

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:Lf5/i;

.field public g:I


# direct methods
.method public constructor <init>(Lf5/i;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lf5/m;->f:Lf5/i;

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
    .locals 1

    .line 1
    iput-object p1, p0, Lf5/m;->e:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lf5/m;->g:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lf5/m;->g:I

    .line 9
    .line 10
    iget-object p1, p0, Lf5/m;->f:Lf5/i;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, v0, p0}, Lf5/i;->c(Ljava/lang/String;Loi/l;Lgi/c;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
