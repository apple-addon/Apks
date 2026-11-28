.class public final Lq0/H;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LV0/C;


# instance fields
.field public final synthetic a:Lq0/I;


# direct methods
.method public constructor <init>(Lq0/I;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lq0/H;->a:Lq0/I;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()J
    .locals 6

    .line 1
    iget-object p0, p0, Lq0/H;->a:Lq0/I;

    .line 2
    .line 3
    iget-object v0, p0, Lq0/I;->V:LV0/C;

    .line 4
    .line 5
    invoke-interface {v0}, LV0/C;->a()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    const-wide/16 v2, 0x10

    .line 10
    .line 11
    cmp-long v4, v0, v2

    .line 12
    .line 13
    if-eqz v4, :cond_0

    .line 14
    .line 15
    return-wide v0

    .line 16
    :cond_0
    sget-object v0, Lq0/q0;->a:Lz0/T;

    .line 17
    .line 18
    invoke-static {p0, v0}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Lq0/p0;

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    iget-wide v0, v0, Lq0/p0;->a:J

    .line 27
    .line 28
    cmp-long v2, v0, v2

    .line 29
    .line 30
    if-eqz v2, :cond_1

    .line 31
    .line 32
    return-wide v0

    .line 33
    :cond_1
    sget-object v0, Lq0/x;->a:Lz0/T;

    .line 34
    .line 35
    invoke-static {p0, v0}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    check-cast v0, LV0/y;

    .line 40
    .line 41
    iget-wide v0, v0, LV0/y;->a:J

    .line 42
    .line 43
    sget-object v2, Lq0/p;->a:Lz0/E1;

    .line 44
    .line 45
    invoke-static {p0, v2}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    check-cast p0, Lq0/o;

    .line 50
    .line 51
    invoke-virtual {p0}, Lq0/o;->d()Z

    .line 52
    .line 53
    .line 54
    move-result p0

    .line 55
    invoke-static {v0, v1}, LF3/m;->D(J)F

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    if-nez p0, :cond_2

    .line 60
    .line 61
    float-to-double v2, v2

    .line 62
    const-wide/high16 v4, 0x3fe0000000000000L    # 0.5

    .line 63
    .line 64
    cmpg-double p0, v2, v4

    .line 65
    .line 66
    if-gez p0, :cond_2

    .line 67
    .line 68
    sget-wide v0, LV0/y;->e:J

    .line 69
    .line 70
    :cond_2
    return-wide v0
.end method
