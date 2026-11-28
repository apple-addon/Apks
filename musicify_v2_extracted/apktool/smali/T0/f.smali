.class public final LT0/f;
.super LO0/i$c;
.source "MusicApp"

# interfaces
.implements LT0/j;


# instance fields
.field public L:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "-",
            "LT0/G;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public M:LT0/H;


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method


# virtual methods
.method public final d(LT0/H;)V
    .locals 1

    .line 1
    iget-object v0, p0, LT0/f;->M:LT0/H;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iput-object p1, p0, LT0/f;->M:LT0/H;

    .line 10
    .line 11
    iget-object p0, p0, LT0/f;->L:Loi/l;

    .line 12
    .line 13
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method
