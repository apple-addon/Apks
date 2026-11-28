.class public final Lw0/e5;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LH0/h;

.field public final synthetic b:LH0/h;

.field public final synthetic c:LH0/h;

.field public final synthetic d:J

.field public final synthetic e:J


# direct methods
.method public constructor <init>(LH0/h;LH0/h;LH0/h;JJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/e5;->a:LH0/h;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/e5;->b:LH0/h;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/e5;->c:LH0/h;

    .line 9
    .line 10
    iput-wide p4, p0, Lw0/e5;->d:J

    .line 11
    .line 12
    iput-wide p6, p0, Lw0/e5;->e:J

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    check-cast p1, Lz0/n;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Number;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    and-int/lit8 v0, p2, 0x3

    .line 10
    .line 11
    const/4 v1, 0x2

    .line 12
    const/4 v2, 0x1

    .line 13
    if-eq v0, v1, :cond_0

    .line 14
    .line 15
    move v0, v2

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    :goto_0
    and-int/2addr p2, v2

    .line 19
    invoke-interface {p1, p2, v0}, Lz0/n;->s(IZ)Z

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    if-eqz p2, :cond_1

    .line 24
    .line 25
    sget-object p2, Ly0/O;->h:Ly0/V;

    .line 26
    .line 27
    invoke-static {p2, p1}, Lw0/o6;->a(Ly0/V;Lz0/n;)Lz1/X;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    sget-object v0, Ly0/O;->b:Ly0/V;

    .line 32
    .line 33
    invoke-static {v0, p1}, Lw0/o6;->a(Ly0/V;Lz0/n;)Lz1/X;

    .line 34
    .line 35
    .line 36
    move-result-object v7

    .line 37
    sget-object v0, Lw0/S5;->a:Lz0/T;

    .line 38
    .line 39
    invoke-virtual {v0, p2}, Lz0/T;->b(Ljava/lang/Object;)Lz0/P0;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    new-instance v3, Lw0/d5;

    .line 44
    .line 45
    iget-object v5, p0, Lw0/e5;->b:LH0/h;

    .line 46
    .line 47
    iget-wide v8, p0, Lw0/e5;->d:J

    .line 48
    .line 49
    iget-wide v10, p0, Lw0/e5;->e:J

    .line 50
    .line 51
    iget-object v4, p0, Lw0/e5;->a:LH0/h;

    .line 52
    .line 53
    iget-object v6, p0, Lw0/e5;->c:LH0/h;

    .line 54
    .line 55
    invoke-direct/range {v3 .. v11}, Lw0/d5;-><init>(LH0/h;LH0/h;LH0/h;Lz1/X;JJ)V

    .line 56
    .line 57
    .line 58
    const p0, 0x39cbc4b1

    .line 59
    .line 60
    .line 61
    invoke-static {p0, v2, v3, p1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    const/16 v0, 0x38

    .line 66
    .line 67
    invoke-static {p2, p0, p1, v0}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 68
    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_1
    invoke-interface {p1}, Lz0/n;->I()V

    .line 72
    .line 73
    .line 74
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 75
    .line 76
    return-object p0
.end method
