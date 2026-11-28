.class public final Lw0/l1;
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
.field public final synthetic a:Lw0/H0;

.field public final synthetic b:Lx0/P;

.field public final synthetic c:Lx0/M;

.field public final synthetic d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lw1/g;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:Lw0/F0;


# direct methods
.method public constructor <init>(Lw0/H0;Lx0/P;Lx0/M;Ljava/util/List;Lw0/F0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lw0/H0;",
            "Lx0/P;",
            "Lx0/M;",
            "Ljava/util/List<",
            "Lw1/g;",
            ">;",
            "Lw0/F0;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/l1;->a:Lw0/H0;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/l1;->b:Lx0/P;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/l1;->c:Lx0/M;

    .line 9
    .line 10
    iput-object p4, p0, Lw0/l1;->d:Ljava/util/List;

    .line 11
    .line 12
    iput-object p5, p0, Lw0/l1;->e:Lw0/F0;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, Lz0/n;

    .line 6
    .line 7
    move-object/from16 v2, p2

    .line 8
    .line 9
    check-cast v2, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    and-int/lit8 v3, v2, 0x3

    .line 16
    .line 17
    const/4 v4, 0x0

    .line 18
    const/4 v5, 0x2

    .line 19
    const/4 v6, 0x1

    .line 20
    if-eq v3, v5, :cond_0

    .line 21
    .line 22
    move v3, v6

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    move v3, v4

    .line 25
    :goto_0
    and-int/2addr v2, v6

    .line 26
    invoke-interface {v1, v2, v3}, Lz0/n;->s(IZ)Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_4

    .line 31
    .line 32
    iget-object v2, v0, Lw0/l1;->b:Lx0/P;

    .line 33
    .line 34
    iget-wide v2, v2, Lx0/P;->e:J

    .line 35
    .line 36
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    iget-object v3, v0, Lw0/l1;->c:Lx0/M;

    .line 41
    .line 42
    iget-object v3, v3, Lx0/M;->a:Ljava/util/Locale;

    .line 43
    .line 44
    iget-object v5, v0, Lw0/l1;->a:Lw0/H0;

    .line 45
    .line 46
    invoke-interface {v5, v2, v3}, Lw0/H0;->a(Ljava/lang/Long;Ljava/util/Locale;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    if-nez v2, :cond_1

    .line 51
    .line 52
    const-string v2, "-"

    .line 53
    .line 54
    :cond_1
    sget-object v3, LO0/i$a;->a:LO0/i$a;

    .line 55
    .line 56
    sget-object v5, Lw0/h1;->a:LS/T0;

    .line 57
    .line 58
    invoke-static {v3, v5}, LS/O0;->e(LO0/i;LS/R0;)LO0/i;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    iget-object v5, v0, Lw0/l1;->d:Ljava/util/List;

    .line 63
    .line 64
    invoke-interface {v1, v5}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v6

    .line 68
    invoke-interface {v1}, Lz0/n;->A()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v7

    .line 72
    if-nez v6, :cond_2

    .line 73
    .line 74
    sget-object v6, Lz0/n$a;->a:Lz0/n$a$a;

    .line 75
    .line 76
    if-ne v7, v6, :cond_3

    .line 77
    .line 78
    :cond_2
    new-instance v7, LI/E0;

    .line 79
    .line 80
    const/16 v6, 0xa

    .line 81
    .line 82
    invoke-direct {v7, v5, v6}, LI/E0;-><init>(Ljava/lang/Object;I)V

    .line 83
    .line 84
    .line 85
    invoke-interface {v1, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    :cond_3
    check-cast v7, Loi/l;

    .line 89
    .line 90
    invoke-static {v3, v4, v7}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 91
    .line 92
    .line 93
    move-result-object v3

    .line 94
    iget-object v0, v0, Lw0/l1;->e:Lw0/F0;

    .line 95
    .line 96
    const/16 v23, 0x0

    .line 97
    .line 98
    const v24, 0x3fff8

    .line 99
    .line 100
    .line 101
    iget-wide v4, v0, Lw0/F0;->e:J

    .line 102
    .line 103
    move-object/from16 v21, v1

    .line 104
    .line 105
    move-object v0, v2

    .line 106
    move-object v1, v3

    .line 107
    move-wide v2, v4

    .line 108
    const-wide/16 v4, 0x0

    .line 109
    .line 110
    const/4 v6, 0x0

    .line 111
    const/4 v7, 0x0

    .line 112
    const/4 v8, 0x0

    .line 113
    const-wide/16 v9, 0x0

    .line 114
    .line 115
    const/4 v11, 0x0

    .line 116
    const/4 v12, 0x0

    .line 117
    const-wide/16 v13, 0x0

    .line 118
    .line 119
    const/4 v15, 0x0

    .line 120
    const/16 v16, 0x0

    .line 121
    .line 122
    const/16 v17, 0x0

    .line 123
    .line 124
    const/16 v18, 0x0

    .line 125
    .line 126
    const/16 v19, 0x0

    .line 127
    .line 128
    const/16 v20, 0x0

    .line 129
    .line 130
    const/16 v22, 0x0

    .line 131
    .line 132
    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 133
    .line 134
    .line 135
    goto :goto_1

    .line 136
    :cond_4
    move-object/from16 v21, v1

    .line 137
    .line 138
    invoke-interface/range {v21 .. v21}, Lz0/n;->I()V

    .line 139
    .line 140
    .line 141
    :goto_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 142
    .line 143
    return-object v0
.end method
