.class public Landroidx/navigation/fragment/FragmentNavigator;
.super LO4/S;
.source "MusicApp"


# annotations
.annotation runtime LO4/S$b;
    value = "fragment"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/navigation/fragment/FragmentNavigator$ClearEntryStateViewModel;,
        Landroidx/navigation/fragment/FragmentNavigator$a;,
        Landroidx/navigation/fragment/FragmentNavigator$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LO4/S<",
        "Landroidx/navigation/fragment/FragmentNavigator$a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010#\n\u0002\u0008\u0006\u0008\u0017\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u000e\u000f\u0010J+\u0010\t\u001a\u00020\u00082\u0006\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nR\u001a\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\r\u00a8\u0006\u0011"
    }
    d2 = {
        "Landroidx/navigation/fragment/FragmentNavigator;",
        "LO4/S;",
        "Landroidx/navigation/fragment/FragmentNavigator$a;",
        "",
        "id",
        "",
        "isPop",
        "deduplicate",
        "",
        "addPendingOps",
        "(Ljava/lang/String;ZZ)V",
        "",
        "savedIds",
        "Ljava/util/Set;",
        "a",
        "b",
        "ClearEntryStateViewModel",
        "navigation-fragment_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public final c:Landroid/content/Context;

.field public final d:Landroidx/fragment/app/G;

.field public final e:I

.field public final f:Ljava/util/ArrayList;

.field public final g:Landroidx/navigation/fragment/c;

.field public final h:LS/o1;

.field private final savedIds:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroidx/fragment/app/G;I)V
    .locals 1

    .line 1
    const-string v0, "fragmentManager"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, LO4/S;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Landroidx/navigation/fragment/FragmentNavigator;->c:Landroid/content/Context;

    .line 10
    .line 11
    iput-object p2, p0, Landroidx/navigation/fragment/FragmentNavigator;->d:Landroidx/fragment/app/G;

    .line 12
    .line 13
    iput p3, p0, Landroidx/navigation/fragment/FragmentNavigator;->e:I

    .line 14
    .line 15
    new-instance p1, Ljava/util/LinkedHashSet;

    .line 16
    .line 17
    invoke-direct {p1}, Ljava/util/LinkedHashSet;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, Landroidx/navigation/fragment/FragmentNavigator;->savedIds:Ljava/util/Set;

    .line 21
    .line 22
    new-instance p1, Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 25
    .line 26
    .line 27
    iput-object p1, p0, Landroidx/navigation/fragment/FragmentNavigator;->f:Ljava/util/ArrayList;

    .line 28
    .line 29
    new-instance p1, Landroidx/navigation/fragment/c;

    .line 30
    .line 31
    invoke-direct {p1, p0}, Landroidx/navigation/fragment/c;-><init>(Landroidx/navigation/fragment/FragmentNavigator;)V

    .line 32
    .line 33
    .line 34
    iput-object p1, p0, Landroidx/navigation/fragment/FragmentNavigator;->g:Landroidx/navigation/fragment/c;

    .line 35
    .line 36
    new-instance p1, LS/o1;

    .line 37
    .line 38
    const/4 p2, 0x3

    .line 39
    invoke-direct {p1, p0, p2}, LS/o1;-><init>(Ljava/lang/Object;I)V

    .line 40
    .line 41
    .line 42
    iput-object p1, p0, Landroidx/navigation/fragment/FragmentNavigator;->h:LS/o1;

    .line 43
    .line 44
    return-void
.end method

