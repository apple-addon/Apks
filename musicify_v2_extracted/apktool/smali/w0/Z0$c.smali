.class public final Lw0/Z0$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lw0/Z0;->a(Ljava/lang/Long;Ljava/lang/Long;Loi/p;Lx0/M;Lui/f;Lw0/H0;Lw0/Z3;Lw0/F0;LT0/A;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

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
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/Z0$c;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/Z0$c;->b:Ljava/lang/String;

    .line 7
    .line 8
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
    if-eqz v2, :cond_3

    .line 31
    .line 32
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 33
    .line 34
    iget-object v3, v0, Lw0/Z0$c;->a:Ljava/lang/String;

    .line 35
    .line 36
    invoke-interface {v1, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v5

    .line 40
    iget-object v6, v0, Lw0/Z0$c;->b:Ljava/lang/String;

    .line 41
    .line 42
    invoke-interface {v1, v6}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v7

    .line 46
    or-int/2addr v5, v7

    .line 47
    invoke-interface {v1}, Lz0/n;->A()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v7

    .line 51
    if-nez v5, :cond_1

    .line 52
    .line 53
    sget-object v5, Lz0/n$a;->a:Lz0/n$a$a;

    .line 54
    .line 55
    if-ne v7, v5, :cond_2

    .line 56
    .line 57
    :cond_1
    new-instance v7, LW/t;

    .line 58
    .line 59
    iget-object v0, v0, Lw0/Z0$c;->a:Ljava/lang/String;

    .line 60
    .line 61
    const/4 v5, 0x4

    .line 62
    invoke-direct {v7, v0, v5, v6}, LW/t;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    invoke-interface {v1, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    :cond_2
    check-cast v7, Loi/l;

    .line 69
    .line 70
    invoke-static {v2, v4, v7}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    const/16 v23, 0x0

    .line 75
    .line 76
    const v24, 0x3fffc

    .line 77
    .line 78
    .line 79
    move-object/from16 v21, v1

    .line 80
    .line 81
    move-object v1, v0

    .line 82
    move-object v0, v3

    .line 83
    const-wide/16 v2, 0x0

    .line 84
    .line 85
    const-wide/16 v4, 0x0

    .line 86
    .line 87
    const/4 v6, 0x0

    .line 88
    const/4 v7, 0x0

    .line 89
    const/4 v8, 0x0

    .line 90
    const-wide/16 v9, 0x0

    .line 91
    .line 92
    const/4 v11, 0x0

    .line 93
    const/4 v12, 0x0

    .line 94
    const-wide/16 v13, 0x0

    .line 95
    .line 96
    const/4 v15, 0x0

    .line 97
    const/16 v16, 0x0

    .line 98
    .line 99
    const/16 v17, 0x0

    .line 100
    .line 101
    const/16 v18, 0x0

    .line 102
    .line 103
    const/16 v19, 0x0

    .line 104
    .line 105
    const/16 v20, 0x0

    .line 106
    .line 107
    const/16 v22, 0x0

    .line 108
    .line 109
    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 110
    .line 111
    .line 112
    goto :goto_1

    .line 113
    :cond_3
    move-object/from16 v21, v1

    .line 114
    .line 115
    invoke-interface/range {v21 .. v21}, Lz0/n;->I()V

    .line 116
    .line 117
    .line 118
    :goto_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 119
    .line 120
    return-object v0
.end method
