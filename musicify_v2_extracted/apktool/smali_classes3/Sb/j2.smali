.class public final LSb/j2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LU/d;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/CharSequence;


# direct methods
.method public constructor <init>(Ljava/lang/CharSequence;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/j2;->a:Ljava/lang/CharSequence;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 26

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    check-cast v0, LU/d;

    .line 4
    .line 5
    move-object/from16 v1, p2

    .line 6
    .line 7
    check-cast v1, Lz0/n;

    .line 8
    .line 9
    move-object/from16 v2, p3

    .line 10
    .line 11
    check-cast v2, Ljava/lang/Number;

    .line 12
    .line 13
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    const-string v3, "$this$item"

    .line 18
    .line 19
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    and-int/lit8 v0, v2, 0x11

    .line 23
    .line 24
    const/16 v2, 0x10

    .line 25
    .line 26
    if-ne v0, v2, :cond_1

    .line 27
    .line 28
    invoke-interface {v1}, Lz0/n;->j()Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-nez v0, :cond_0

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    invoke-interface {v1}, Lz0/n;->I()V

    .line 36
    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_1
    :goto_0
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 40
    .line 41
    const-string v2, "preference_summary"

    .line 42
    .line 43
    invoke-static {v0, v2, v1}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    const v2, 0x7f0700e6

    .line 48
    .line 49
    .line 50
    invoke-static {v1, v2}, LE1/M;->f(Lz0/n;I)F

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    const v3, 0x7f07050d

    .line 55
    .line 56
    .line 57
    invoke-static {v1, v3}, LE1/M;->f(Lz0/n;I)F

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    invoke-static {v0, v2, v3}, LS/O0;->g(LO0/i;FF)LO0/i;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    move-object/from16 v0, p0

    .line 66
    .line 67
    iget-object v0, v0, LSb/j2;->a:Ljava/lang/CharSequence;

    .line 68
    .line 69
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    sget-object v3, LRb/n;->e:Lz0/E1;

    .line 74
    .line 75
    invoke-interface {v1, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    check-cast v3, Lbc/g;

    .line 80
    .line 81
    iget-object v3, v3, Lbc/g;->t:Lg8/a;

    .line 82
    .line 83
    invoke-virtual {v3, v1}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 84
    .line 85
    .line 86
    move-result-object v21

    .line 87
    sget-object v3, LRb/n;->d:Lz0/E1;

    .line 88
    .line 89
    invoke-interface {v1, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    check-cast v3, Lbc/a;

    .line 94
    .line 95
    iget-wide v3, v3, Lbc/a;->A:J

    .line 96
    .line 97
    const/16 v24, 0x0

    .line 98
    .line 99
    const v25, 0x1fff8

    .line 100
    .line 101
    .line 102
    const-wide/16 v5, 0x0

    .line 103
    .line 104
    const/4 v7, 0x0

    .line 105
    const/4 v8, 0x0

    .line 106
    const/4 v9, 0x0

    .line 107
    const-wide/16 v10, 0x0

    .line 108
    .line 109
    const/4 v12, 0x0

    .line 110
    const/4 v13, 0x0

    .line 111
    const-wide/16 v14, 0x0

    .line 112
    .line 113
    const/16 v16, 0x0

    .line 114
    .line 115
    const/16 v17, 0x0

    .line 116
    .line 117
    const/16 v18, 0x0

    .line 118
    .line 119
    const/16 v19, 0x0

    .line 120
    .line 121
    const/16 v20, 0x0

    .line 122
    .line 123
    const/16 v23, 0x0

    .line 124
    .line 125
    move-object/from16 v22, v1

    .line 126
    .line 127
    move-object v1, v0

    .line 128
    invoke-static/range {v1 .. v25}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 129
    .line 130
    .line 131
    :goto_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 132
    .line 133
    return-object v0
.end method
