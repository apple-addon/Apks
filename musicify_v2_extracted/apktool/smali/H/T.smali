.class public final LH/T;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/q<",
        "LO0/i;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "LO0/i;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LH/U;

.field public final synthetic b:LH/N0;

.field public final synthetic c:LH/P0;


# direct methods
.method public constructor <init>(LH/U;LH/N0;LH/P0;)V
    .locals 0

    .line 1
    iput-object p1, p0, LH/T;->a:LH/U;

    .line 2
    .line 3
    iput-object p2, p0, LH/T;->b:LH/N0;

    .line 4
    .line 5
    iput-object p3, p0, LH/T;->c:LH/P0;

    .line 6
    .line 7
    const/4 p1, 0x3

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, LO0/i;

    .line 2
    .line 3
    move-object v4, p2

    .line 4
    check-cast v4, Lz0/n;

    .line 5
    .line 6
    check-cast p3, Ljava/lang/Number;

    .line 7
    .line 8
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 9
    .line 10
    .line 11
    const p2, 0x6dade1af

    .line 12
    .line 13
    .line 14
    invoke-interface {v4, p2}, Lz0/n;->P(I)V

    .line 15
    .line 16
    .line 17
    iget-object p2, p0, LH/T;->a:LH/U;

    .line 18
    .line 19
    invoke-interface {p2}, LH/U;->a()LI/C0;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iget-object v1, p0, LH/T;->b:LH/N0;

    .line 24
    .line 25
    iget-object v2, p0, LH/T;->c:LH/P0;

    .line 26
    .line 27
    const/4 v5, 0x0

    .line 28
    const-string v3, "animateEnterExit"

    .line 29
    .line 30
    invoke-static/range {v0 .. v5}, LH/p0;->a(LI/C0;LH/M0;LH/O0;Ljava/lang/String;Lz0/n;I)LO0/i;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-interface {p1, p0}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-interface {v4}, Lz0/n;->J()V

    .line 39
    .line 40
    .line 41
    return-object p0
.end method
