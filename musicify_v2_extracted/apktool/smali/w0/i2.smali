.class public final Lw0/i2;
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

.field public final synthetic b:Lw0/b2;

.field public final synthetic c:Z

.field public final synthetic d:LH0/h;


# direct methods
.method public constructor <init>(LH0/h;Lw0/b2;ZLH0/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/i2;->a:LH0/h;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/i2;->b:Lw0/b2;

    .line 7
    .line 8
    iput-boolean p3, p0, Lw0/i2;->c:Z

    .line 9
    .line 10
    iput-object p4, p0, Lw0/i2;->d:LH0/h;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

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
    if-eqz p2, :cond_4

    .line 24
    .line 25
    const/16 p2, 0x38

    .line 26
    .line 27
    iget-boolean v0, p0, Lw0/i2;->c:Z

    .line 28
    .line 29
    iget-object v1, p0, Lw0/i2;->b:Lw0/b2;

    .line 30
    .line 31
    iget-object v3, p0, Lw0/i2;->a:LH0/h;

    .line 32
    .line 33
    if-eqz v3, :cond_2

    .line 34
    .line 35
    const v4, -0x3388f364    # -6.476248E7f

    .line 36
    .line 37
    .line 38
    invoke-interface {p1, v4}, Lz0/n;->P(I)V

    .line 39
    .line 40
    .line 41
    sget-object v4, Lw0/w0;->a:Lz0/T;

    .line 42
    .line 43
    if-eqz v0, :cond_1

    .line 44
    .line 45
    iget-wide v5, v1, Lw0/b2;->b:J

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_1
    iget-wide v5, v1, Lw0/b2;->e:J

    .line 49
    .line 50
    :goto_1
    new-instance v7, LV0/y;

    .line 51
    .line 52
    invoke-direct {v7, v5, v6}, LV0/y;-><init>(J)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v4, v7}, Lz0/T;->b(Ljava/lang/Object;)Lz0/P0;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    new-instance v5, Lw0/g2;

    .line 60
    .line 61
    invoke-direct {v5, v3}, Lw0/g2;-><init>(LH0/h;)V

    .line 62
    .line 63
    .line 64
    const v6, 0x4a0413d4    # 2163957.0f

    .line 65
    .line 66
    .line 67
    invoke-static {v6, v2, v5, p1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    invoke-static {v4, v5, p1, p2}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 72
    .line 73
    .line 74
    invoke-interface {p1}, Lz0/n;->J()V

    .line 75
    .line 76
    .line 77
    goto :goto_2

    .line 78
    :cond_2
    const v4, -0x33841157    # -6.6042532E7f

    .line 79
    .line 80
    .line 81
    invoke-interface {p1, v4}, Lz0/n;->P(I)V

    .line 82
    .line 83
    .line 84
    invoke-interface {p1}, Lz0/n;->J()V

    .line 85
    .line 86
    .line 87
    :goto_2
    sget-object v4, Lw0/w0;->a:Lz0/T;

    .line 88
    .line 89
    if-eqz v0, :cond_3

    .line 90
    .line 91
    iget-wide v0, v1, Lw0/b2;->a:J

    .line 92
    .line 93
    goto :goto_3

    .line 94
    :cond_3
    iget-wide v0, v1, Lw0/b2;->d:J

    .line 95
    .line 96
    :goto_3
    new-instance v5, LV0/y;

    .line 97
    .line 98
    invoke-direct {v5, v0, v1}, LV0/y;-><init>(J)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v4, v5}, Lz0/T;->b(Ljava/lang/Object;)Lz0/P0;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    new-instance v1, Lw0/h2;

    .line 106
    .line 107
    iget-object p0, p0, Lw0/i2;->d:LH0/h;

    .line 108
    .line 109
    invoke-direct {v1, v3, p0}, Lw0/h2;-><init>(LH0/h;LH0/h;)V

    .line 110
    .line 111
    .line 112
    const p0, -0x3542ef07    # -6195324.5f

    .line 113
    .line 114
    .line 115
    invoke-static {p0, v2, v1, p1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 116
    .line 117
    .line 118
    move-result-object p0

    .line 119
    invoke-static {v0, p0, p1, p2}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 120
    .line 121
    .line 122
    const p0, -0x33716f37    # -7.4745416E7f

    .line 123
    .line 124
    .line 125
    invoke-interface {p1, p0}, Lz0/n;->P(I)V

    .line 126
    .line 127
    .line 128
    invoke-interface {p1}, Lz0/n;->J()V

    .line 129
    .line 130
    .line 131
    goto :goto_4

    .line 132
    :cond_4
    invoke-interface {p1}, Lz0/n;->I()V

    .line 133
    .line 134
    .line 135
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 136
    .line 137
    return-object p0
.end method
