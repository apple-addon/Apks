.class public final LW/c;
.super Lo1/Y;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LW/c$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lo1/Y<",
        "LW/c$a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0001\u0018\u00002\u000c\u0012\u0008\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0005B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0006"
    }
    d2 = {
        "LW/c;",
        "Lo1/Y;",
        "LW/c$a;",
        "<init>",
        "()V",
        "a",
        "foundation"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public a:LW/c$a;

.field public b:LNj/s;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lo1/Y;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final a()LO0/i$c;
    .locals 1

    .line 1
    new-instance v0, LW/c$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LW/c$a;-><init>(LW/c;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final bridge synthetic c(LO0/i$c;)V
    .locals 0

    .line 1
    check-cast p1, LW/c$a;

    .line 2
    .line 3
    return-void
.end method

.method public final e(Lgi/c;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, LW/c;->b:LNj/s;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LNj/s;

    .line 6
    .line 7
    invoke-direct {v0}, LNj/s;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LW/c;->b:LNj/s;

    .line 11
    .line 12
    iget-object p0, p0, LW/c;->a:LW/c$a;

    .line 13
    .line 14
    if-eqz p0, :cond_0

    .line 15
    .line 16
    iget-boolean v1, p0, LO0/i$c;->H:Z

    .line 17
    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0}, LW/c$a;->r2()V

    .line 21
    .line 22
    .line 23
    :cond_0
    invoke-virtual {v0, p1}, LNj/x0;->O(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    if-ne p0, p1, :cond_1

    .line 30
    .line 31
    return-object p0

    .line 32
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 33
    .line 34
    return-object p0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    if-ne p1, p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x1

    .line 4
    return p0

    .line 5
    :cond_0
    const/4 p0, 0x0

    .line 6
    return p0
.end method

.method public final hashCode()I
    .locals 0

    .line 1
    const/16 p0, 0xea

    .line 2
    .line 3
    return p0
.end method
