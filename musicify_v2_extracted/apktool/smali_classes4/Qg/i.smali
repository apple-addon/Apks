.class public final LQg/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQg/m;


# instance fields
.field public final a:LQg/n;

.field public final b:LVe/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LVe/l<",
            "LQg/k;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LQg/n;LVe/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LQg/n;",
            "LVe/l<",
            "LQg/k;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LQg/i;->a:LQg/n;

    .line 5
    .line 6
    iput-object p2, p0, LQg/i;->b:LVe/l;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Exception;)Z
    .locals 0

    .line 1
    iget-object p0, p0, LQg/i;->b:LVe/l;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LVe/l;->c(Ljava/lang/Exception;)V

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x1

    .line 7
    return p0
.end method

.method public final b(LSg/a;)Z
    .locals 7

    .line 1
    invoke-virtual {p1}, LSg/a;->f()LSg/c$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, LSg/c$a;->REGISTERED:LSg/c$a;

    .line 6
    .line 7
    if-ne v0, v1, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, LQg/i;->a:LQg/n;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LQg/n;->a(LSg/a;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    iget-object v2, p1, LSg/a;->d:Ljava/lang/String;

    .line 18
    .line 19
    if-eqz v2, :cond_0

    .line 20
    .line 21
    new-instance v1, LQg/a;

    .line 22
    .line 23
    iget-wide v3, p1, LSg/a;->f:J

    .line 24
    .line 25
    iget-wide v5, p1, LSg/a;->g:J

    .line 26
    .line 27
    invoke-direct/range {v1 .. v6}, LQg/a;-><init>(Ljava/lang/String;JJ)V

    .line 28
    .line 29
    .line 30
    iget-object p0, p0, LQg/i;->b:LVe/l;

    .line 31
    .line 32
    invoke-virtual {p0, v1}, LVe/l;->b(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    const/4 p0, 0x1

    .line 36
    return p0

    .line 37
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    .line 38
    .line 39
    const-string p1, "Null token"

    .line 40
    .line 41
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw p0

    .line 45
    :cond_1
    const/4 p0, 0x0

    .line 46
    return p0
.end method
