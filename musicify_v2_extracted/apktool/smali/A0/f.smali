.class public final synthetic LA0/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Lz0/a;

.field public final synthetic b:Lz0/o1;

.field public final synthetic c:LA0/e;


# direct methods
.method public synthetic constructor <init>(Lz0/a;Lz0/o1;LA0/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LA0/f;->a:Lz0/a;

    .line 5
    .line 6
    iput-object p2, p0, LA0/f;->b:Lz0/o1;

    .line 7
    .line 8
    iput-object p3, p0, LA0/f;->c:LA0/e;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 5

    .line 1
    iget-object v0, p0, LA0/f;->b:Lz0/o1;

    .line 2
    .line 3
    iget-object v1, p0, LA0/f;->a:Lz0/a;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lz0/o1;->c(Lz0/a;)I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    iget v2, v0, Lz0/o1;->t:I

    .line 12
    .line 13
    sub-int/2addr v1, v2

    .line 14
    invoke-virtual {v0, v1}, Lz0/o1;->a(I)V

    .line 15
    .line 16
    .line 17
    :cond_0
    iget v1, v0, Lz0/o1;->t:I

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-static {v0, v2, v1, v2}, LN0/c;->a(Lz0/o1;Ljava/lang/Integer;ILjava/lang/Integer;)Ljava/util/List;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-static {v0}, Lbi/v;->m0(Ljava/util/List;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    check-cast v1, LN0/d;

    .line 29
    .line 30
    if-eqz v1, :cond_1

    .line 31
    .line 32
    iget-object v2, v1, LN0/d;->b:Ljava/lang/Integer;

    .line 33
    .line 34
    :cond_1
    iget-object p0, p0, LA0/f;->c:LA0/e;

    .line 35
    .line 36
    invoke-interface {p0, v2}, LA0/e;->d(Ljava/lang/Integer;)Ljava/util/List;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    if-eqz v2, :cond_3

    .line 41
    .line 42
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-eqz v1, :cond_2

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    invoke-static {p0}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    check-cast v1, LN0/d;

    .line 54
    .line 55
    check-cast p0, Ljava/lang/Iterable;

    .line 56
    .line 57
    const/4 v3, 0x1

    .line 58
    invoke-static {p0, v3}, Lbi/v;->V(Ljava/lang/Iterable;I)Ljava/util/List;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    iget v1, v1, LN0/d;->a:I

    .line 63
    .line 64
    new-instance v3, LN0/d;

    .line 65
    .line 66
    const/4 v4, 0x0

    .line 67
    invoke-direct {v3, v1, v4, v2}, LN0/d;-><init>(ILD0/n;Ljava/lang/Integer;)V

    .line 68
    .line 69
    .line 70
    invoke-static {v3}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    check-cast v1, Ljava/util/Collection;

    .line 75
    .line 76
    check-cast p0, Ljava/lang/Iterable;

    .line 77
    .line 78
    invoke-static {p0, v1}, Lbi/v;->u0(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    :cond_3
    :goto_0
    new-instance v1, LN0/a;

    .line 83
    .line 84
    check-cast v0, Ljava/util/Collection;

    .line 85
    .line 86
    check-cast p0, Ljava/lang/Iterable;

    .line 87
    .line 88
    invoke-static {p0, v0}, Lbi/v;->u0(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    invoke-direct {v1, p0}, LN0/a;-><init>(Ljava/util/List;)V

    .line 93
    .line 94
    .line 95
    return-object v1
.end method
