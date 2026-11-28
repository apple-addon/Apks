.class public final synthetic LS/X;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:[I

.field public final synthetic b:I

.field public final synthetic c:I

.field public final synthetic d:I

.field public final synthetic e:[Lm1/y0;

.field public final synthetic f:LS/Y;

.field public final synthetic g:I

.field public final synthetic h:LO1/n;

.field public final synthetic j:I

.field public final synthetic k:[I


# direct methods
.method public synthetic constructor <init>([IIII[Lm1/y0;LS/Y;ILO1/n;I[I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LS/X;->a:[I

    .line 5
    .line 6
    iput p2, p0, LS/X;->b:I

    .line 7
    .line 8
    iput p3, p0, LS/X;->c:I

    .line 9
    .line 10
    iput p4, p0, LS/X;->d:I

    .line 11
    .line 12
    iput-object p5, p0, LS/X;->e:[Lm1/y0;

    .line 13
    .line 14
    iput-object p6, p0, LS/X;->f:LS/Y;

    .line 15
    .line 16
    iput p7, p0, LS/X;->g:I

    .line 17
    .line 18
    iput-object p8, p0, LS/X;->h:LO1/n;

    .line 19
    .line 20
    iput p9, p0, LS/X;->j:I

    .line 21
    .line 22
    iput-object p10, p0, LS/X;->k:[I

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    check-cast p1, Lm1/y0$a;

    .line 2
    .line 3
    iget-object v0, p0, LS/X;->a:[I

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget v1, p0, LS/X;->b:I

    .line 8
    .line 9
    aget v0, v0, v1

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    iget v1, p0, LS/X;->c:I

    .line 14
    .line 15
    move v2, v1

    .line 16
    :goto_1
    iget v3, p0, LS/X;->d:I

    .line 17
    .line 18
    if-ge v2, v3, :cond_5

    .line 19
    .line 20
    iget-object v3, p0, LS/X;->e:[Lm1/y0;

    .line 21
    .line 22
    aget-object v3, v3, v2

    .line 23
    .line 24
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iget-object v4, p0, LS/X;->h:LO1/n;

    .line 28
    .line 29
    iget v5, p0, LS/X;->j:I

    .line 30
    .line 31
    iget-object v6, p0, LS/X;->f:LS/Y;

    .line 32
    .line 33
    iget v7, p0, LS/X;->g:I

    .line 34
    .line 35
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    invoke-interface {v3}, Lm1/e0;->d()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v8

    .line 42
    instance-of v9, v8, LS/X0;

    .line 43
    .line 44
    if-eqz v9, :cond_1

    .line 45
    .line 46
    check-cast v8, LS/X0;

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_1
    const/4 v8, 0x0

    .line 50
    :goto_2
    if-eqz v8, :cond_2

    .line 51
    .line 52
    iget-object v8, v8, LS/X0;->c:LS/F;

    .line 53
    .line 54
    if-nez v8, :cond_3

    .line 55
    .line 56
    :cond_2
    invoke-interface {v6}, LS/Y;->f()LS/F;

    .line 57
    .line 58
    .line 59
    move-result-object v8

    .line 60
    :cond_3
    invoke-virtual {v8, v7, v4, v3, v5}, LS/F;->a(ILO1/n;Lm1/y0;I)I

    .line 61
    .line 62
    .line 63
    move-result v4

    .line 64
    add-int/2addr v4, v0

    .line 65
    invoke-interface {v6}, LS/Y;->i()Z

    .line 66
    .line 67
    .line 68
    move-result v5

    .line 69
    iget-object v6, p0, LS/X;->k:[I

    .line 70
    .line 71
    if-eqz v5, :cond_4

    .line 72
    .line 73
    sub-int v5, v2, v1

    .line 74
    .line 75
    aget v5, v6, v5

    .line 76
    .line 77
    invoke-static {p1, v3, v5, v4}, Lm1/y0$a;->i(Lm1/y0$a;Lm1/y0;II)V

    .line 78
    .line 79
    .line 80
    goto :goto_3

    .line 81
    :cond_4
    sub-int v5, v2, v1

    .line 82
    .line 83
    aget v5, v6, v5

    .line 84
    .line 85
    invoke-static {p1, v3, v4, v5}, Lm1/y0$a;->i(Lm1/y0$a;Lm1/y0;II)V

    .line 86
    .line 87
    .line 88
    :goto_3
    add-int/lit8 v2, v2, 0x1

    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 92
    .line 93
    return-object p0
.end method
