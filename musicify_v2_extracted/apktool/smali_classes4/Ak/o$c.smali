.class public final LAk/o$c;
.super LAk/o;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LAk/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<ResponseT:",
        "Ljava/lang/Object;",
        ">",
        "LAk/o<",
        "TResponseT;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field public final d:LAk/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LAk/e<",
            "TResponseT;",
            "LAk/d<",
            "TResponseT;>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LAk/D;Ljk/e$a;LAk/h;LAk/e;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LAk/D;",
            "Ljk/e$a;",
            "LAk/h<",
            "Ljk/F;",
            "TResponseT;>;",
            "LAk/e<",
            "TResponseT;",
            "LAk/d<",
            "TResponseT;>;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2, p3}, LAk/o;-><init>(LAk/D;Ljk/e$a;LAk/h;)V

    .line 2
    .line 3
    .line 4
    iput-object p4, p0, LAk/o$c;->d:LAk/e;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final c(LAk/v;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object p0, p0, LAk/o$c;->d:LAk/e;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LAk/e;->b(LAk/v;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LAk/d;

    .line 8
    .line 9
    array-length p1, p2

    .line 10
    const/4 v0, 0x1

    .line 11
    sub-int/2addr p1, v0

    .line 12
    aget-object p1, p2, p1

    .line 13
    .line 14
    check-cast p1, Lkotlin/coroutines/Continuation;

    .line 15
    .line 16
    :try_start_0
    new-instance p2, LNj/l;

    .line 17
    .line 18
    invoke-static {p1}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-direct {p2, v0, v1}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p2}, LNj/l;->s()V

    .line 26
    .line 27
    .line 28
    new-instance v0, LAk/r;

    .line 29
    .line 30
    const/4 v1, 0x0

    .line 31
    invoke-direct {v0, p0, v1}, LAk/r;-><init>(Ljava/lang/Object;I)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p2, v0}, LNj/l;->u(Loi/l;)V

    .line 35
    .line 36
    .line 37
    new-instance v0, LAk/s;

    .line 38
    .line 39
    invoke-direct {v0, p2}, LAk/s;-><init>(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    invoke-interface {p0, v0}, LAk/d;->l0(LAk/f;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p2}, LNj/l;->r()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 50
    .line 51
    return-object p0

    .line 52
    :catch_0
    move-exception p0

    .line 53
    invoke-static {p0, p1}, LAk/q;->c(Ljava/lang/Throwable;Lkotlin/coroutines/Continuation;)Lfi/a;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    return-object p0
.end method
