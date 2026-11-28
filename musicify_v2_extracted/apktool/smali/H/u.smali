.class public final LH/u;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/l<",
        "Ljava/lang/Integer;",
        "Ljava/lang/Integer;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:LH/r;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LH/r<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LH/r;Loi/l;)V
    .locals 0

    .line 1
    iput-object p2, p0, LH/u;->a:Loi/l;

    .line 2
    .line 3
    iput-object p1, p0, LH/u;->b:LH/r;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    check-cast p1, Ljava/lang/Number;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    iget-object v0, p0, LH/u;->b:LH/r;

    .line 8
    .line 9
    invoke-static {v0}, LH/r;->h(LH/r;)J

    .line 10
    .line 11
    .line 12
    move-result-wide v1

    .line 13
    const-wide v3, 0xffffffffL

    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    and-long/2addr v1, v3

    .line 19
    long-to-int v1, v1

    .line 20
    int-to-long v5, p1

    .line 21
    const/16 p1, 0x20

    .line 22
    .line 23
    shl-long v7, v5, p1

    .line 24
    .line 25
    and-long/2addr v5, v3

    .line 26
    or-long/2addr v5, v7

    .line 27
    invoke-static {v0}, LH/r;->h(LH/r;)J

    .line 28
    .line 29
    .line 30
    move-result-wide v7

    .line 31
    invoke-static {v0, v5, v6, v7, v8}, LH/r;->g(LH/r;JJ)J

    .line 32
    .line 33
    .line 34
    move-result-wide v5

    .line 35
    and-long v2, v5, v3

    .line 36
    .line 37
    long-to-int p1, v2

    .line 38
    sub-int/2addr v1, p1

    .line 39
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    iget-object p0, p0, LH/u;->a:Loi/l;

    .line 44
    .line 45
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    check-cast p0, Ljava/lang/Integer;

    .line 50
    .line 51
    return-object p0
.end method
