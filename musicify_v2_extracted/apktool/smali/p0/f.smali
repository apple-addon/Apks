.class public final synthetic Lp0/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lp1/p1;

.field public final synthetic b:J

.field public final synthetic c:Z

.field public final synthetic d:LO0/i;

.field public final synthetic e:Lp0/r;


# direct methods
.method public synthetic constructor <init>(Lp1/p1;JZLO0/i;Lp0/r;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lp0/f;->a:Lp1/p1;

    .line 5
    .line 6
    iput-wide p2, p0, Lp0/f;->b:J

    .line 7
    .line 8
    iput-boolean p4, p0, Lp0/f;->c:Z

    .line 9
    .line 10
    iput-object p5, p0, Lp0/f;->d:LO0/i;

    .line 11
    .line 12
    iput-object p6, p0, Lp0/f;->e:Lp0/r;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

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
    sget-object p2, Lp1/o0;->s:Lz0/E1;

    .line 26
    .line 27
    iget-object v0, p0, Lp0/f;->a:Lp1/p1;

    .line 28
    .line 29
    invoke-virtual {p2, v0}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    new-instance v3, Lp0/i;

    .line 34
    .line 35
    iget-object v7, p0, Lp0/f;->d:LO0/i;

    .line 36
    .line 37
    iget-object v8, p0, Lp0/f;->e:Lp0/r;

    .line 38
    .line 39
    iget-wide v4, p0, Lp0/f;->b:J

    .line 40
    .line 41
    iget-boolean v6, p0, Lp0/f;->c:Z

    .line 42
    .line 43
    invoke-direct/range {v3 .. v8}, Lp0/i;-><init>(JZLO0/i;Lp0/r;)V

    .line 44
    .line 45
    .line 46
    const p0, 0x4b1ac501    # 1.0142977E7f

    .line 47
    .line 48
    .line 49
    invoke-static {p0, v2, v3, p1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    const/16 v0, 0x38

    .line 54
    .line 55
    invoke-static {p2, p0, p1, v0}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 56
    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_1
    invoke-interface {p1}, Lz0/n;->I()V

    .line 60
    .line 61
    .line 62
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 63
    .line 64
    return-object p0
.end method
