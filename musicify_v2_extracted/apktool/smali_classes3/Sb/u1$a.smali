.class public final LSb/u1$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LSb/u1;->a(Ljava/lang/String;Loi/a;LO0/i;Ljava/lang/Integer;JJLg8/a;ZLz0/n;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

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
.field public final synthetic a:Ljava/lang/Integer;

.field public final synthetic b:J

.field public final synthetic c:Lg8/a;

.field public final synthetic d:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/Integer;JLg8/a;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/u1$a;->a:Ljava/lang/Integer;

    .line 5
    .line 6
    iput-wide p2, p0, LSb/u1$a;->b:J

    .line 7
    .line 8
    iput-object p4, p0, LSb/u1$a;->c:Lg8/a;

    .line 9
    .line 10
    iput-object p5, p0, LSb/u1$a;->d:Ljava/lang/String;

    .line 11
    .line 12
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
    const-string v3, "$this$Button"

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
    const v1, 0x2e38daff

    .line 42
    .line 43
    .line 44
    invoke-interface {v7, v1}, Lz0/n;->P(I)V

    .line 45
    .line 46
    .line 47
    iget-object v1, v0, LSb/u1$a;->a:Ljava/lang/Integer;

    .line 48
    .line 49
    if-eqz v1, :cond_2

    .line 50
    .line 51
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    const/4 v2, 0x6

    .line 56
    invoke-static {v1, v7, v2}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    const/16 v8, 0x30

    .line 61
    .line 62
    const/4 v9, 0x4

    .line 63
    const/4 v3, 0x0

    .line 64
    const/4 v4, 0x0

    .line 65
    iget-wide v5, v0, LSb/u1$a;->b:J

    .line 66
    .line 67
    invoke-static/range {v2 .. v9}, Lw0/R1;->c(Lb1/d;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 68
    .line 69
    .line 70
    :cond_2
    invoke-interface {v7}, Lz0/n;->J()V

    .line 71
    .line 72
    .line 73
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 74
    .line 75
    sget v2, LSb/v1;->b:F

    .line 76
    .line 77
    const/4 v3, 0x0

    .line 78
    const/16 v6, 0xe

    .line 79
    .line 80
    const/4 v4, 0x0

    .line 81
    const/4 v5, 0x0

    .line 82
    invoke-static/range {v1 .. v6}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    iget-object v1, v0, LSb/u1$a;->c:Lg8/a;

    .line 87
    .line 88
    invoke-virtual {v1, v7}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 89
    .line 90
    .line 91
    move-result-object v22

    .line 92
    new-instance v14, LK1/h;

    .line 93
    .line 94
    const/4 v1, 0x3

    .line 95
    invoke-direct {v14, v1}, LK1/h;-><init>(I)V

    .line 96
    .line 97
    .line 98
    const/16 v25, 0x0

    .line 99
    .line 100
    const v26, 0x1fbfc

    .line 101
    .line 102
    .line 103
    iget-object v2, v0, LSb/u1$a;->d:Ljava/lang/String;

    .line 104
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
    const-wide/16 v15, 0x0

    .line 118
    .line 119
    const/16 v17, 0x0

    .line 120
    .line 121
    const/16 v18, 0x0

    .line 122
    .line 123
    const/16 v19, 0x0

    .line 124
    .line 125
    const/16 v20, 0x0

    .line 126
    .line 127
    const/16 v21, 0x0

    .line 128
    .line 129
    const/16 v24, 0x30

    .line 130
    .line 131
    invoke-static/range {v2 .. v26}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 132
    .line 133
    .line 134
    :goto_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 135
    .line 136
    return-object v0
.end method
