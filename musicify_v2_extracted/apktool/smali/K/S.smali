.class public final LK/S;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LO0/i;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "LO0/i;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LK/B0;

.field public final synthetic b:Z

.field public final synthetic c:Lw1/l;

.field public final synthetic d:Loi/a;


# direct methods
.method public constructor <init>(LK/B0;ZLw1/l;Loi/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LK/S;->a:LK/B0;

    .line 5
    .line 6
    iput-boolean p2, p0, LK/S;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, LK/S;->c:Lw1/l;

    .line 9
    .line 10
    iput-object p4, p0, LK/S;->d:Loi/a;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    check-cast p1, LO0/i;

    .line 2
    .line 3
    check-cast p2, Lz0/n;

    .line 4
    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 6
    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 8
    .line 9
    .line 10
    const p1, -0x5af0b3b9

    .line 11
    .line 12
    .line 13
    invoke-interface {p2, p1}, Lz0/n;->P(I)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    sget-object p3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 21
    .line 22
    if-ne p1, p3, :cond_0

    .line 23
    .line 24
    invoke-static {p2}, LH4/b;->b(Lz0/n;)LQ/l;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    :cond_0
    move-object v1, p1

    .line 29
    check-cast v1, LQ/k;

    .line 30
    .line 31
    sget-object p1, LO0/i$a;->a:LO0/i$a;

    .line 32
    .line 33
    iget-object p3, p0, LK/S;->a:LK/B0;

    .line 34
    .line 35
    invoke-static {p1, v1, p3}, LK/E0;->a(LO0/i;LQ/k;LK/B0;)LO0/i;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    new-instance v0, LK/O;

    .line 40
    .line 41
    iget-boolean v4, p0, LK/S;->b:Z

    .line 42
    .line 43
    iget-object v7, p0, LK/S;->d:Loi/a;

    .line 44
    .line 45
    const/4 v2, 0x0

    .line 46
    const/4 v3, 0x0

    .line 47
    const/4 v5, 0x0

    .line 48
    iget-object v6, p0, LK/S;->c:Lw1/l;

    .line 49
    .line 50
    invoke-direct/range {v0 .. v7}, LK/O;-><init>(LQ/k;LK/I0;ZZLjava/lang/String;Lw1/l;Loi/a;)V

    .line 51
    .line 52
    .line 53
    invoke-interface {p1, v0}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    invoke-interface {p2}, Lz0/n;->J()V

    .line 58
    .line 59
    .line 60
    return-object p0
.end method
