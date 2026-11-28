.class public final LL3/i$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LR3/K$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LL3/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# instance fields
.field public final synthetic a:LL3/i;


# direct methods
.method public constructor <init>(LL3/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LL3/i$a;->a:LL3/i;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 11

    .line 1
    iget-object p0, p0, LL3/i$a;->a:LL3/i;

    .line 2
    .line 3
    iget v0, p0, LL3/i;->U:I

    .line 4
    .line 5
    add-int/lit8 v0, v0, -0x1

    .line 6
    .line 7
    iput v0, p0, LL3/i;->U:I

    .line 8
    .line 9
    if-lez v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object v0, p0, LL3/i;->W:[LL3/m;

    .line 13
    .line 14
    array-length v1, v0

    .line 15
    array-length v1, v0

    .line 16
    const/4 v2, 0x0

    .line 17
    move v3, v2

    .line 18
    move v4, v3

    .line 19
    :goto_0
    if-ge v3, v1, :cond_1

    .line 20
    .line 21
    aget-object v5, v0, v3

    .line 22
    .line 23
    invoke-virtual {v5}, LL3/m;->l()V

    .line 24
    .line 25
    .line 26
    iget-object v5, v5, LL3/m;->l0:LR3/T;

    .line 27
    .line 28
    iget v5, v5, LR3/T;->a:I

    .line 29
    .line 30
    add-int/2addr v4, v5

    .line 31
    add-int/lit8 v3, v3, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    new-array v0, v4, [Lz3/N;

    .line 35
    .line 36
    iget-object v1, p0, LL3/i;->W:[LL3/m;

    .line 37
    .line 38
    array-length v3, v1

    .line 39
    move v4, v2

    .line 40
    move v5, v4

    .line 41
    :goto_1
    if-ge v4, v3, :cond_3

    .line 42
    .line 43
    aget-object v6, v1, v4

    .line 44
    .line 45
    invoke-virtual {v6}, LL3/m;->l()V

    .line 46
    .line 47
    .line 48
    iget-object v7, v6, LL3/m;->l0:LR3/T;

    .line 49
    .line 50
    iget v7, v7, LR3/T;->a:I

    .line 51
    .line 52
    move v8, v2

    .line 53
    :goto_2
    if-ge v8, v7, :cond_2

    .line 54
    .line 55
    invoke-virtual {v6}, LL3/m;->l()V

    .line 56
    .line 57
    .line 58
    iget-object v9, v6, LL3/m;->l0:LR3/T;

    .line 59
    .line 60
    invoke-virtual {v9, v8}, LR3/T;->a(I)Lz3/N;

    .line 61
    .line 62
    .line 63
    move-result-object v9

    .line 64
    add-int/lit8 v10, v5, 0x1

    .line 65
    .line 66
    aput-object v9, v0, v5

    .line 67
    .line 68
    add-int/lit8 v8, v8, 0x1

    .line 69
    .line 70
    move v5, v10

    .line 71
    goto :goto_2

    .line 72
    :cond_2
    add-int/lit8 v4, v4, 0x1

    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_3
    new-instance v1, LR3/T;

    .line 76
    .line 77
    invoke-direct {v1, v0}, LR3/T;-><init>([Lz3/N;)V

    .line 78
    .line 79
    .line 80
    iput-object v1, p0, LL3/i;->V:LR3/T;

    .line 81
    .line 82
    iget-object v0, p0, LL3/i;->T:LR3/u$a;

    .line 83
    .line 84
    invoke-interface {v0, p0}, LR3/u$a;->b(LR3/u;)V

    .line 85
    .line 86
    .line 87
    return-void
.end method

.method public final c(LR3/K;)V
    .locals 0

    .line 1
    iget-object p0, p0, LL3/i$a;->a:LL3/i;

    .line 2
    .line 3
    iget-object p1, p0, LL3/i;->T:LR3/u$a;

    .line 4
    .line 5
    invoke-interface {p1, p0}, LR3/K$a;->c(LR3/K;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
