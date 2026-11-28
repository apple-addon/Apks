.class public final LIh/e;
.super Lzh/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LIh/e$f;,
        LIh/e$c;,
        LIh/e$e;,
        LIh/e$d;,
        LIh/e$h;,
        LIh/e$g;,
        LIh/e$b;,
        LIh/e$i;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lzh/c<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final b:Lzh/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lzh/e<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final c:Lzh/a;


# direct methods
.method public constructor <init>(Lzh/e;Lzh/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/e<",
            "TT;>;",
            "Lzh/a;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lzh/c;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LIh/e;->b:Lzh/e;

    .line 5
    .line 6
    iput-object p2, p0, LIh/e;->c:Lzh/a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final h(Lzh/f;)V
    .locals 2

    .line 1
    sget-object v0, LIh/e$a;->a:[I

    .line 2
    .line 3
    iget-object v1, p0, LIh/e;->c:Lzh/a;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    aget v0, v0, v1

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    if-eq v0, v1, :cond_3

    .line 13
    .line 14
    const/4 v1, 0x2

    .line 15
    if-eq v0, v1, :cond_2

    .line 16
    .line 17
    const/4 v1, 0x3

    .line 18
    if-eq v0, v1, :cond_1

    .line 19
    .line 20
    const/4 v1, 0x4

    .line 21
    if-eq v0, v1, :cond_0

    .line 22
    .line 23
    new-instance v0, LIh/e$c;

    .line 24
    .line 25
    sget v1, Lzh/c;->a:I

    .line 26
    .line 27
    invoke-direct {v0, p1, v1}, LIh/e$c;-><init>(Lzh/f;I)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    new-instance v0, LIh/e$f;

    .line 32
    .line 33
    invoke-direct {v0, p1}, LIh/e$f;-><init>(Lzh/f;)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    new-instance v0, LIh/e$d;

    .line 38
    .line 39
    invoke-direct {v0, p1}, LIh/e$b;-><init>(Lzh/f;)V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_2
    new-instance v0, LIh/e$e;

    .line 44
    .line 45
    invoke-direct {v0, p1}, LIh/e$b;-><init>(Lzh/f;)V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_3
    new-instance v0, LIh/e$g;

    .line 50
    .line 51
    invoke-direct {v0, p1}, LIh/e$b;-><init>(Lzh/f;)V

    .line 52
    .line 53
    .line 54
    :goto_0
    invoke-interface {p1, v0}, Lzk/b;->d(Lzk/c;)V

    .line 55
    .line 56
    .line 57
    :try_start_0
    iget-object p0, p0, LIh/e;->b:Lzh/e;

    .line 58
    .line 59
    invoke-interface {p0, v0}, Lzh/e;->d(LIh/e$b;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :catchall_0
    move-exception p0

    .line 64
    invoke-static {p0}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0, p0}, LIh/e$b;->e(Ljava/lang/Throwable;)V

    .line 68
    .line 69
    .line 70
    return-void
.end method
