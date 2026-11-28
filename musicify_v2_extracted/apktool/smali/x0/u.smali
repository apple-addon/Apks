.class public final Lx0/u;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LO/e0;


# instance fields
.field public final a:Lx0/u$a;

.field public final synthetic b:Lx0/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lx0/v<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lx0/v;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lx0/v<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lx0/u;->b:Lx0/v;

    .line 5
    .line 6
    new-instance v0, Lx0/u$a;

    .line 7
    .line 8
    invoke-direct {v0, p1}, Lx0/u$a;-><init>(Lx0/v;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lx0/u;->a:Lx0/u$a;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a(LK/O0;LO/c0;LO/T$b;)Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, Lx0/t;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, p2, v1}, Lx0/t;-><init>(Lx0/u;LO/c0;Lkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, Lx0/u;->b:Lx0/v;

    .line 8
    .line 9
    invoke-virtual {p0, p1, v0, p3}, Lx0/v;->a(LK/O0;Lx0/t;Lgi/c;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 14
    .line 15
    if-ne p0, p1, :cond_0

    .line 16
    .line 17
    return-object p0

    .line 18
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    .line 20
    return-object p0
.end method
