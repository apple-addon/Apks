.class public final LO/C;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LO/f0;


# instance fields
.field public a:LI/y;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/y<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field public final b:LO/R0$a;


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(LI/y;)V
    .locals 1

    .line 1
    sget-object v0, LO/R0;->c:LO/R0$a;

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, LO/C;->a:LI/y;

    .line 4
    iput-object v0, p0, LO/C;->b:LO/R0$a;

    return-void
.end method


# virtual methods
.method public final a(LO/i1$a;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, LO/B;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p2, p0, p1, v1}, LO/B;-><init>(FLO/C;LO/i1$a;Lkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, LO/C;->b:LO/R0$a;

    .line 8
    .line 9
    invoke-static {p0, v0, p3}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method
