.class public final Lr0/a;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static a:Lb1/d;


# direct methods
.method public static final a()Lb1/d;
    .locals 12

    .line 1
    sget-object v0, Lr0/a;->a:Lb1/d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v1, Lb1/d$a;

    .line 7
    .line 8
    const/4 v9, 0x0

    .line 9
    const/4 v10, 0x1

    .line 10
    const-string v2, "AutoMirrored.Filled.ArrowBack"

    .line 11
    .line 12
    const/high16 v3, 0x41c00000    # 24.0f

    .line 13
    .line 14
    const/high16 v4, 0x41c00000    # 24.0f

    .line 15
    .line 16
    const/high16 v5, 0x41c00000    # 24.0f

    .line 17
    .line 18
    const/high16 v6, 0x41c00000    # 24.0f

    .line 19
    .line 20
    const-wide/16 v7, 0x0

    .line 21
    .line 22
    const/16 v11, 0x60

    .line 23
    .line 24
    invoke-direct/range {v1 .. v11}, Lb1/d$a;-><init>(Ljava/lang/String;FFFFJIZI)V

    .line 25
    .line 26
    .line 27
    sget v0, Lb1/l;->a:I

    .line 28
    .line 29
    new-instance v0, LV0/i0;

    .line 30
    .line 31
    sget-wide v2, LV0/y;->b:J

    .line 32
    .line 33
    invoke-direct {v0, v2, v3}, LV0/i0;-><init>(J)V

    .line 34
    .line 35
    .line 36
    new-instance v2, Lb1/e;

    .line 37
    .line 38
    invoke-direct {v2}, Lb1/e;-><init>()V

    .line 39
    .line 40
    .line 41
    const/high16 v3, 0x41a00000    # 20.0f

    .line 42
    .line 43
    const/high16 v4, 0x41300000    # 11.0f

    .line 44
    .line 45
    invoke-virtual {v2, v3, v4}, Lb1/e;->f(FF)V

    .line 46
    .line 47
    .line 48
    iget-object v4, v2, Lb1/e;->a:Ljava/util/ArrayList;

    .line 49
    .line 50
    new-instance v5, Lb1/g$d;

    .line 51
    .line 52
    const v6, 0x40fa8f5c    # 7.83f

    .line 53
    .line 54
    .line 55
    invoke-direct {v5, v6}, Lb1/g$d;-><init>(F)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    const v5, 0x40b2e148    # 5.59f

    .line 62
    .line 63
    .line 64
    const v7, -0x3f4d1eb8    # -5.59f

    .line 65
    .line 66
    .line 67
    invoke-virtual {v2, v5, v7}, Lb1/e;->e(FF)V

    .line 68
    .line 69
    .line 70
    const/high16 v5, 0x41400000    # 12.0f

    .line 71
    .line 72
    const/high16 v7, 0x40800000    # 4.0f

    .line 73
    .line 74
    invoke-virtual {v2, v5, v7}, Lb1/e;->d(FF)V

    .line 75
    .line 76
    .line 77
    const/high16 v5, -0x3f000000    # -8.0f

    .line 78
    .line 79
    const/high16 v7, 0x41000000    # 8.0f

    .line 80
    .line 81
    invoke-virtual {v2, v5, v7}, Lb1/e;->e(FF)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v2, v7, v7}, Lb1/e;->e(FF)V

    .line 85
    .line 86
    .line 87
    const v5, 0x3fb47ae1    # 1.41f

    .line 88
    .line 89
    .line 90
    const v7, -0x404b851f    # -1.41f

    .line 91
    .line 92
    .line 93
    invoke-virtual {v2, v5, v7}, Lb1/e;->e(FF)V

    .line 94
    .line 95
    .line 96
    const/high16 v5, 0x41500000    # 13.0f

    .line 97
    .line 98
    invoke-virtual {v2, v6, v5}, Lb1/e;->d(FF)V

    .line 99
    .line 100
    .line 101
    new-instance v5, Lb1/g$d;

    .line 102
    .line 103
    invoke-direct {v5, v3}, Lb1/g$d;-><init>(F)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    const/high16 v3, -0x40000000    # -2.0f

    .line 110
    .line 111
    invoke-virtual {v2, v3}, Lb1/e;->i(F)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v2}, Lb1/e;->a()V

    .line 115
    .line 116
    .line 117
    invoke-static {v1, v4, v0}, Lb1/d$a;->a(Lb1/d$a;Ljava/util/ArrayList;LV0/i0;)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v1}, Lb1/d$a;->b()Lb1/d;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    sput-object v0, Lr0/a;->a:Lb1/d;

    .line 125
    .line 126
    return-object v0
.end method
