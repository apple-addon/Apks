.class public final LO4/w$a;
.super LO4/U;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LO4/w;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# instance fields
.field public final g:LO4/S;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO4/S<",
            "+",
            "LO4/G;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic h:LO4/w;


# direct methods
.method public constructor <init>(LO4/w;LO4/S;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO4/S<",
            "+",
            "LO4/G;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "navigator"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LO4/w$a;->h:LO4/w;

    .line 7
    .line 8
    invoke-direct {p0}, LO4/U;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p2, p0, LO4/w$a;->g:LO4/S;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a(LO4/G;Landroid/os/Bundle;)LO4/s;
    .locals 2

    .line 1
    iget-object p0, p0, LO4/w$a;->h:LO4/w;

    .line 2
    .line 3
    iget-object p0, p0, LO4/w;->b:LR4/m;

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, LR4/m;->a:LO4/w;

    .line 9
    .line 10
    iget-object v0, v0, LO4/w;->c:LR4/e;

    .line 11
    .line 12
    invoke-virtual {p0}, LR4/m;->h()Landroidx/lifecycle/u$b;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    iget-object p0, p0, LR4/m;->o:Landroidx/navigation/NavControllerViewModel;

    .line 17
    .line 18
    invoke-static {v0, p1, p2, v1, p0}, LO4/s$a;->a(LR4/e;LO4/G;Landroid/os/Bundle;Landroidx/lifecycle/u$b;LO4/P;)LO4/s;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public final b(LO4/s;)V
    .locals 6

    .line 1
    const-string v0, "entry"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LO4/w$a;->h:LO4/w;

    .line 7
    .line 8
    iget-object v0, v0, LO4/w;->b:LR4/m;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    iget-object v1, v0, LR4/m;->w:Ljava/util/LinkedHashMap;

    .line 14
    .line 15
    invoke-virtual {v1, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 20
    .line 21
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    invoke-super {p0, p1}, LO4/U;->b(LO4/s;)V

    .line 26
    .line 27
    .line 28
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 29
    .line 30
    invoke-interface {v1, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    iget-object v1, v0, LR4/m;->f:Lbi/l;

    .line 34
    .line 35
    invoke-virtual {v1, p1}, Lbi/l;->contains(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    const/4 v4, 0x0

    .line 40
    iget-object v5, v0, LR4/m;->i:LQj/y0;

    .line 41
    .line 42
    if-nez v3, :cond_5

    .line 43
    .line 44
    invoke-virtual {v0, p1}, LR4/m;->s(LO4/s;)V

    .line 45
    .line 46
    .line 47
    iget-object p0, p1, LO4/s;->h:LR4/c;

    .line 48
    .line 49
    iget-object p0, p0, LR4/c;->j:Landroidx/lifecycle/D;

    .line 50
    .line 51
    iget-object p0, p0, Landroidx/lifecycle/D;->d:Landroidx/lifecycle/u$b;

    .line 52
    .line 53
    sget-object v3, Landroidx/lifecycle/u$b;->CREATED:Landroidx/lifecycle/u$b;

    .line 54
    .line 55
    invoke-virtual {p0, v3}, Landroidx/lifecycle/u$b;->a(Landroidx/lifecycle/u$b;)Z

    .line 56
    .line 57
    .line 58
    move-result p0

    .line 59
    if-eqz p0, :cond_0

    .line 60
    .line 61
    sget-object p0, Landroidx/lifecycle/u$b;->DESTROYED:Landroidx/lifecycle/u$b;

    .line 62
    .line 63
    invoke-virtual {p1, p0}, LO4/s;->a(Landroidx/lifecycle/u$b;)V

    .line 64
    .line 65
    .line 66
    :cond_0
    invoke-virtual {v1}, Lbi/l;->isEmpty()Z

    .line 67
    .line 68
    .line 69
    move-result p0

    .line 70
    iget-object p1, p1, LO4/s;->f:Ljava/lang/String;

    .line 71
    .line 72
    if-eqz p0, :cond_1

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_1
    invoke-virtual {v1}, Ljava/util/AbstractList;->iterator()Ljava/util/Iterator;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    :cond_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    if-eqz v1, :cond_3

    .line 84
    .line 85
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    check-cast v1, LO4/s;

    .line 90
    .line 91
    iget-object v1, v1, LO4/s;->f:Ljava/lang/String;

    .line 92
    .line 93
    invoke-static {v1, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v1

    .line 97
    if-eqz v1, :cond_2

    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_3
    :goto_0
    if-nez v2, :cond_4

    .line 101
    .line 102
    iget-object p0, v0, LR4/m;->o:Landroidx/navigation/NavControllerViewModel;

    .line 103
    .line 104
    if-eqz p0, :cond_4

    .line 105
    .line 106
    invoke-virtual {p0, p1}, Landroidx/navigation/NavControllerViewModel;->clear(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    :cond_4
    :goto_1
    invoke-virtual {v0}, LR4/m;->t()V

    .line 110
    .line 111
    .line 112
    invoke-virtual {v0}, LR4/m;->p()Ljava/util/ArrayList;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 117
    .line 118
    .line 119
    invoke-virtual {v5, v4, p0}, LQj/y0;->j(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    return-void

    .line 123
    :cond_5
    iget-boolean p0, p0, LO4/U;->d:Z

    .line 124
    .line 125
    if-nez p0, :cond_6

    .line 126
    .line 127
    invoke-virtual {v0}, LR4/m;->t()V

    .line 128
    .line 129
    .line 130
    invoke-static {v1}, Lbi/v;->O0(Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    iget-object p1, v0, LR4/m;->g:LQj/y0;

    .line 135
    .line 136
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 137
    .line 138
    .line 139
    invoke-virtual {p1, v4, p0}, LQj/y0;->j(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    invoke-virtual {v0}, LR4/m;->p()Ljava/util/ArrayList;

    .line 143
    .line 144
    .line 145
    move-result-object p0

    .line 146
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 147
    .line 148
    .line 149
    invoke-virtual {v5, v4, p0}, LQj/y0;->j(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    :cond_6
    return-void
.end method

.method public final e(LO4/s;Z)V
    .locals 5

    .line 1
    iget-object v0, p0, LO4/w$a;->h:LO4/w;

    .line 2
    .line 3
    iget-object v0, v0, LO4/w;->b:LR4/m;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    iget-object v1, p1, LO4/s;->b:LO4/G;

    .line 9
    .line 10
    iget-object v1, v1, LO4/G;->a:Ljava/lang/String;

    .line 11
    .line 12
    iget-object v2, v0, LR4/m;->s:LO4/T;

    .line 13
    .line 14
    invoke-virtual {v2, v1}, LO4/T;->b(Ljava/lang/String;)LO4/S;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    iget-object v3, v0, LR4/m;->w:Ljava/util/LinkedHashMap;

    .line 23
    .line 24
    invoke-interface {v3, p1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    iget-object v2, p0, LO4/w$a;->g:LO4/S;

    .line 28
    .line 29
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    iget-object v1, v0, LR4/m;->v:LR4/h;

    .line 36
    .line 37
    if-eqz v1, :cond_0

    .line 38
    .line 39
    invoke-virtual {v1, p1}, LR4/h;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    invoke-super {p0, p1, p2}, LO4/U;->e(LO4/s;Z)V

    .line 43
    .line 44
    .line 45
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 46
    .line 47
    return-void

    .line 48
    :cond_0
    iget-object v1, v0, LR4/m;->f:Lbi/l;

    .line 49
    .line 50
    invoke-virtual {v1, p1}, Lbi/l;->indexOf(Ljava/lang/Object;)I

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    if-gez v2, :cond_1

    .line 55
    .line 56
    new-instance p0, Ljava/lang/StringBuilder;

    .line 57
    .line 58
    const-string p2, "Ignoring pop of "

    .line 59
    .line 60
    invoke-direct {p0, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    const-string p1, " as it was not found on the current back stack"

    .line 67
    .line 68
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    const-string p1, "message"

    .line 76
    .line 77
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    return-void

    .line 81
    :cond_1
    const/4 v3, 0x1

    .line 82
    add-int/2addr v2, v3

    .line 83
    iget v4, v1, Lbi/l;->c:I

    .line 84
    .line 85
    if-eq v2, v4, :cond_2

    .line 86
    .line 87
    invoke-virtual {v1, v2}, Lbi/l;->get(I)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    check-cast v1, LO4/s;

    .line 92
    .line 93
    iget-object v1, v1, LO4/s;->b:LO4/G;

    .line 94
    .line 95
    iget-object v1, v1, LO4/G;->b:LR4/o;

    .line 96
    .line 97
    iget v1, v1, LR4/o;->e:I

    .line 98
    .line 99
    const/4 v2, 0x0

    .line 100
    invoke-virtual {v0, v1, v3, v2}, LR4/m;->m(IZZ)Z

    .line 101
    .line 102
    .line 103
    :cond_2
    invoke-static {v0, p1}, LR4/m;->o(LR4/m;LO4/s;)V

    .line 104
    .line 105
    .line 106
    invoke-super {p0, p1, p2}, LO4/U;->e(LO4/s;Z)V

    .line 107
    .line 108
    .line 109
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 110
    .line 111
    iget-object p0, v0, LR4/m;->b:LF7/j;

    .line 112
    .line 113
    invoke-virtual {p0}, LF7/j;->invoke()Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    invoke-virtual {v0}, LR4/m;->b()Z

    .line 117
    .line 118
    .line 119
    return-void

    .line 120
    :cond_3
    iget-object p0, v0, LR4/m;->t:Ljava/util/LinkedHashMap;

    .line 121
    .line 122
    invoke-virtual {p0, v1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 127
    .line 128
    .line 129
    check-cast p0, LO4/w$a;

    .line 130
    .line 131
    invoke-virtual {p0, p1, p2}, LO4/w$a;->e(LO4/s;Z)V

    .line 132
    .line 133
    .line 134
    return-void
.end method

.method public final g(LO4/s;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, LO4/U;->g(LO4/s;)V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LO4/w$a;->h:LO4/w;

    .line 5
    .line 6
    iget-object p0, p0, LO4/w;->b:LR4/m;

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, LR4/m;->f:Lbi/l;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lbi/l;->contains(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    sget-object p0, Landroidx/lifecycle/u$b;->STARTED:Landroidx/lifecycle/u$b;

    .line 20
    .line 21
    invoke-virtual {p1, p0}, LO4/s;->a(Landroidx/lifecycle/u$b;)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 26
    .line 27
    const-string p1, "Cannot transition entry that is not in the back stack"

    .line 28
    .line 29
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw p0
.end method

.method public final h(LO4/s;)V
    .locals 3

    .line 1
    const-string v0, "backStackEntry"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LO4/w$a;->h:LO4/w;

    .line 7
    .line 8
    iget-object v0, v0, LO4/w;->b:LR4/m;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    iget-object v1, p1, LO4/s;->b:LO4/G;

    .line 14
    .line 15
    iget-object v1, v1, LO4/G;->a:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v2, v0, LR4/m;->s:LO4/T;

    .line 18
    .line 19
    invoke-virtual {v2, v1}, LO4/T;->b(Ljava/lang/String;)LO4/S;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    iget-object v2, p0, LO4/w$a;->g:LO4/S;

    .line 24
    .line 25
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_1

    .line 30
    .line 31
    iget-object v0, v0, LR4/m;->u:Loi/l;

    .line 32
    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    invoke-interface {v0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    invoke-super {p0, p1}, LO4/U;->h(LO4/s;)V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :cond_0
    new-instance p0, Ljava/lang/StringBuilder;

    .line 43
    .line 44
    const-string v0, "Ignoring add of destination "

    .line 45
    .line 46
    invoke-direct {p0, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    iget-object p1, p1, LO4/s;->b:LO4/G;

    .line 50
    .line 51
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string p1, " outside of the call to navigate(). "

    .line 55
    .line 56
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    const-string p1, "message"

    .line 64
    .line 65
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :cond_1
    iget-object p0, v0, LR4/m;->t:Ljava/util/LinkedHashMap;

    .line 70
    .line 71
    invoke-virtual {p0, v1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    if-eqz p0, :cond_2

    .line 76
    .line 77
    check-cast p0, LO4/w$a;

    .line 78
    .line 79
    invoke-virtual {p0, p1}, LO4/w$a;->h(LO4/s;)V

    .line 80
    .line 81
    .line 82
    return-void

    .line 83
    :cond_2
    new-instance p0, Ljava/lang/StringBuilder;

    .line 84
    .line 85
    const-string v0, "NavigatorBackStack for "

    .line 86
    .line 87
    invoke-direct {p0, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    iget-object p1, p1, LO4/s;->b:LO4/G;

    .line 91
    .line 92
    iget-object p1, p1, LO4/G;->a:Ljava/lang/String;

    .line 93
    .line 94
    const-string v0, " should already be created"

    .line 95
    .line 96
    invoke-static {p0, p1, v0}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 101
    .line 102
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    throw p1
.end method

.method public final j(LO4/s;)V
    .locals 1

    .line 1
    const-string v0, "backStackEntry"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, LO4/U;->h(LO4/s;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
