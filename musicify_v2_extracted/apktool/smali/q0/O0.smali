.class public final synthetic Lq0/O0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LH0/h;

.field public final synthetic b:LH0/h;


# direct methods
.method public synthetic constructor <init>(LH0/h;LH0/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lq0/O0;->a:LH0/h;

    .line 5
    .line 6
    iput-object p2, p0, Lq0/O0;->b:LH0/h;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, Lz0/n;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Integer;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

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
    sget-object p2, Lq0/i1;->b:Lz0/E1;

    .line 26
    .line 27
    invoke-interface {p1, p2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    check-cast p2, Lq0/h1;

    .line 32
    .line 33
    iget-object p2, p2, Lq0/h1;->j:Lz1/X;

    .line 34
    .line 35
    new-instance v0, LW/w0;

    .line 36
    .line 37
    iget-object v1, p0, Lq0/O0;->b:LH0/h;

    .line 38
    .line 39
    iget-object p0, p0, Lq0/O0;->a:LH0/h;

    .line 40
    .line 41
    const/4 v3, 0x2

    .line 42
    invoke-direct {v0, p0, v1, v3}, LW/w0;-><init>(LH0/h;Ljava/lang/Object;I)V

    .line 43
    .line 44
    .line 45
    const p0, 0x6aab8f4d

    .line 46
    .line 47
    .line 48
    invoke-static {p0, v2, v0, p1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    const/16 v0, 0x30

    .line 53
    .line 54
    invoke-static {p2, p0, p1, v0}, Lq0/g1;->a(Lz1/X;LH0/h;Lz0/n;I)V

    .line 55
    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_1
    invoke-interface {p1}, Lz0/n;->I()V

    .line 59
    .line 60
    .line 61
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 62
    .line 63
    return-object p0
.end method
