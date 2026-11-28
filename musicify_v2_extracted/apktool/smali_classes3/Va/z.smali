.class public final synthetic LVa/z;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:F

.field public final synthetic c:LI/c;

.field public final synthetic d:LI/c;

.field public final synthetic e:Ljava/util/List;

.field public final synthetic f:Lkotlin/Pair;


# direct methods
.method public synthetic constructor <init>(FFLI/c;LI/c;Ljava/util/List;Lkotlin/Pair;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LVa/z;->a:F

    .line 5
    .line 6
    iput p2, p0, LVa/z;->b:F

    .line 7
    .line 8
    iput-object p3, p0, LVa/z;->c:LI/c;

    .line 9
    .line 10
    iput-object p4, p0, LVa/z;->d:LI/c;

    .line 11
    .line 12
    iput-object p5, p0, LVa/z;->e:Ljava/util/List;

    .line 13
    .line 14
    iput-object p6, p0, LVa/z;->f:Lkotlin/Pair;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    iget-object v0, p0, LVa/z;->c:LI/c;

    .line 2
    .line 3
    iget-object v4, p0, LVa/z;->d:LI/c;

    .line 4
    .line 5
    iget-object v5, p0, LVa/z;->e:Ljava/util/List;

    .line 6
    .line 7
    iget-object v6, p0, LVa/z;->f:Lkotlin/Pair;

    .line 8
    .line 9
    move-object v1, p1

    .line 10
    check-cast v1, LX0/c;

    .line 11
    .line 12
    const-string p1, "$this$drawWithContent"

    .line 13
    .line 14
    invoke-static {v1, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-interface {v1}, LX0/e;->c()J

    .line 18
    .line 19
    .line 20
    move-result-wide v2

    .line 21
    const/16 p1, 0x20

    .line 22
    .line 23
    shr-long/2addr v2, p1

    .line 24
    long-to-int v2, v2

    .line 25
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    const/4 v3, 0x2

    .line 30
    int-to-float v3, v3

    .line 31
    div-float/2addr v2, v3

    .line 32
    iget v7, p0, LVa/z;->a:F

    .line 33
    .line 34
    div-float/2addr v7, v3

    .line 35
    sub-float/2addr v2, v7

    .line 36
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    int-to-long v2, v2

    .line 41
    const/4 v7, 0x0

    .line 42
    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 43
    .line 44
    .line 45
    move-result v8

    .line 46
    int-to-long v8, v8

    .line 47
    shl-long/2addr v2, p1

    .line 48
    const-wide v10, 0xffffffffL

    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    and-long/2addr v8, v10

    .line 54
    or-long/2addr v2, v8

    .line 55
    const p1, 0x3d4ccccd    # 0.05f

    .line 56
    .line 57
    .line 58
    iget p0, p0, LVa/z;->b:F

    .line 59
    .line 60
    mul-float/2addr p0, p1

    .line 61
    invoke-interface {v1}, LX0/e;->E1()LX0/a$b;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    iget-object p1, p1, LX0/a$b;->a:LX0/b;

    .line 66
    .line 67
    invoke-virtual {p1, v7, p0}, LX0/b;->a(FF)V

    .line 68
    .line 69
    .line 70
    const/high16 p1, -0x80000000

    .line 71
    .line 72
    :try_start_0
    sget-wide v7, LV0/y;->b:J

    .line 73
    .line 74
    invoke-virtual {v0}, LI/c;->d()Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v9

    .line 78
    check-cast v9, Ljava/lang/Number;

    .line 79
    .line 80
    invoke-virtual {v9}, Ljava/lang/Number;->floatValue()F

    .line 81
    .line 82
    .line 83
    move-result v9

    .line 84
    const/high16 v10, 0x40000000    # 2.0f

    .line 85
    .line 86
    div-float/2addr v9, v10

    .line 87
    invoke-static {v7, v8, v9}, LV0/y;->b(JF)J

    .line 88
    .line 89
    .line 90
    move-result-wide v7

    .line 91
    move-wide v12, v7

    .line 92
    move-wide v7, v2

    .line 93
    move-wide v2, v12

    .line 94
    invoke-static/range {v1 .. v8}, LVa/B;->c(LX0/c;JLI/c;Ljava/util/List;Lkotlin/Pair;J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 95
    .line 96
    .line 97
    invoke-interface {v1}, LX0/e;->E1()LX0/a$b;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    iget-object v2, v2, LX0/a$b;->a:LX0/b;

    .line 102
    .line 103
    neg-float p0, p0

    .line 104
    invoke-virtual {v2, p1, p0}, LX0/b;->a(FF)V

    .line 105
    .line 106
    .line 107
    sget-wide p0, LV0/y;->e:J

    .line 108
    .line 109
    invoke-virtual {v0}, LI/c;->d()Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    check-cast v0, Ljava/lang/Number;

    .line 114
    .line 115
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    invoke-static {p0, p1, v0}, LV0/y;->b(JF)J

    .line 120
    .line 121
    .line 122
    move-result-wide v2

    .line 123
    invoke-static/range {v1 .. v8}, LVa/B;->c(LX0/c;JLI/c;Ljava/util/List;Lkotlin/Pair;J)V

    .line 124
    .line 125
    .line 126
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 127
    .line 128
    return-object p0

    .line 129
    :catchall_0
    move-exception v0

    .line 130
    invoke-interface {v1}, LX0/e;->E1()LX0/a$b;

    .line 131
    .line 132
    .line 133
    move-result-object v1

    .line 134
    iget-object v1, v1, LX0/a$b;->a:LX0/b;

    .line 135
    .line 136
    neg-float p0, p0

    .line 137
    invoke-virtual {v1, p1, p0}, LX0/b;->a(FF)V

    .line 138
    .line 139
    .line 140
    throw v0
.end method
