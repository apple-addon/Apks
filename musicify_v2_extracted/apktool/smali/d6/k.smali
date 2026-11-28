.class public final Ld6/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ld6/i$a;


# instance fields
.field public final a:Li6/g;

.field public final b:Ljava/util/ArrayList;

.field public final c:I

.field public final d:Li6/g;

.field public final e:Lj6/g;

.field public final f:LX5/c;

.field public final g:Z


# direct methods
.method public constructor <init>(Li6/g;Ljava/util/ArrayList;ILi6/g;Lj6/g;LX5/c;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ld6/k;->a:Li6/g;

    .line 5
    .line 6
    iput-object p2, p0, Ld6/k;->b:Ljava/util/ArrayList;

    .line 7
    .line 8
    iput p3, p0, Ld6/k;->c:I

    .line 9
    .line 10
    iput-object p4, p0, Ld6/k;->d:Li6/g;

    .line 11
    .line 12
    iput-object p5, p0, Ld6/k;->e:Lj6/g;

    .line 13
    .line 14
    iput-object p6, p0, Ld6/k;->f:LX5/c;

    .line 15
    .line 16
    iput-boolean p7, p0, Ld6/k;->g:Z

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final a(Li6/g;Ld6/i;)V
    .locals 3

    .line 1
    iget-object v0, p1, Li6/g;->a:Landroid/content/Context;

    .line 2
    .line 3
    iget-object p0, p0, Ld6/k;->a:Li6/g;

    .line 4
    .line 5
    iget-object v1, p0, Li6/g;->a:Landroid/content/Context;

    .line 6
    .line 7
    const-string v2, "Interceptor \'"

    .line 8
    .line 9
    if-ne v0, v1, :cond_4

    .line 10
    .line 11
    sget-object v0, Li6/i;->a:Li6/i;

    .line 12
    .line 13
    iget-object v1, p1, Li6/g;->b:Ljava/lang/Object;

    .line 14
    .line 15
    if-eq v1, v0, :cond_3

    .line 16
    .line 17
    iget-object v0, p0, Li6/g;->c:Lk6/a;

    .line 18
    .line 19
    iget-object v1, p1, Li6/g;->c:Lk6/a;

    .line 20
    .line 21
    if-ne v1, v0, :cond_2

    .line 22
    .line 23
    iget-object v0, p0, Li6/g;->v:Landroidx/lifecycle/u;

    .line 24
    .line 25
    iget-object v1, p1, Li6/g;->v:Landroidx/lifecycle/u;

    .line 26
    .line 27
    if-ne v1, v0, :cond_1

    .line 28
    .line 29
    iget-object p0, p0, Li6/g;->w:Lj6/h;

    .line 30
    .line 31
    iget-object p1, p1, Li6/g;->w:Lj6/h;

    .line 32
    .line 33
    if-ne p1, p0, :cond_0

    .line 34
    .line 35
    return-void

    .line 36
    :cond_0
    new-instance p0, Ljava/lang/StringBuilder;

    .line 37
    .line 38
    invoke-direct {p0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    const-string p1, "\' cannot modify the request\'s size resolver. Use `Interceptor.Chain.withSize` instead."

    .line 45
    .line 46
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 54
    .line 55
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    throw p1

    .line 63
    :cond_1
    new-instance p0, Ljava/lang/StringBuilder;

    .line 64
    .line 65
    invoke-direct {p0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    const-string p1, "\' cannot modify the request\'s lifecycle."

    .line 72
    .line 73
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 81
    .line 82
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    throw p1

    .line 90
    :cond_2
    new-instance p0, Ljava/lang/StringBuilder;

    .line 91
    .line 92
    invoke-direct {p0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    const-string p1, "\' cannot modify the request\'s target."

    .line 99
    .line 100
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 108
    .line 109
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object p0

    .line 113
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    throw p1

    .line 117
    :cond_3
    new-instance p0, Ljava/lang/StringBuilder;

    .line 118
    .line 119
    invoke-direct {p0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    const-string p1, "\' cannot set the request\'s data to null."

    .line 126
    .line 127
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    .line 130
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 135
    .line 136
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    throw p1

    .line 144
    :cond_4
    new-instance p0, Ljava/lang/StringBuilder;

    .line 145
    .line 146
    invoke-direct {p0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    const-string p1, "\' cannot modify the request\'s context."

    .line 153
    .line 154
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object p0

    .line 161
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 162
    .line 163
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object p0

    .line 167
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    throw p1
.end method

.method public final b(Li6/g;Lgi/c;)Ljava/lang/Object;
    .locals 12

    .line 1
    instance-of v0, p2, Ld6/j;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Ld6/j;

    .line 7
    .line 8
    iget v1, v0, Ld6/j;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Ld6/j;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Ld6/j;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Ld6/j;-><init>(Ld6/k;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Ld6/j;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Ld6/j;->e:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, Ld6/j;->b:Ld6/i;

    .line 37
    .line 38
    iget-object p1, v0, Ld6/j;->a:Ld6/k;

    .line 39
    .line 40
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    move-object v2, p0

    .line 44
    move-object p0, p1

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 47
    .line 48
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 49
    .line 50
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p0

    .line 54
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    iget-object v6, p0, Ld6/k;->b:Ljava/util/ArrayList;

    .line 58
    .line 59
    iget p2, p0, Ld6/k;->c:I

    .line 60
    .line 61
    if-lez p2, :cond_3

    .line 62
    .line 63
    add-int/lit8 v2, p2, -0x1

    .line 64
    .line 65
    invoke-virtual {v6, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    check-cast v2, Ld6/i;

    .line 70
    .line 71
    invoke-virtual {p0, p1, v2}, Ld6/k;->a(Li6/g;Ld6/i;)V

    .line 72
    .line 73
    .line 74
    :cond_3
    invoke-virtual {v6, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    check-cast v2, Ld6/i;

    .line 79
    .line 80
    add-int/lit8 v7, p2, 0x1

    .line 81
    .line 82
    new-instance v4, Ld6/k;

    .line 83
    .line 84
    iget-object v5, p0, Ld6/k;->a:Li6/g;

    .line 85
    .line 86
    iget-object v10, p0, Ld6/k;->f:LX5/c;

    .line 87
    .line 88
    iget-object v9, p0, Ld6/k;->e:Lj6/g;

    .line 89
    .line 90
    iget-boolean v11, p0, Ld6/k;->g:Z

    .line 91
    .line 92
    move-object v8, p1

    .line 93
    invoke-direct/range {v4 .. v11}, Ld6/k;-><init>(Li6/g;Ljava/util/ArrayList;ILi6/g;Lj6/g;LX5/c;Z)V

    .line 94
    .line 95
    .line 96
    iput-object p0, v0, Ld6/j;->a:Ld6/k;

    .line 97
    .line 98
    iput-object v2, v0, Ld6/j;->b:Ld6/i;

    .line 99
    .line 100
    iput v3, v0, Ld6/j;->e:I

    .line 101
    .line 102
    invoke-interface {v2, v4, v0}, Ld6/i;->a(Ld6/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object p2

    .line 106
    if-ne p2, v1, :cond_4

    .line 107
    .line 108
    return-object v1

    .line 109
    :cond_4
    :goto_1
    check-cast p2, Li6/h;

    .line 110
    .line 111
    invoke-virtual {p2}, Li6/h;->b()Li6/g;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    invoke-virtual {p0, p1, v2}, Ld6/k;->a(Li6/g;Ld6/i;)V

    .line 116
    .line 117
    .line 118
    return-object p2
.end method

.method public final getRequest()Li6/g;
    .locals 0

    .line 1
    iget-object p0, p0, Ld6/k;->d:Li6/g;

    .line 2
    .line 3
    return-object p0
.end method
