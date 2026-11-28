.class public final Lq0/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LO/e0;


# instance fields
.field public final a:Lq0/i$a;

.field public final synthetic b:Lq0/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lq0/j<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lq0/j;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lq0/j<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lq0/i;->b:Lq0/j;

    .line 5
    .line 6
    new-instance v0, Lq0/i$a;

    .line 7
    .line 8
    invoke-direct {v0, p1}, Lq0/i$a;-><init>(Lq0/j;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lq0/i;->a:Lq0/i$a;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a(LK/O0;LO/c0;LO/T$b;)Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, Lq0/h;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, p2, v1}, Lq0/h;-><init>(Lq0/i;LO/c0;Lkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, Lq0/i;->b:Lq0/j;

    .line 8
    .line 9
    invoke-virtual {p0, p1, v0, p3}, Lq0/j;->a(LK/O0;Lq0/h;Lgi/c;)Ljava/lang/Object;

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
