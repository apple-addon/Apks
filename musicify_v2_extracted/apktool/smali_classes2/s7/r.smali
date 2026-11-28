.class public final Ls7/r;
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
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

.field public final synthetic b:LO0/i;

.field public final synthetic c:Ls7/b;

.field public final synthetic d:I


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/b;LO0/i;Ls7/b;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls7/r;->a:Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 5
    .line 6
    iput-object p2, p0, Ls7/r;->b:LO0/i;

    .line 7
    .line 8
    iput-object p3, p0, Ls7/r;->c:Ls7/b;

    .line 9
    .line 10
    iput p4, p0, Ls7/r;->d:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    move-object v5, p1

    .line 2
    check-cast v5, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Number;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    const/4 p2, 0x3

    .line 11
    and-int/2addr p1, p2

    .line 12
    const/4 v0, 0x2

    .line 13
    if-ne p1, v0, :cond_1

    .line 14
    .line 15
    invoke-interface {v5}, Lz0/n;->j()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-interface {v5}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto :goto_2

    .line 26
    :cond_1
    :goto_0
    iget-object p1, p0, Ls7/r;->a:Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 27
    .line 28
    iget-object v0, p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;->a:Lcom/apple/android/music/collection/mediaapi/viewmodel/a;

    .line 29
    .line 30
    sget-object v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/a;->LOADING:Lcom/apple/android/music/collection/mediaapi/viewmodel/a;

    .line 31
    .line 32
    iget-object v2, p0, Ls7/r;->c:Ls7/b;

    .line 33
    .line 34
    if-eq v0, v1, :cond_3

    .line 35
    .line 36
    sget-object v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/a;->DOWNLOADING:Lcom/apple/android/music/collection/mediaapi/viewmodel/a;

    .line 37
    .line 38
    if-ne v0, v1, :cond_2

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_2
    const p2, -0x5f8ab650

    .line 42
    .line 43
    .line 44
    invoke-interface {v5, p2}, Lz0/n;->P(I)V

    .line 45
    .line 46
    .line 47
    iget p2, p0, Ls7/r;->d:I

    .line 48
    .line 49
    const/4 v0, 0x6

    .line 50
    invoke-static {p2, v5, v0}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    iget p1, p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;->b:I

    .line 55
    .line 56
    invoke-static {v5, p1}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    iget-wide v3, v2, Ls7/b;->e:J

    .line 61
    .line 62
    iget-object v2, p0, Ls7/r;->b:LO0/i;

    .line 63
    .line 64
    const/4 v6, 0x0

    .line 65
    const/4 v7, 0x0

    .line 66
    invoke-static/range {v0 .. v7}, Lw0/R1;->c(Lb1/d;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 67
    .line 68
    .line 69
    invoke-interface {v5}, Lz0/n;->J()V

    .line 70
    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_3
    :goto_1
    const p1, -0x5f8f4f1a

    .line 74
    .line 75
    .line 76
    invoke-interface {v5, p1}, Lz0/n;->P(I)V

    .line 77
    .line 78
    .line 79
    const/16 p1, 0x9

    .line 80
    .line 81
    int-to-float p1, p1

    .line 82
    iget-object p0, p0, Ls7/r;->b:LO0/i;

    .line 83
    .line 84
    invoke-static {p0, p1}, LS/O0;->f(LO0/i;F)LO0/i;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    const/high16 p1, 0x3f800000    # 1.0f

    .line 89
    .line 90
    invoke-static {p0, p1}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    move-object p0, v2

    .line 95
    iget-wide v1, p0, Ls7/b;->f:J

    .line 96
    .line 97
    new-instance v6, LX0/j;

    .line 98
    .line 99
    int-to-float p1, p2

    .line 100
    invoke-static {p1, v5}, Lcom/apple/android/music/utils/ExtensionsKt;->B(FLz0/n;)F

    .line 101
    .line 102
    .line 103
    move-result v9

    .line 104
    const/4 v7, 0x0

    .line 105
    const/16 v11, 0x1e

    .line 106
    .line 107
    const/4 v10, 0x0

    .line 108
    const/4 v8, 0x0

    .line 109
    invoke-direct/range {v6 .. v11}, LX0/j;-><init>(IIFFI)V

    .line 110
    .line 111
    .line 112
    iget-wide v3, p0, Ls7/b;->e:J

    .line 113
    .line 114
    const/16 v9, 0x1000

    .line 115
    .line 116
    move-object v8, v5

    .line 117
    move-object v5, v6

    .line 118
    const/4 v6, 0x0

    .line 119
    invoke-static/range {v0 .. v9}, LTb/c;->a(LO0/i;JJLX0/j;FILz0/n;I)V

    .line 120
    .line 121
    .line 122
    move-object v5, v8

    .line 123
    invoke-interface {v5}, Lz0/n;->J()V

    .line 124
    .line 125
    .line 126
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 127
    .line 128
    return-object p0
.end method