.method private final addPendingOps(Ljava/lang/String;ZZ)V
    .locals 1

    .line 1
    iget-object p0, p0, Landroidx/navigation/fragment/FragmentNavigator;->f:Ljava/util/ArrayList;

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    new-instance p3, LR4/n;

    .line 6
    .line 7
    const/4 v0, 0x2

    .line 8
    invoke-direct {p3, p1, v0}, LR4/n;-><init>(Ljava/lang/Object;I)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0, p3}, Lbi/s;->K(Ljava/util/List;Loi/l;)Z

    .line 12
    .line 13
    .line 14
    :cond_0
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    new-instance p3, Lkotlin/Pair;

    .line 19
    .line 20
    invoke-direct {p3, p1, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public static synthetic k(Landroidx/navigation/fragment/FragmentNavigator;Ljava/lang/String;I)V
    .locals 3

    .line 1
    and-int/lit8 v0, p2, 0x2

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    move v0, v2

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v0, v1

    .line 10
    :goto_0
    and-int/lit8 p2, p2, 0x4

    .line 11
    .line 12
    if-eqz p2, :cond_1

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_1
    move v1, v2

    .line 16
    :goto_1
    invoke-direct {p0, p1, v0, v1}, Landroidx/navigation/fragment/FragmentNavigator;->addPendingOps(Ljava/lang/String;ZZ)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public static n()Z
    .locals 2

    .line 1
    const-string v0, "FragmentManager"

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    const-string v0, "FragmentNavigator"

    .line 11
    .line 12
    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    return v0

    .line 21
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 22
    return v0
.end method


# virtual methods
.method public final a()LO4/G;
    .locals 1

    .line 1
    new-instance v0, Landroidx/navigation/fragment/FragmentNavigator$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LO4/G;-><init>(LO4/S;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public d(Ljava/util/List;LO4/L;LO4/S$a;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LO4/s;",
            ">;",
            "LO4/L;",
            "LO4/S$a;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/navigation/fragment/FragmentNavigator;->d:Landroidx/fragment/app/G;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/G;->Q()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    goto/16 :goto_1

    .line 10
    .line 11
    :cond_0
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_6

    .line 20
    .line 21
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    check-cast v1, LO4/s;

    .line 26
    .line 27
    invoke-virtual {p0}, LO4/S;->b()LO4/U;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    iget-object v2, v2, LO4/U;->e:LQj/l0;

    .line 32
    .line 33
    iget-object v2, v2, LQj/l0;->a:LQj/j0;

    .line 34
    .line 35
    invoke-interface {v2}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    check-cast v2, Ljava/util/List;

    .line 40
    .line 41
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    const/4 v3, 0x0

    .line 46
    if-eqz p2, :cond_1

    .line 47
    .line 48
    if-nez v2, :cond_1

    .line 49
    .line 50
    iget-boolean v4, p2, LO4/L;->b:Z

    .line 51
    .line 52
    if-eqz v4, :cond_1

    .line 53
    .line 54
    iget-object v4, p0, Landroidx/navigation/fragment/FragmentNavigator;->savedIds:Ljava/util/Set;

    .line 55
    .line 56
    iget-object v5, v1, LO4/s;->f:Ljava/lang/String;

    .line 57
    .line 58
    invoke-interface {v4, v5}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v4

    .line 62
    if-eqz v4, :cond_1

    .line 63
    .line 64
    new-instance v2, Landroidx/fragment/app/G$s;

    .line 65
    .line 66
    iget-object v4, v1, LO4/s;->f:Ljava/lang/String;

    .line 67
    .line 68
    invoke-direct {v2, v0, v4}, Landroidx/fragment/app/G$s;-><init>(Landroidx/fragment/app/G;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0, v2, v3}, Landroidx/fragment/app/G;->w(Landroidx/fragment/app/G$q;Z)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0}, LO4/S;->b()LO4/U;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    invoke-virtual {v2, v1}, LO4/U;->i(LO4/s;)V

    .line 79
    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_1
    invoke-virtual {p0, v1, p2}, Landroidx/navigation/fragment/FragmentNavigator;->m(LO4/s;LO4/L;)Landroidx/fragment/app/a;

    .line 83
    .line 84
    .line 85
    move-result-object v4

    .line 86
    if-nez v2, :cond_3

    .line 87
    .line 88
    invoke-virtual {p0}, LO4/S;->b()LO4/U;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    iget-object v2, v2, LO4/U;->e:LQj/l0;

    .line 93
    .line 94
    iget-object v2, v2, LQj/l0;->a:LQj/j0;

    .line 95
    .line 96
    invoke-interface {v2}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    check-cast v2, Ljava/util/List;

    .line 101
    .line 102
    invoke-static {v2}, Lbi/v;->m0(Ljava/util/List;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    check-cast v2, LO4/s;

    .line 107
    .line 108
    const/4 v5, 0x6

    .line 109
    if-eqz v2, :cond_2

    .line 110
    .line 111
    iget-object v2, v2, LO4/s;->f:Ljava/lang/String;

    .line 112
    .line 113
    invoke-static {p0, v2, v5}, Landroidx/navigation/fragment/FragmentNavigator;->k(Landroidx/navigation/fragment/FragmentNavigator;Ljava/lang/String;I)V

    .line 114
    .line 115
    .line 116
    :cond_2
    iget-object v2, v1, LO4/s;->f:Ljava/lang/String;

    .line 117
    .line 118
    invoke-static {p0, v2, v5}, Landroidx/navigation/fragment/FragmentNavigator;->k(Landroidx/navigation/fragment/FragmentNavigator;Ljava/lang/String;I)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v4, v2}, Landroidx/fragment/app/S;->c(Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    :cond_3
    instance-of v2, p3, Landroidx/navigation/fragment/FragmentNavigator$b;

    .line 125
    .line 126
    if-nez v2, :cond_5

    .line 127
    .line 128
    invoke-virtual {v4, v3}, Landroidx/fragment/app/a;->h(Z)I

    .line 129
    .line 130
    .line 131
    invoke-static {}, Landroidx/navigation/fragment/FragmentNavigator;->n()Z

    .line 132
    .line 133
    .line 134
    move-result v2

    .line 135
    if-eqz v2, :cond_4

    .line 136
    .line 137
    invoke-virtual {v1}, LO4/s;->toString()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    :cond_4
    invoke-virtual {p0}, LO4/S;->b()LO4/U;

    .line 141
    .line 142
    .line 143
    move-result-object v2

    .line 144
    invoke-virtual {v2, v1}, LO4/U;->i(LO4/s;)V

    .line 145
    .line 146
    .line 147
    goto/16 :goto_0

    .line 148
    .line 149
    :cond_5
    check-cast p3, Landroidx/navigation/fragment/FragmentNavigator$b;

    .line 150
    .line 151
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 152
    .line 153
    .line 154
    const/4 p0, 0x0

    .line 155
    invoke-static {p0}, Lbi/H;->z(Ljava/util/Map;)Ljava/util/Map;

    .line 156
    .line 157
    .line 158
    throw p0

    .line 159
    :cond_6
    :goto_1
    return-void
.end method

.method public final e(LO4/w$a;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, LO4/S;->e(LO4/w$a;)V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Landroidx/navigation/fragment/FragmentNavigator;->n()Z

    .line 5
    .line 6
    .line 7
    new-instance v0, Landroidx/navigation/fragment/e;

    .line 8
    .line 9
    invoke-direct {v0, p1, p0}, Landroidx/navigation/fragment/e;-><init>(LO4/w$a;Landroidx/navigation/fragment/FragmentNavigator;)V

    .line 10
    .line 11
    .line 12
    iget-object v1, p0, Landroidx/navigation/fragment/FragmentNavigator;->d:Landroidx/fragment/app/G;

    .line 13
    .line 14
    iget-object v2, v1, Landroidx/fragment/app/G;->o:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 15
    .line 16
    invoke-virtual {v2, v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    new-instance v0, Landroidx/navigation/fragment/g;

    .line 20
    .line 21
    invoke-direct {v0, p1, p0}, Landroidx/navigation/fragment/g;-><init>(LO4/w$a;Landroidx/navigation/fragment/FragmentNavigator;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1, v0}, Landroidx/fragment/app/G;->b(Landroidx/fragment/app/G$p;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final f(LO4/s;)V
    .locals 7

    .line 1
    iget-object v0, p0, Landroidx/navigation/fragment/FragmentNavigator;->d:Landroidx/fragment/app/G;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/G;->Q()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    const/4 v1, 0x0

    .line 11
    invoke-virtual {p0, p1, v1}, Landroidx/navigation/fragment/FragmentNavigator;->m(LO4/s;LO4/L;)Landroidx/fragment/app/a;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {p0}, LO4/S;->b()LO4/U;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    iget-object v2, v2, LO4/U;->e:LQj/l0;

    .line 20
    .line 21
    iget-object v2, v2, LQj/l0;->a:LQj/j0;

    .line 22
    .line 23
    invoke-interface {v2}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    check-cast v2, Ljava/util/List;

    .line 28
    .line 29
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    const/4 v4, 0x0

    .line 34
    const/4 v5, 0x1

    .line 35
    if-le v3, v5, :cond_2

    .line 36
    .line 37
    invoke-static {v2}, Lbi/o;->s(Ljava/util/List;)I

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    sub-int/2addr v3, v5

    .line 42
    invoke-static {v3, v2}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    check-cast v2, LO4/s;

    .line 47
    .line 48
    if-eqz v2, :cond_1

    .line 49
    .line 50
    const/4 v3, 0x6

    .line 51
    iget-object v2, v2, LO4/s;->f:Ljava/lang/String;

    .line 52
    .line 53
    invoke-static {p0, v2, v3}, Landroidx/navigation/fragment/FragmentNavigator;->k(Landroidx/navigation/fragment/FragmentNavigator;Ljava/lang/String;I)V

    .line 54
    .line 55
    .line 56
    :cond_1
    const/4 v2, 0x4

    .line 57
    iget-object v3, p1, LO4/s;->f:Ljava/lang/String;

    .line 58
    .line 59
    invoke-static {p0, v3, v2}, Landroidx/navigation/fragment/FragmentNavigator;->k(Landroidx/navigation/fragment/FragmentNavigator;Ljava/lang/String;I)V

    .line 60
    .line 61
    .line 62
    new-instance v2, Landroidx/fragment/app/G$r;

    .line 63
    .line 64
    const/4 v6, -0x1

    .line 65
    invoke-direct {v2, v0, v3, v6, v5}, Landroidx/fragment/app/G$r;-><init>(Landroidx/fragment/app/G;Ljava/lang/String;II)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0, v2, v4}, Landroidx/fragment/app/G;->w(Landroidx/fragment/app/G$q;Z)V

    .line 69
    .line 70
    .line 71
    const/4 v0, 0x2

    .line 72
    invoke-static {p0, v3, v0}, Landroidx/navigation/fragment/FragmentNavigator;->k(Landroidx/navigation/fragment/FragmentNavigator;Ljava/lang/String;I)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v1, v3}, Landroidx/fragment/app/S;->c(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    :cond_2
    invoke-virtual {v1, v4}, Landroidx/fragment/app/a;->h(Z)I

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0}, LO4/S;->b()LO4/U;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    invoke-virtual {p0, p1}, LO4/U;->c(LO4/s;)V

    .line 86
    .line 87
    .line 88
    return-void
.end method

.method public final g(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    const-string v0, "androidx-nav-fragment:navigator:savedIds"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Landroidx/navigation/fragment/FragmentNavigator;->savedIds:Ljava/util/Set;

    .line 10
    .line 11
    invoke-interface {v0}, Ljava/util/Set;->clear()V

    .line 12
    .line 13
    .line 14
    iget-object p0, p0, Landroidx/navigation/fragment/FragmentNavigator;->savedIds:Ljava/util/Set;

    .line 15
    .line 16
    check-cast p0, Ljava/util/Collection;

    .line 17
    .line 18
    invoke-static {p1, p0}, Lbi/s;->D(Ljava/lang/Iterable;Ljava/util/Collection;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public final h()Landroid/os/Bundle;
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/navigation/fragment/FragmentNavigator;->savedIds:Ljava/util/Set;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Set;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return-object p0

    .line 11
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    iget-object p0, p0, Landroidx/navigation/fragment/FragmentNavigator;->savedIds:Ljava/util/Set;

    .line 14
    .line 15
    check-cast p0, Ljava/util/Collection;

    .line 16
    .line 17
    invoke-direct {v0, p0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 18
    .line 19
    .line 20
    new-instance p0, Lkotlin/Pair;

    .line 21
    .line 22
    const-string v1, "androidx-nav-fragment:navigator:savedIds"

    .line 23
    .line 24
    invoke-direct {p0, v1, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    filled-new-array {p0}, [Lkotlin/Pair;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-static {p0}, Lr2/c;->a([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0
.end method

.method public final i(LO4/s;Z)V
    .locals 11

    .line 1
    iget-object v0, p0, Landroidx/navigation/fragment/FragmentNavigator;->d:Landroidx/fragment/app/G;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/G;->Q()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-virtual {p0}, LO4/S;->b()LO4/U;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    iget-object v1, v1, LO4/U;->e:LQj/l0;

    .line 15
    .line 16
    iget-object v1, v1, LQj/l0;->a:LQj/j0;

    .line 17
    .line 18
    invoke-interface {v1}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Ljava/util/List;

    .line 23
    .line 24
    invoke-interface {v1, p1}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    invoke-interface {v1, v2, v3}, Ljava/util/List;->subList(II)Ljava/util/List;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    invoke-static {v1}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    check-cast v4, LO4/s;

    .line 41
    .line 42
    const/4 v5, 0x1

    .line 43
    sub-int/2addr v2, v5

    .line 44
    invoke-static {v2, v1}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    check-cast v1, LO4/s;

    .line 49
    .line 50
    if-eqz v1, :cond_1

    .line 51
    .line 52
    const/4 v2, 0x6

    .line 53
    iget-object v1, v1, LO4/s;->f:Ljava/lang/String;

    .line 54
    .line 55
    invoke-static {p0, v1, v2}, Landroidx/navigation/fragment/FragmentNavigator;->k(Landroidx/navigation/fragment/FragmentNavigator;Ljava/lang/String;I)V

    .line 56
    .line 57
    .line 58
    :cond_1
    check-cast v3, Ljava/lang/Iterable;

    .line 59
    .line 60
    new-instance v1, Ljava/util/ArrayList;

    .line 61
    .line 62
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 63
    .line 64
    .line 65
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    :cond_2
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 70
    .line 71
    .line 72
    move-result v6

    .line 73
    if-eqz v6, :cond_4

    .line 74
    .line 75
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v6

    .line 79
    move-object v7, v6

    .line 80
    check-cast v7, LO4/s;

    .line 81
    .line 82
    iget-object v8, p0, Landroidx/navigation/fragment/FragmentNavigator;->f:Ljava/util/ArrayList;

    .line 83
    .line 84
    invoke-static {v8}, Lbi/v;->Q(Ljava/lang/Iterable;)Lbi/u;

    .line 85
    .line 86
    .line 87
    move-result-object v8

    .line 88
    new-instance v9, LS/z1;

    .line 89
    .line 90
    const/4 v10, 0x2

    .line 91
    invoke-direct {v9, v10}, LS/z1;-><init>(I)V

    .line 92
    .line 93
    .line 94
    invoke-static {v8, v9}, LFj/t;->H(LFj/i;Loi/l;)LFj/x;

    .line 95
    .line 96
    .line 97
    move-result-object v8

    .line 98
    iget-object v9, v7, LO4/s;->f:Ljava/lang/String;

    .line 99
    .line 100
    invoke-static {v8, v9}, LFj/t;->y(LFj/i;Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result v8

    .line 104
    if-nez v8, :cond_3

    .line 105
    .line 106
    iget-object v8, v4, LO4/s;->f:Ljava/lang/String;

    .line 107
    .line 108
    iget-object v7, v7, LO4/s;->f:Ljava/lang/String;

    .line 109
    .line 110
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result v7

    .line 114
    if-nez v7, :cond_2

    .line 115
    .line 116
    :cond_3
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    goto :goto_0

    .line 120
    :cond_4
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 125
    .line 126
    .line 127
    move-result v2

    .line 128
    if-eqz v2, :cond_5

    .line 129
    .line 130
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v2

    .line 134
    check-cast v2, LO4/s;

    .line 135
    .line 136
    iget-object v2, v2, LO4/s;->f:Ljava/lang/String;

    .line 137
    .line 138
    const/4 v6, 0x4

    .line 139
    invoke-static {p0, v2, v6}, Landroidx/navigation/fragment/FragmentNavigator;->k(Landroidx/navigation/fragment/FragmentNavigator;Ljava/lang/String;I)V

    .line 140
    .line 141
    .line 142
    goto :goto_1

    .line 143
    :cond_5
    const/4 v1, 0x0

    .line 144
    if-eqz p2, :cond_7

    .line 145
    .line 146
    invoke-static {v3}, Lbi/v;->x0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 147
    .line 148
    .line 149
    move-result-object v2

    .line 150
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 151
    .line 152
    .line 153
    move-result-object v2

    .line 154
    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 155
    .line 156
    .line 157
    move-result v3

    .line 158
    if-eqz v3, :cond_8

    .line 159
    .line 160
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v3

    .line 164
    check-cast v3, LO4/s;

    .line 165
    .line 166
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    move-result v5

    .line 170
    if-eqz v5, :cond_6

    .line 171
    .line 172
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    goto :goto_2

    .line 176
    :cond_6
    iget-object v5, v3, LO4/s;->f:Ljava/lang/String;

    .line 177
    .line 178
    new-instance v6, Landroidx/fragment/app/G$t;

    .line 179
    .line 180
    invoke-direct {v6, v0, v5}, Landroidx/fragment/app/G$t;-><init>(Landroidx/fragment/app/G;Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    invoke-virtual {v0, v6, v1}, Landroidx/fragment/app/G;->w(Landroidx/fragment/app/G$q;Z)V

    .line 184
    .line 185
    .line 186
    iget-object v5, p0, Landroidx/navigation/fragment/FragmentNavigator;->savedIds:Ljava/util/Set;

    .line 187
    .line 188
    check-cast v5, Ljava/util/Collection;

    .line 189
    .line 190
    iget-object v3, v3, LO4/s;->f:Ljava/lang/String;

    .line 191
    .line 192
    invoke-interface {v5, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 193
    .line 194
    .line 195
    goto :goto_2

    .line 196
    :cond_7
    new-instance v2, Landroidx/fragment/app/G$r;

    .line 197
    .line 198
    const/4 v3, -0x1

    .line 199
    iget-object v4, p1, LO4/s;->f:Ljava/lang/String;

    .line 200
    .line 201
    invoke-direct {v2, v0, v4, v3, v5}, Landroidx/fragment/app/G$r;-><init>(Landroidx/fragment/app/G;Ljava/lang/String;II)V

    .line 202
    .line 203
    .line 204
    invoke-virtual {v0, v2, v1}, Landroidx/fragment/app/G;->w(Landroidx/fragment/app/G$q;Z)V

    .line 205
    .line 206
    .line 207
    :cond_8
    invoke-static {}, Landroidx/navigation/fragment/FragmentNavigator;->n()Z

    .line 208
    .line 209
    .line 210
    move-result v0

    .line 211
    if-eqz v0, :cond_9

    .line 212
    .line 213
    invoke-virtual {p1}, LO4/s;->toString()Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    :cond_9
    invoke-virtual {p0}, LO4/S;->b()LO4/U;

    .line 217
    .line 218
    .line 219
    move-result-object p0

    .line 220
    invoke-virtual {p0, p1, p2}, LO4/U;->f(LO4/s;Z)V

    .line 221
    .line 222
    .line 223
    return-void
.end method

.method public final l(Landroidx/fragment/app/o;LO4/s;LO4/w$a;)V
    .locals 5

    .line 1
    const-string v0, "fragment"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Landroidx/fragment/app/o;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const-string v1, "<get-viewModelStore>(...)"

    .line 11
    .line 12
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    new-instance v1, Ls3/c;

    .line 16
    .line 17
    invoke-direct {v1}, Ls3/c;-><init>()V

    .line 18
    .line 19
    .line 20
    new-instance v2, LK/o;

    .line 21
    .line 22
    const/4 v3, 0x4

    .line 23
    invoke-direct {v2, v3}, LK/o;-><init>(I)V

    .line 24
    .line 25
    .line 26
    sget-object v3, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 27
    .line 28
    const-class v4, Landroidx/navigation/fragment/FragmentNavigator$ClearEntryStateViewModel;

    .line 29
    .line 30
    invoke-virtual {v3, v4}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    invoke-virtual {v1, v3, v2}, Ls3/c;->a(Lvi/d;Loi/l;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1}, Ls3/c;->b()Ls3/b;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    sget-object v2, Ls3/a$a;->b:Ls3/a$a;

    .line 42
    .line 43
    const-string v3, "defaultCreationExtras"

    .line 44
    .line 45
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    new-instance v3, Lu3/d;

    .line 49
    .line 50
    invoke-direct {v3, v0, v1, v2}, Lu3/d;-><init>(Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)V

    .line 51
    .line 52
    .line 53
    invoke-static {v4}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-interface {v0}, Lvi/d;->h()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    if-eqz v1, :cond_0

    .line 62
    .line 63
    const-string v2, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    .line 64
    .line 65
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-virtual {v3, v1, v0}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    check-cast v0, Landroidx/navigation/fragment/FragmentNavigator$ClearEntryStateViewModel;

    .line 74
    .line 75
    new-instance v1, Ljava/lang/ref/WeakReference;

    .line 76
    .line 77
    new-instance v2, Landroidx/navigation/fragment/f;

    .line 78
    .line 79
    invoke-direct {v2, p2, p3, p0, p1}, Landroidx/navigation/fragment/f;-><init>(LO4/s;LO4/w$a;Landroidx/navigation/fragment/FragmentNavigator;Landroidx/fragment/app/o;)V

    .line 80
    .line 81
    .line 82
    invoke-direct {v1, v2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0, v1}, Landroidx/navigation/fragment/FragmentNavigator$ClearEntryStateViewModel;->setCompleteTransition(Ljava/lang/ref/WeakReference;)V

    .line 86
    .line 87
    .line 88
    return-void

    .line 89
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 90
    .line 91
    const-string p1, "Local and anonymous classes can not be ViewModels"

    .line 92
    .line 93
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    throw p0
.end method

.method public final m(LO4/s;LO4/L;)Landroidx/fragment/app/a;
    .locals 7

    .line 1
    iget-object v0, p1, LO4/s;->b:LO4/G;

    .line 2
    .line 3
    const-string v1, "null cannot be cast to non-null type androidx.navigation.fragment.FragmentNavigator.Destination"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    check-cast v0, Landroidx/navigation/fragment/FragmentNavigator$a;

    .line 9
    .line 10
    iget-object v1, p1, LO4/s;->h:LR4/c;

    .line 11
    .line 12
    invoke-virtual {v1}, LR4/c;->a()Landroid/os/Bundle;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v0}, Landroidx/navigation/fragment/FragmentNavigator$a;->u()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const/4 v2, 0x0

    .line 21
    invoke-virtual {v0, v2}, Ljava/lang/String;->charAt(I)C

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    const/16 v4, 0x2e

    .line 26
    .line 27
    iget-object v5, p0, Landroidx/navigation/fragment/FragmentNavigator;->c:Landroid/content/Context;

    .line 28
    .line 29
    if-ne v3, v4, :cond_0

    .line 30
    .line 31
    new-instance v3, Ljava/lang/StringBuilder;

    .line 32
    .line 33
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v5}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    :cond_0
    iget-object v3, p0, Landroidx/navigation/fragment/FragmentNavigator;->d:Landroidx/fragment/app/G;

    .line 51
    .line 52
    invoke-virtual {v3}, Landroidx/fragment/app/G;->K()Landroidx/fragment/app/x;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    invoke-virtual {v5}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v4, v0}, Landroidx/fragment/app/x;->a(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    const-string v4, "instantiate(...)"

    .line 64
    .line 65
    invoke-static {v0, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0, v1}, Landroidx/fragment/app/o;->setArguments(Landroid/os/Bundle;)V

    .line 69
    .line 70
    .line 71
    new-instance v1, Landroidx/fragment/app/a;

    .line 72
    .line 73
    invoke-direct {v1, v3}, Landroidx/fragment/app/a;-><init>(Landroidx/fragment/app/G;)V

    .line 74
    .line 75
    .line 76
    const/4 v3, -0x1

    .line 77
    if-eqz p2, :cond_1

    .line 78
    .line 79
    iget v4, p2, LO4/L;->f:I

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_1
    move v4, v3

    .line 83
    :goto_0
    if-eqz p2, :cond_2

    .line 84
    .line 85
    iget v5, p2, LO4/L;->g:I

    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_2
    move v5, v3

    .line 89
    :goto_1
    if-eqz p2, :cond_3

    .line 90
    .line 91
    iget v6, p2, LO4/L;->h:I

    .line 92
    .line 93
    goto :goto_2

    .line 94
    :cond_3
    move v6, v3

    .line 95
    :goto_2
    if-eqz p2, :cond_4

    .line 96
    .line 97
    iget p2, p2, LO4/L;->i:I

    .line 98
    .line 99
    goto :goto_3

    .line 100
    :cond_4
    move p2, v3

    .line 101
    :goto_3
    if-ne v4, v3, :cond_5

    .line 102
    .line 103
    if-ne v5, v3, :cond_5

    .line 104
    .line 105
    if-ne v6, v3, :cond_5

    .line 106
    .line 107
    if-eq p2, v3, :cond_a

    .line 108
    .line 109
    :cond_5
    if-eq v4, v3, :cond_6

    .line 110
    .line 111
    goto :goto_4

    .line 112
    :cond_6
    move v4, v2

    .line 113
    :goto_4
    if-eq v5, v3, :cond_7

    .line 114
    .line 115
    goto :goto_5

    .line 116
    :cond_7
    move v5, v2

    .line 117
    :goto_5
    if-eq v6, v3, :cond_8

    .line 118
    .line 119
    goto :goto_6

    .line 120
    :cond_8
    move v6, v2

    .line 121
    :goto_6
    if-eq p2, v3, :cond_9

    .line 122
    .line 123
    move v2, p2

    .line 124
    :cond_9
    iput v4, v1, Landroidx/fragment/app/S;->b:I

    .line 125
    .line 126
    iput v5, v1, Landroidx/fragment/app/S;->c:I

    .line 127
    .line 128
    iput v6, v1, Landroidx/fragment/app/S;->d:I

    .line 129
    .line 130
    iput v2, v1, Landroidx/fragment/app/S;->e:I

    .line 131
    .line 132
    :cond_a
    iget p0, p0, Landroidx/navigation/fragment/FragmentNavigator;->e:I

    .line 133
    .line 134
    iget-object p1, p1, LO4/s;->f:Ljava/lang/String;

    .line 135
    .line 136
    invoke-virtual {v1, p0, v0, p1}, Landroidx/fragment/app/S;->e(ILandroidx/fragment/app/o;Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v1, v0}, Landroidx/fragment/app/a;->o(Landroidx/fragment/app/o;)Landroidx/fragment/app/a;

    .line 140
    .line 141
    .line 142
    const/4 p0, 0x1

    .line 143
    iput-boolean p0, v1, Landroidx/fragment/app/S;->p:Z

    .line 144
    .line 145
    return-object v1
.end method
