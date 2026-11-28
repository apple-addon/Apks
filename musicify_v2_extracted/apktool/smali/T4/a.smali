.class public final synthetic LT4/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/paging/T;

.field public final synthetic b:Landroidx/paging/T;

.field public final synthetic c:Landroidx/paging/a;

.field public final synthetic d:I

.field public final synthetic e:Landroidx/paging/T;

.field public final synthetic f:Landroidx/paging/h0;


# direct methods
.method public synthetic constructor <init>(Landroidx/paging/T;Landroidx/paging/T;Landroidx/paging/a;ILandroidx/paging/T;Landroidx/paging/h0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LT4/a;->a:Landroidx/paging/T;

    .line 5
    .line 6
    iput-object p2, p0, LT4/a;->b:Landroidx/paging/T;

    .line 7
    .line 8
    iput-object p3, p0, LT4/a;->c:Landroidx/paging/a;

    .line 9
    .line 10
    iput p4, p0, LT4/a;->d:I

    .line 11
    .line 12
    iput-object p5, p0, LT4/a;->e:Landroidx/paging/T;

    .line 13
    .line 14
    iput-object p6, p0, LT4/a;->f:Landroidx/paging/h0;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 14

    .line 1
    iget-object v4, p0, LT4/a;->b:Landroidx/paging/T;

    .line 2
    .line 3
    iget-object v1, p0, LT4/a;->c:Landroidx/paging/a;

    .line 4
    .line 5
    const-string v0, "this$0"

    .line 6
    .line 7
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object v6, p0, LT4/a;->f:Landroidx/paging/h0;

    .line 11
    .line 12
    iget-object v7, p0, LT4/a;->a:Landroidx/paging/T;

    .line 13
    .line 14
    iget-object v9, v7, Landroidx/paging/T;->d:Landroidx/paging/V;

    .line 15
    .line 16
    iget-object v0, v1, Landroidx/paging/a;->b:Landroidx/recyclerview/widget/c;

    .line 17
    .line 18
    iget-object v11, v0, Landroidx/recyclerview/widget/c;->c:Landroidx/recyclerview/widget/m$e;

    .line 19
    .line 20
    const-string v0, "config.diffCallback"

    .line 21
    .line 22
    invoke-static {v11, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const-string v0, "<this>"

    .line 26
    .line 27
    invoke-static {v9, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    iget-object v10, v4, Landroidx/paging/T;->d:Landroidx/paging/V;

    .line 31
    .line 32
    const-string v0, "newList"

    .line 33
    .line 34
    invoke-static {v10, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    iget v12, v9, Landroidx/paging/V;->f:I

    .line 38
    .line 39
    iget v13, v10, Landroidx/paging/V;->f:I

    .line 40
    .line 41
    new-instance v8, LT4/h0;

    .line 42
    .line 43
    invoke-direct/range {v8 .. v13}, LT4/h0;-><init>(LT4/g0;LT4/g0;Landroidx/recyclerview/widget/m$e;II)V

    .line 44
    .line 45
    .line 46
    invoke-static {v8}, Landroidx/recyclerview/widget/m;->a(Landroidx/recyclerview/widget/m$b;)Landroidx/recyclerview/widget/m$d;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    iget v2, v9, Landroidx/paging/V;->f:I

    .line 51
    .line 52
    const/4 v3, 0x0

    .line 53
    invoke-static {v3, v2}, Lui/j;->n(II)Lui/f;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    instance-of v5, v2, Ljava/util/Collection;

    .line 58
    .line 59
    if-eqz v5, :cond_0

    .line 60
    .line 61
    move-object v5, v2

    .line 62
    check-cast v5, Ljava/util/Collection;

    .line 63
    .line 64
    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    .line 65
    .line 66
    .line 67
    move-result v5

    .line 68
    if-eqz v5, :cond_0

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_0
    invoke-virtual {v2}, Lui/d;->iterator()Ljava/util/Iterator;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    :cond_1
    move-object v5, v2

    .line 76
    check-cast v5, Lui/e;

    .line 77
    .line 78
    iget-boolean v5, v5, Lui/e;->c:Z

    .line 79
    .line 80
    if-eqz v5, :cond_2

    .line 81
    .line 82
    move-object v5, v2

    .line 83
    check-cast v5, Lbi/D;

    .line 84
    .line 85
    invoke-virtual {v5}, Lbi/D;->a()I

    .line 86
    .line 87
    .line 88
    move-result v5

    .line 89
    invoke-virtual {v0, v5}, Landroidx/recyclerview/widget/m$d;->a(I)I

    .line 90
    .line 91
    .line 92
    move-result v5

    .line 93
    const/4 v8, -0x1

    .line 94
    if-eq v5, v8, :cond_1

    .line 95
    .line 96
    const/4 v3, 0x1

    .line 97
    :cond_2
    :goto_0
    new-instance v5, LT4/f0;

    .line 98
    .line 99
    invoke-direct {v5, v0, v3}, LT4/f0;-><init>(Landroidx/recyclerview/widget/m$d;Z)V

    .line 100
    .line 101
    .line 102
    new-instance v0, LT4/b;

    .line 103
    .line 104
    iget v2, p0, LT4/a;->d:I

    .line 105
    .line 106
    iget-object v3, p0, LT4/a;->e:Landroidx/paging/T;

    .line 107
    .line 108
    invoke-direct/range {v0 .. v7}, LT4/b;-><init>(Landroidx/paging/a;ILandroidx/paging/T;Landroidx/paging/T;LT4/f0;Landroidx/paging/h0;Landroidx/paging/T;)V

    .line 109
    .line 110
    .line 111
    invoke-static {}, Lr/c;->h1()Lr/c;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    invoke-virtual {p0, v0}, Lr/c;->i1(Ljava/lang/Runnable;)V

    .line 116
    .line 117
    .line 118
    return-void
.end method
