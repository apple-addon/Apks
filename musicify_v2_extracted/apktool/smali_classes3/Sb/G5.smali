.class public final synthetic LSb/G5;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lm1/y0;

.field public final synthetic b:Lm1/y0;

.field public final synthetic c:I

.field public final synthetic d:I

.field public final synthetic e:Lm1/y0;

.field public final synthetic f:J

.field public final synthetic g:Lm1/y0;

.field public final synthetic h:I

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(Lm1/y0;Lm1/y0;IILm1/y0;JLm1/y0;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/G5;->a:Lm1/y0;

    .line 5
    .line 6
    iput-object p2, p0, LSb/G5;->b:Lm1/y0;

    .line 7
    .line 8
    iput p3, p0, LSb/G5;->c:I

    .line 9
    .line 10
    iput p4, p0, LSb/G5;->d:I

    .line 11
    .line 12
    iput-object p5, p0, LSb/G5;->e:Lm1/y0;

    .line 13
    .line 14
    iput-wide p6, p0, LSb/G5;->f:J

    .line 15
    .line 16
    iput-object p8, p0, LSb/G5;->g:Lm1/y0;

    .line 17
    .line 18
    iput p9, p0, LSb/G5;->h:I

    .line 19
    .line 20
    iput p10, p0, LSb/G5;->j:I

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    check-cast p1, Lm1/y0$a;

    .line 2
    .line 3
    const-string v0, "$this$layout"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sget-object v0, Lcom/apple/android/music/utils/ExtensionsKt;->a:Lm1/o;

    .line 9
    .line 10
    iget-object v1, p0, LSb/G5;->b:Lm1/y0;

    .line 11
    .line 12
    invoke-interface {v1, v0}, Lm1/e0;->h(Lm1/a;)I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    iget-object v3, p0, LSb/G5;->a:Lm1/y0;

    .line 17
    .line 18
    invoke-interface {v3, v0}, Lm1/e0;->h(Lm1/a;)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    const/4 v4, 0x0

    .line 23
    iget v5, p0, LSb/G5;->c:I

    .line 24
    .line 25
    iget v6, p0, LSb/G5;->d:I

    .line 26
    .line 27
    const/high16 v7, -0x80000000

    .line 28
    .line 29
    if-eq v2, v7, :cond_1

    .line 30
    .line 31
    if-ne v0, v7, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    add-int/2addr v2, v5

    .line 35
    sub-int/2addr v2, v0

    .line 36
    iget v0, v3, Lm1/y0;->b:I

    .line 37
    .line 38
    sub-int v0, v6, v0

    .line 39
    .line 40
    invoke-static {v4, v0}, Ljava/lang/Math;->max(II)I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    invoke-static {v2, v4, v0}, Lui/j;->h(III)I

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    goto :goto_1

    .line 53
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 54
    :goto_1
    iget v2, p0, LSb/G5;->j:I

    .line 55
    .line 56
    if-eqz v0, :cond_2

    .line 57
    .line 58
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    goto :goto_2

    .line 63
    :cond_2
    sub-int v0, v6, v2

    .line 64
    .line 65
    iget v7, v3, Lm1/y0;->b:I

    .line 66
    .line 67
    sub-int/2addr v0, v7

    .line 68
    div-int/lit8 v0, v0, 0x2

    .line 69
    .line 70
    if-gez v0, :cond_3

    .line 71
    .line 72
    move v0, v4

    .line 73
    :cond_3
    :goto_2
    invoke-static {p1, v3, v4, v0}, Lm1/y0$a;->k(Lm1/y0$a;Lm1/y0;II)V

    .line 74
    .line 75
    .line 76
    iget v0, v3, Lm1/y0;->a:I

    .line 77
    .line 78
    invoke-static {p1, v1, v0, v5}, Lm1/y0$a;->k(Lm1/y0$a;Lm1/y0;II)V

    .line 79
    .line 80
    .line 81
    iget-wide v0, p0, LSb/G5;->f:J

    .line 82
    .line 83
    invoke-static {v0, v1}, LO1/a;->h(J)I

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    iget-object v1, p0, LSb/G5;->e:Lm1/y0;

    .line 88
    .line 89
    iget v3, v1, Lm1/y0;->a:I

    .line 90
    .line 91
    sub-int/2addr v0, v3

    .line 92
    sub-int/2addr v6, v2

    .line 93
    iget v2, v1, Lm1/y0;->b:I

    .line 94
    .line 95
    sub-int v2, v6, v2

    .line 96
    .line 97
    div-int/lit8 v2, v2, 0x2

    .line 98
    .line 99
    if-gez v2, :cond_4

    .line 100
    .line 101
    goto :goto_3

    .line 102
    :cond_4
    move v4, v2

    .line 103
    :goto_3
    invoke-static {p1, v1, v0, v4}, Lm1/y0$a;->k(Lm1/y0$a;Lm1/y0;II)V

    .line 104
    .line 105
    .line 106
    iget-object v0, p0, LSb/G5;->g:Lm1/y0;

    .line 107
    .line 108
    if-eqz v0, :cond_5

    .line 109
    .line 110
    iget p0, p0, LSb/G5;->h:I

    .line 111
    .line 112
    invoke-static {p1, v0, p0, v6}, Lm1/y0$a;->k(Lm1/y0$a;Lm1/y0;II)V

    .line 113
    .line 114
    .line 115
    :cond_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 116
    .line 117
    return-object p0
.end method
