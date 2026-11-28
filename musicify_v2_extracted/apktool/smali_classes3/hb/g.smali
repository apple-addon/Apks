.class public final Lhb/g;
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
.field public final synthetic a:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lhb/g;->a:Ljava/lang/String;

    .line 5
    .line 6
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
    and-int/lit8 v2, v2, 0x3

    .line 16
    .line 17
    const/4 v3, 0x2

    .line 18
    if-ne v2, v3, :cond_1

    .line 19
    .line 20
    invoke-interface {v1}, Lz0/n;->j()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-nez v2, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-interface {v1}, Lz0/n;->I()V

    .line 28
    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    :goto_0
    iget-object v2, v0, Lhb/g;->a:Ljava/lang/String;

    .line 32
    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-nez v2, :cond_2

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_2
    sget-object v2, LRb/n;->e:Lz0/E1;

    .line 43
    .line 44
    invoke-interface {v1, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    check-cast v2, Lbc/g;

    .line 49
    .line 50
    iget-object v2, v2, Lbc/g;->j:Lg8/a;

    .line 51
    .line 52
    invoke-virtual {v2, v1}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 53
    .line 54
    .line 55
    move-result-object v20

    .line 56
    sget-object v2, LRb/n;->d:Lz0/E1;

    .line 57
    .line 58
    invoke-interface {v1, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    check-cast v2, Lbc/a;

    .line 63
    .line 64
    iget-wide v2, v2, Lbc/a;->A:J

    .line 65
    .line 66
    sget-object v4, LO0/i$a;->a:LO0/i$a;

    .line 67
    .line 68
    sget v5, Lhb/a;->h:F

    .line 69
    .line 70
    sget v6, Lhb/a;->f:F

    .line 71
    .line 72
    sget v7, Lhb/a;->g:F

    .line 73
    .line 74
    invoke-static {v4, v5, v6, v5, v7}, LS/O0;->i(LO0/i;FFFF)LO0/i;

    .line 75
    .line 76
    .line 77
    move-result-object v4

    .line 78
    const/16 v23, 0x0

    .line 79
    .line 80
    const v24, 0x1fff8

    .line 81
    .line 82
    .line 83
    iget-object v0, v0, Lhb/g;->a:Ljava/lang/String;

    .line 84
    .line 85
    move-object/from16 v21, v1

    .line 86
    .line 87
    move-object v1, v4

    .line 88
    const-wide/16 v4, 0x0

    .line 89
    .line 90
    const/4 v6, 0x0

    .line 91
    const/4 v7, 0x0

    .line 92
    const/4 v8, 0x0

    .line 93
    const-wide/16 v9, 0x0

    .line 94
    .line 95
    const/4 v11, 0x0

    .line 96
    const/4 v12, 0x0

    .line 97
    const-wide/16 v13, 0x0

    .line 98
    .line 99
    const/4 v15, 0x0

    .line 100
    const/16 v16, 0x0

    .line 101
    .line 102
    const/16 v17, 0x0

    .line 103
    .line 104
    const/16 v18, 0x0

    .line 105
    .line 106
    const/16 v19, 0x0

    .line 107
    .line 108
    const/16 v22, 0x0

    .line 109
    .line 110
    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 111
    .line 112
    .line 113
    :cond_3
    :goto_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 114
    .line 115
    return-object v0
.end method
