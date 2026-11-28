.class public final LSb/l3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LS/b1;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/String;


# direct methods
.method public constructor <init>(ILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LSb/l3;->a:I

    .line 5
    .line 6
    iput-object p2, p0, LSb/l3;->b:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 27

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LS/b1;

    .line 6
    .line 7
    move-object/from16 v7, p2

    .line 8
    .line 9
    check-cast v7, Lz0/n;

    .line 10
    .line 11
    move-object/from16 v2, p3

    .line 12
    .line 13
    check-cast v2, Ljava/lang/Number;

    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    const-string v3, "$this$OutlinedButton"

    .line 20
    .line 21
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    and-int/lit8 v1, v2, 0x11

    .line 25
    .line 26
    const/16 v2, 0x10

    .line 27
    .line 28
    if-ne v1, v2, :cond_1

    .line 29
    .line 30
    invoke-interface {v7}, Lz0/n;->j()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-nez v1, :cond_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-interface {v7}, Lz0/n;->I()V

    .line 38
    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    :goto_0
    const v1, -0x58e248d9

    .line 42
    .line 43
    .line 44
    invoke-interface {v7, v1}, Lz0/n;->P(I)V

    .line 45
    .line 46
    .line 47
    const/4 v1, -0x1

    .line 48
    iget v2, v0, LSb/l3;->a:I

    .line 49
    .line 50
    if-eq v2, v1, :cond_2

    .line 51
    .line 52
    sget-object v8, LO0/i$a;->a:LO0/i$a;

    .line 53
    .line 54
    sget v11, LSb/n3;->c:F

    .line 55
    .line 56
    const/4 v9, 0x0

    .line 57
    const/16 v13, 0xb

    .line 58
    .line 59
    const/4 v10, 0x0

    .line 60
    const/4 v12, 0x0

    .line 61
    invoke-static/range {v8 .. v13}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    const/4 v1, 0x6

    .line 66
    invoke-static {v2, v7, v1}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    const/16 v8, 0x1b0

    .line 71
    .line 72
    const/16 v9, 0x8

    .line 73
    .line 74
    const/4 v3, 0x0

    .line 75
    const-wide/16 v5, 0x0

    .line 76
    .line 77
    invoke-static/range {v2 .. v9}, Lw0/R1;->c(Lb1/d;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 78
    .line 79
    .line 80
    :cond_2
    invoke-interface {v7}, Lz0/n;->J()V

    .line 81
    .line 82
    .line 83
    sget-object v1, LRb/n;->e:Lz0/E1;

    .line 84
    .line 85
    invoke-interface {v7, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    check-cast v1, Lbc/g;

    .line 90
    .line 91
    iget-object v1, v1, Lbc/g;->n:Lg8/a;

    .line 92
    .line 93
    invoke-virtual {v1, v7}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 94
    .line 95
    .line 96
    move-result-object v22

    .line 97
    const/16 v25, 0x0

    .line 98
    .line 99
    const v26, 0x1fffe

    .line 100
    .line 101
    .line 102
    iget-object v2, v0, LSb/l3;->b:Ljava/lang/String;

    .line 103
    .line 104
    const/4 v3, 0x0

    .line 105
    const-wide/16 v4, 0x0

    .line 106
    .line 107
    move-object/from16 v23, v7

    .line 108
    .line 109
    const-wide/16 v6, 0x0

    .line 110
    .line 111
    const/4 v8, 0x0

    .line 112
    const/4 v9, 0x0

    .line 113
    const/4 v10, 0x0

    .line 114
    const-wide/16 v11, 0x0

    .line 115
    .line 116
    const/4 v13, 0x0

    .line 117
    const/4 v14, 0x0

    .line 118
    const-wide/16 v15, 0x0

    .line 119
    .line 120
    const/16 v17, 0x0

    .line 121
    .line 122
    const/16 v18, 0x0

    .line 123
    .line 124
    const/16 v19, 0x0

    .line 125
    .line 126
    const/16 v20, 0x0

    .line 127
    .line 128
    const/16 v21, 0x0

    .line 129
    .line 130
    const/16 v24, 0x0

    .line 131
    .line 132
    invoke-static/range {v2 .. v26}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 133
    .line 134
    .line 135
    :goto_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 136
    .line 137
    return-object v0
.end method
