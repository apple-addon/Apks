.class public final synthetic Lcb/f0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Loi/l;

.field public final synthetic b:LM0/q;

.field public final synthetic c:Ldb/b;

.field public final synthetic d:Ljava/util/List;

.field public final synthetic e:Lz0/t0;

.field public final synthetic f:Lz0/t0;

.field public final synthetic g:Lz0/t0;

.field public final synthetic h:Lz0/t0;


# direct methods
.method public synthetic constructor <init>(Loi/l;LM0/q;Ldb/b;Ljava/util/List;Lz0/t0;Lz0/t0;Lz0/t0;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcb/f0;->a:Loi/l;

    .line 5
    .line 6
    iput-object p2, p0, Lcb/f0;->b:LM0/q;

    .line 7
    .line 8
    iput-object p3, p0, Lcb/f0;->c:Ldb/b;

    .line 9
    .line 10
    iput-object p4, p0, Lcb/f0;->d:Ljava/util/List;

    .line 11
    .line 12
    iput-object p5, p0, Lcb/f0;->e:Lz0/t0;

    .line 13
    .line 14
    iput-object p6, p0, Lcb/f0;->f:Lz0/t0;

    .line 15
    .line 16
    iput-object p7, p0, Lcb/f0;->g:Lz0/t0;

    .line 17
    .line 18
    iput-object p8, p0, Lcb/f0;->h:Lz0/t0;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 15

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcb/f0;->b:LM0/q;

    .line 7
    .line 8
    invoke-virtual {v1}, LM0/q;->listIterator()Ljava/util/ListIterator;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    :cond_0
    :goto_0
    move-object v2, v1

    .line 13
    check-cast v2, LM0/u;

    .line 14
    .line 15
    invoke-virtual {v2}, LM0/u;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    if-eqz v3, :cond_1

    .line 20
    .line 21
    invoke-virtual {v2}, LM0/u;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    move-object v3, v2

    .line 26
    check-cast v3, Ldb/a;

    .line 27
    .line 28
    iget-boolean v3, v3, Ldb/a;->e:Z

    .line 29
    .line 30
    if-eqz v3, :cond_0

    .line 31
    .line 32
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    new-instance v8, Ljava/util/ArrayList;

    .line 37
    .line 38
    const/16 v1, 0xa

    .line 39
    .line 40
    invoke-static {v0, v1}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    invoke-direct {v8, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    if-eqz v1, :cond_2

    .line 56
    .line 57
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    check-cast v1, Ldb/a;

    .line 62
    .line 63
    iget-object v1, v1, Ldb/a;->a:Ljava/lang/String;

    .line 64
    .line 65
    invoke-virtual {v8, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_2
    new-instance v4, Ldb/c;

    .line 70
    .line 71
    iget-object v0, p0, Lcb/f0;->e:Lz0/t0;

    .line 72
    .line 73
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    check-cast v0, Ljava/lang/String;

    .line 78
    .line 79
    invoke-static {v0}, LGj/A;->k0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v5

    .line 87
    iget-object v0, p0, Lcb/f0;->f:Lz0/t0;

    .line 88
    .line 89
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    check-cast v0, Ljava/lang/String;

    .line 94
    .line 95
    invoke-static {v0}, LGj/A;->k0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v6

    .line 103
    iget-object v0, p0, Lcb/f0;->g:Lz0/t0;

    .line 104
    .line 105
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    check-cast v1, Ljava/lang/Boolean;

    .line 110
    .line 111
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 112
    .line 113
    .line 114
    move-result v7

    .line 115
    iget-object v1, p0, Lcb/f0;->h:Lz0/t0;

    .line 116
    .line 117
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    check-cast v2, Ljava/lang/Boolean;

    .line 122
    .line 123
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 124
    .line 125
    .line 126
    move-result v9

    .line 127
    iget-object v2, p0, Lcb/f0;->c:Ldb/b;

    .line 128
    .line 129
    iget-object v10, v2, Ldb/b;->a:Ljava/lang/String;

    .line 130
    .line 131
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    check-cast v0, Ljava/lang/Boolean;

    .line 136
    .line 137
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 138
    .line 139
    .line 140
    move-result v0

    .line 141
    iget-boolean v3, v2, Ldb/b;->d:Z

    .line 142
    .line 143
    const/4 v11, 0x0

    .line 144
    const/4 v12, 0x1

    .line 145
    if-eq v0, v3, :cond_3

    .line 146
    .line 147
    move v0, v12

    .line 148
    goto :goto_2

    .line 149
    :cond_3
    move v0, v12

    .line 150
    move v12, v11

    .line 151
    :goto_2
    iget-object v3, p0, Lcb/f0;->d:Ljava/util/List;

    .line 152
    .line 153
    invoke-virtual {v8, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    move-result v3

    .line 157
    xor-int/lit8 v13, v3, 0x1

    .line 158
    .line 159
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v1

    .line 163
    check-cast v1, Ljava/lang/Boolean;

    .line 164
    .line 165
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 166
    .line 167
    .line 168
    move-result v1

    .line 169
    iget-boolean v3, v2, Ldb/b;->f:Z

    .line 170
    .line 171
    if-eq v1, v3, :cond_4

    .line 172
    .line 173
    move v14, v0

    .line 174
    goto :goto_3

    .line 175
    :cond_4
    move v14, v11

    .line 176
    :goto_3
    iget-object v11, v2, Ldb/b;->b:Ljava/lang/String;

    .line 177
    .line 178
    invoke-direct/range {v4 .. v14}, Ldb/c;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;ZLjava/lang/String;Ljava/lang/String;ZZZ)V

    .line 179
    .line 180
    .line 181
    iget-object p0, p0, Lcb/f0;->a:Loi/l;

    .line 182
    .line 183
    invoke-interface {p0, v4}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 187
    .line 188
    return-object p0
.end method
