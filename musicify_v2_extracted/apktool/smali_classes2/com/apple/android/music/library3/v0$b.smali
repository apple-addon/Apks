.class public final Lcom/apple/android/music/library3/v0$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library3/v0;->g(Lcom/apple/android/music/library3/H;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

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
.field public final synthetic a:Lcom/apple/android/music/library3/H;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library3/H;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library3/v0$b;->a:Lcom/apple/android/music/library3/H;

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
    if-ne v0, v2, :cond_0

    .line 27
    .line 28
    invoke-interface {v1}, Lz0/n;->j()Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-nez v0, :cond_1

    .line 33
    .line 34
    :cond_0
    move-object/from16 v0, p0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    invoke-interface {v1}, Lz0/n;->I()V

    .line 38
    .line 39
    .line 40
    goto :goto_1

    .line 41
    :goto_0
    iget-object v0, v0, Lcom/apple/android/music/library3/v0$b;->a:Lcom/apple/android/music/library3/H;

    .line 42
    .line 43
    sget-object v2, LRb/n;->e:Lz0/E1;

    .line 44
    .line 45
    invoke-interface {v1, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    check-cast v2, Lbc/g;

    .line 50
    .line 51
    iget-object v2, v2, Lbc/g;->h:Lg8/a;

    .line 52
    .line 53
    invoke-virtual {v2, v1}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 54
    .line 55
    .line 56
    move-result-object v21

    .line 57
    sget-object v2, LRb/n;->d:Lz0/E1;

    .line 58
    .line 59
    invoke-interface {v1, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    check-cast v2, Lbc/a;

    .line 64
    .line 65
    iget-wide v3, v2, Lbc/a;->A:J

    .line 66
    .line 67
    new-instance v13, LK1/h;

    .line 68
    .line 69
    const/4 v2, 0x3

    .line 70
    invoke-direct {v13, v2}, LK1/h;-><init>(I)V

    .line 71
    .line 72
    .line 73
    const/16 v24, 0x0

    .line 74
    .line 75
    const v25, 0x1fbfa

    .line 76
    .line 77
    .line 78
    iget-object v0, v0, Lcom/apple/android/music/library3/H;->b:Ljava/lang/String;

    .line 79
    .line 80
    const/4 v2, 0x0

    .line 81
    const-wide/16 v5, 0x0

    .line 82
    .line 83
    const/4 v7, 0x0

    .line 84
    const/4 v8, 0x0

    .line 85
    const/4 v9, 0x0

    .line 86
    const-wide/16 v10, 0x0

    .line 87
    .line 88
    const/4 v12, 0x0

    .line 89
    const-wide/16 v14, 0x0

    .line 90
    .line 91
    const/16 v16, 0x0

    .line 92
    .line 93
    const/16 v17, 0x0

    .line 94
    .line 95
    const/16 v18, 0x0

    .line 96
    .line 97
    const/16 v19, 0x0

    .line 98
    .line 99
    const/16 v20, 0x0

    .line 100
    .line 101
    const/16 v23, 0x0

    .line 102
    .line 103
    move-object/from16 v22, v1

    .line 104
    .line 105
    move-object v1, v0

    .line 106
    invoke-static/range {v1 .. v25}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 107
    .line 108
    .line 109
    move-object/from16 v0, v22

    .line 110
    .line 111
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 112
    .line 113
    const v2, 0x7f07013f

    .line 114
    .line 115
    .line 116
    invoke-static {v0, v2}, LE1/M;->f(Lz0/n;I)F

    .line 117
    .line 118
    .line 119
    move-result v2

    .line 120
    invoke-static {v1, v2}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    invoke-static {v1, v0}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 125
    .line 126
    .line 127
    :goto_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 128
    .line 129
    return-object v0
.end method
