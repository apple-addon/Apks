.class public final Lj3/m;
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
    c = "androidx.glance.session.SessionManagerImpl"
    f = "SessionManager.kt"
    l = {
        0xe9,
        0xaa
    }
    m = "runWithLock$suspendImpl"
    v = 0x1
.end annotation


# instance fields
.field public a:Ljava/lang/Object;

.field public b:Loi/p;

.field public c:LZj/c;

.field public synthetic d:Ljava/lang/Object;

.field public final synthetic e:Lj3/r;

.field public f:I


# direct methods
.method public constructor <init>(Lj3/r;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lj3/m;->e:Lj3/r;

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
    iput-object p1, p0, Lj3/m;->d:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lj3/m;->f:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lj3/m;->f:I

    .line 9
    .line 10
    iget-object p1, p0, Lj3/m;->e:Lj3/r;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-static {p1, v0, p0}, Lj3/r;->b(Lj3/r;Loi/p;Lgi/c;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
