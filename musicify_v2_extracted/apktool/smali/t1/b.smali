.class public final Lt1/b;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/a<",
        "LU0/d;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "LU0/d;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Lo1/d0;


# direct methods
.method public constructor <init>(Loi/a;Lo1/d0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt1/b;->a:Loi/a;

    .line 2
    .line 3
    iput-object p2, p0, Lt1/b;->b:Lo1/d0;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, Lt1/b;->a:Loi/a;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, LU0/d;

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    return-object v0

    .line 15
    :cond_1
    :goto_0
    iget-object p0, p0, Lt1/b;->b:Lo1/d0;

    .line 16
    .line 17
    invoke-virtual {p0}, Lo1/d0;->n1()LO0/i$c;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iget-boolean v0, v0, LO0/i$c;->H:Z

    .line 22
    .line 23
    const/4 v1, 0x0

    .line 24
    if-eqz v0, :cond_2

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_2
    move-object p0, v1

    .line 28
    :goto_1
    if-eqz p0, :cond_3

    .line 29
    .line 30
    iget-wide v0, p0, Lm1/y0;->c:J

    .line 31
    .line 32
    invoke-static {v0, v1}, LO1/m;->c(J)J

    .line 33
    .line 34
    .line 35
    move-result-wide v0

    .line 36
    const-wide/16 v2, 0x0

    .line 37
    .line 38
    invoke-static {v2, v3, v0, v1}, LL0/a;->e(JJ)LU0/d;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    return-object p0

    .line 43
    :cond_3
    return-object v1
.end method
