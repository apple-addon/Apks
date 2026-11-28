.class public final LH/k;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/p<",
        "LO1/l;",
        "LO1/l;",
        "LI/l0<",
        "LO1/l;",
        ">;>;"
    }
.end annotation


# static fields
.field public static final a:LH/k;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LH/k;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, v1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LH/k;->a:LH/k;

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, LO1/l;

    .line 2
    .line 3
    iget-wide p0, p1, LO1/l;->a:J

    .line 4
    .line 5
    check-cast p2, LO1/l;

    .line 6
    .line 7
    iget-wide p0, p2, LO1/l;->a:J

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    int-to-long p1, p0

    .line 11
    const/16 v0, 0x20

    .line 12
    .line 13
    shl-long v0, p1, v0

    .line 14
    .line 15
    const-wide v2, 0xffffffffL

    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    and-long/2addr p1, v2

    .line 21
    or-long/2addr p1, v0

    .line 22
    new-instance v0, LO1/l;

    .line 23
    .line 24
    invoke-direct {v0, p1, p2}, LO1/l;-><init>(J)V

    .line 25
    .line 26
    .line 27
    const/4 p1, 0x0

    .line 28
    const/high16 p2, 0x43c80000    # 400.0f

    .line 29
    .line 30
    invoke-static {p1, p2, v0, p0}, LI/m;->e(FFLjava/lang/Object;I)LI/l0;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    return-object p0
.end method
