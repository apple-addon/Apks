.class public final synthetic Lv7/n;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:LY0/e;

.field public final synthetic b:J


# direct methods
.method public synthetic constructor <init>(LY0/e;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lv7/n;->a:LY0/e;

    .line 5
    .line 6
    iput-wide p2, p0, Lv7/n;->b:J

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    check-cast p1, LX0/c;

    .line 2
    .line 3
    const-string v0, "$this$onDrawWithContent"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v0, LSa/L;

    .line 9
    .line 10
    const/16 v1, 0x8

    .line 11
    .line 12
    invoke-direct {v0, p1, v1}, LSa/L;-><init>(Ljava/lang/Object;I)V

    .line 13
    .line 14
    .line 15
    iget-wide v1, p0, Lv7/n;->b:J

    .line 16
    .line 17
    iget-object p0, p0, Lv7/n;->a:LY0/e;

    .line 18
    .line 19
    invoke-interface {p1, v1, v2, p0, v0}, LX0/e;->h1(JLY0/e;Loi/l;)V

    .line 20
    .line 21
    .line 22
    invoke-interface {p1}, LX0/e;->E1()LX0/a$b;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0}, LX0/a$b;->d()J

    .line 27
    .line 28
    .line 29
    move-result-wide v1

    .line 30
    invoke-virtual {v0}, LX0/a$b;->a()LV0/x;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    invoke-interface {v3}, LV0/x;->save()V

    .line 35
    .line 36
    .line 37
    :try_start_0
    iget-object v3, v0, LX0/a$b;->a:LX0/b;

    .line 38
    .line 39
    iget-object v4, v3, LX0/b;->a:LX0/a$b;

    .line 40
    .line 41
    invoke-virtual {v4}, LX0/a$b;->d()J

    .line 42
    .line 43
    .line 44
    move-result-wide v4

    .line 45
    const/16 v6, 0x20

    .line 46
    .line 47
    shr-long/2addr v4, v6

    .line 48
    long-to-int v4, v4

    .line 49
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 50
    .line 51
    .line 52
    move-result v4

    .line 53
    invoke-static {v4}, Lqi/a;->b(F)I

    .line 54
    .line 55
    .line 56
    move-result v4

    .line 57
    int-to-float v4, v4

    .line 58
    const/high16 v5, 0x40000000    # 2.0f

    .line 59
    .line 60
    div-float/2addr v4, v5

    .line 61
    sget v5, Lv7/a;->a:F

    .line 62
    .line 63
    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 64
    .line 65
    .line 66
    move-result v4

    .line 67
    int-to-long v4, v4

    .line 68
    const/high16 v7, 0x3f000000    # 0.5f

    .line 69
    .line 70
    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 71
    .line 72
    .line 73
    move-result v7

    .line 74
    int-to-long v7, v7

    .line 75
    shl-long/2addr v4, v6

    .line 76
    const-wide v9, 0xffffffffL

    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    and-long v6, v7, v9

    .line 82
    .line 83
    or-long/2addr v4, v6

    .line 84
    const/high16 v6, 0x3f800000    # 1.0f

    .line 85
    .line 86
    const/high16 v7, -0x40800000    # -1.0f

    .line 87
    .line 88
    invoke-virtual {v3, v6, v7, v4, v5}, LX0/b;->b(FFJ)V

    .line 89
    .line 90
    .line 91
    invoke-static {p1, p0}, LY0/g;->a(LX0/e;LY0/e;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 92
    .line 93
    .line 94
    invoke-virtual {v0}, LX0/a$b;->a()LV0/x;

    .line 95
    .line 96
    .line 97
    move-result-object v3

    .line 98
    invoke-interface {v3}, LV0/x;->g()V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v0, v1, v2}, LX0/a$b;->h(J)V

    .line 102
    .line 103
    .line 104
    invoke-static {p1, p0}, LY0/g;->a(LX0/e;LY0/e;)V

    .line 105
    .line 106
    .line 107
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 108
    .line 109
    return-object p0

    .line 110
    :catchall_0
    move-exception p0

    .line 111
    invoke-static {v0, v1, v2}, LH/a;->i(LX0/a$b;J)V

    .line 112
    .line 113
    .line 114
    throw p0
.end method
