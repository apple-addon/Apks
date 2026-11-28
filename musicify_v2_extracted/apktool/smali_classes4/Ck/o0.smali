.class public final LCk/o0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LCk/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LCk/l<",
        "LU/l;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LU/l;

.field public final synthetic b:LO/D0;


# direct methods
.method public constructor <init>(LU/l;LO/D0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LCk/o0;->a:LU/l;

    .line 5
    .line 6
    iput-object p2, p0, LCk/o0;->b:LO/D0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()J
    .locals 7

    .line 1
    iget-object v0, p0, LCk/o0;->a:LU/l;

    .line 2
    .line 3
    invoke-interface {v0}, LU/l;->getSize()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object p0, p0, LCk/o0;->b:LO/D0;

    .line 8
    .line 9
    const-string v1, "orientation"

    .line 10
    .line 11
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    sget-object v1, LCk/A0$a;->a:[I

    .line 15
    .line 16
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    aget p0, v1, p0

    .line 21
    .line 22
    const/4 v1, 0x1

    .line 23
    const-wide v2, 0xffffffffL

    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    const/16 v4, 0x20

    .line 29
    .line 30
    const/4 v5, 0x0

    .line 31
    if-eq p0, v1, :cond_1

    .line 32
    .line 33
    const/4 v1, 0x2

    .line 34
    if-ne p0, v1, :cond_0

    .line 35
    .line 36
    int-to-long v0, v0

    .line 37
    shl-long/2addr v0, v4

    .line 38
    int-to-long v4, v5

    .line 39
    and-long/2addr v2, v4

    .line 40
    or-long/2addr v0, v2

    .line 41
    return-wide v0

    .line 42
    :cond_0
    new-instance p0, Lai/n;

    .line 43
    .line 44
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_1
    int-to-long v5, v5

    .line 49
    shl-long v4, v5, v4

    .line 50
    .line 51
    int-to-long v0, v0

    .line 52
    and-long/2addr v0, v2

    .line 53
    or-long/2addr v0, v4

    .line 54
    return-wide v0
.end method

.method public final d()J
    .locals 2

    .line 1
    iget-object v0, p0, LCk/o0;->a:LU/l;

    .line 2
    .line 3
    invoke-interface {v0}, LU/l;->a()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object p0, p0, LCk/o0;->b:LO/D0;

    .line 8
    .line 9
    invoke-static {p0, v0}, LCk/A0;->a(LO/D0;I)J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    return-wide v0
.end method

.method public final getData()Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LCk/o0;->a:LU/l;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getIndex()I
    .locals 0

    .line 1
    iget-object p0, p0, LCk/o0;->a:LU/l;

    .line 2
    .line 3
    invoke-interface {p0}, LU/l;->getIndex()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getKey()Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LCk/o0;->a:LU/l;

    .line 2
    .line 3
    invoke-interface {p0}, LU/l;->getKey()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
