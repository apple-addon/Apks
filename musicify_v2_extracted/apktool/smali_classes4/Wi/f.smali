.class public abstract LWi/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lqj/g;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LWi/f$a;,
        LWi/f$b;,
        LWi/f$c;,
        LWi/f$d;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<A:",
        "Ljava/lang/Object;",
        "S:",
        "LWi/f$a<",
        "+TA;>;>",
        "Ljava/lang/Object;",
        "Lqj/g<",
        "TA;>;"
    }
.end annotation


# instance fields
.field public final a:LJi/g;


# direct methods
.method public constructor <init>(LJi/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LWi/f;->a:LJi/g;

    .line 5
    .line 6
    return-void
.end method

.method public static synthetic m(LWi/f;Lqj/H;LWi/x;Ljava/lang/Boolean;ZI)Ljava/util/List;
    .locals 9

    .line 1
    and-int/lit8 v0, p5, 0x4

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    move v5, v1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x1

    .line 9
    move v5, v0

    .line 10
    :goto_0
    and-int/lit8 v0, p5, 0x10

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    const/4 p3, 0x0

    .line 15
    :cond_1
    move-object v7, p3

    .line 16
    and-int/lit8 p3, p5, 0x20

    .line 17
    .line 18
    if-eqz p3, :cond_2

    .line 19
    .line 20
    move v8, v1

    .line 21
    goto :goto_1

    .line 22
    :cond_2
    move v8, p4

    .line 23
    :goto_1
    const/4 v6, 0x0

    .line 24
    move-object v2, p0

    .line 25
    move-object v3, p1

    .line 26
    move-object v4, p2

    .line 27
    invoke-virtual/range {v2 .. v8}, LWi/f;->l(Lqj/H;LWi/x;ZZLjava/lang/Boolean;Z)Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    return-object p0
.end method

.method public static n(Lej/h$d;Laj/c;Laj/g;Lqj/c;Z)LWi/x;
    .locals 8

    .line 1
    const-string v0, "proto"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "nameResolver"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "kind"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    instance-of v0, p0, LYi/c;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    sget-object p3, Lcj/h;->a:Lej/f;

    .line 22
    .line 23
    check-cast p0, LYi/c;

    .line 24
    .line 25
    invoke-static {p0, p1, p2}, Lcj/h;->a(LYi/c;Laj/c;Laj/g;)Lcj/d$b;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    if-nez p0, :cond_0

    .line 30
    .line 31
    goto/16 :goto_0

    .line 32
    .line 33
    :cond_0
    invoke-static {p0}, LWi/x$a;->a(Lcj/d;)LWi/x;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    return-object p0

    .line 38
    :cond_1
    instance-of v0, p0, LYi/h;

    .line 39
    .line 40
    if-eqz v0, :cond_3

    .line 41
    .line 42
    sget-object p3, Lcj/h;->a:Lej/f;

    .line 43
    .line 44
    check-cast p0, LYi/h;

    .line 45
    .line 46
    invoke-static {p0, p1, p2}, Lcj/h;->c(LYi/h;Laj/c;Laj/g;)Lcj/d$b;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    if-nez p0, :cond_2

    .line 51
    .line 52
    goto/16 :goto_0

    .line 53
    .line 54
    :cond_2
    invoke-static {p0}, LWi/x$a;->a(Lcj/d;)LWi/x;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    return-object p0

    .line 59
    :cond_3
    instance-of v0, p0, LYi/m;

    .line 60
    .line 61
    if-eqz v0, :cond_9

    .line 62
    .line 63
    sget-object v0, Lbj/a;->d:Lej/h$f;

    .line 64
    .line 65
    const-string v2, "propertySignature"

    .line 66
    .line 67
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    invoke-static {p0, v0}, Laj/e;->a(Lej/h$d;Lej/h$f;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    check-cast v0, Lbj/a$c;

    .line 75
    .line 76
    if-nez v0, :cond_4

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_4
    sget-object v2, LWi/f$d;->a:[I

    .line 80
    .line 81
    invoke-virtual {p3}, Ljava/lang/Enum;->ordinal()I

    .line 82
    .line 83
    .line 84
    move-result p3

    .line 85
    aget p3, v2, p3

    .line 86
    .line 87
    const/4 v2, 0x1

    .line 88
    if-eq p3, v2, :cond_8

    .line 89
    .line 90
    const/4 v2, 0x2

    .line 91
    if-eq p3, v2, :cond_6

    .line 92
    .line 93
    const/4 v0, 0x3

    .line 94
    if-eq p3, v0, :cond_5

    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_5
    move-object v2, p0

    .line 98
    check-cast v2, LYi/m;

    .line 99
    .line 100
    const/4 v5, 0x1

    .line 101
    const/4 v6, 0x1

    .line 102
    move-object v3, p1

    .line 103
    move-object v4, p2

    .line 104
    move v7, p4

    .line 105
    invoke-static/range {v2 .. v7}, LWi/h;->a(LYi/m;Laj/c;Laj/g;ZZZ)LWi/x;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    return-object p0

    .line 110
    :cond_6
    move-object v3, p1

    .line 111
    iget p0, v0, Lbj/a$c;->b:I

    .line 112
    .line 113
    const/16 p1, 0x8

    .line 114
    .line 115
    and-int/2addr p0, p1

    .line 116
    if-ne p0, p1, :cond_7

    .line 117
    .line 118
    iget-object p0, v0, Lbj/a$c;->f:Lbj/a$b;

    .line 119
    .line 120
    const-string p1, "getSetter(...)"

    .line 121
    .line 122
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    iget p1, p0, Lbj/a$b;->c:I

    .line 126
    .line 127
    invoke-interface {v3, p1}, Laj/c;->c(I)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    iget p0, p0, Lbj/a$b;->d:I

    .line 132
    .line 133
    invoke-interface {v3, p0}, Laj/c;->c(I)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    new-instance p2, LWi/x;

    .line 138
    .line 139
    invoke-virtual {p1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object p0

    .line 143
    invoke-direct {p2, p0}, LWi/x;-><init>(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    return-object p2

    .line 147
    :cond_7
    return-object v1

    .line 148
    :cond_8
    move-object v3, p1

    .line 149
    iget p0, v0, Lbj/a$c;->b:I

    .line 150
    .line 151
    const/4 p1, 0x4

    .line 152
    and-int/2addr p0, p1

    .line 153
    if-ne p0, p1, :cond_9

    .line 154
    .line 155
    iget-object p0, v0, Lbj/a$c;->e:Lbj/a$b;

    .line 156
    .line 157
    const-string p1, "getGetter(...)"

    .line 158
    .line 159
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    iget p1, p0, Lbj/a$b;->c:I

    .line 163
    .line 164
    invoke-interface {v3, p1}, Laj/c;->c(I)Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object p1

    .line 168
    iget p0, p0, Lbj/a$b;->d:I

    .line 169
    .line 170
    invoke-interface {v3, p0}, Laj/c;->c(I)Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object p0

    .line 174
    new-instance p2, LWi/x;

    .line 175
    .line 176
    invoke-virtual {p1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object p0

    .line 180
    invoke-direct {p2, p0}, LWi/x;-><init>(Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    return-object p2

    .line 184
    :cond_9
    :goto_0
    return-object v1
.end method


# virtual methods
.method public final a(Lqj/H$a;)Ljava/util/ArrayList;
    .locals 3

    .line 1
    const-string v0, "container"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p1, Lqj/H;->c:LEi/b0;

    .line 7
    .line 8
    instance-of v1, v0, LWi/w;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    check-cast v0, LWi/w;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move-object v0, v2

    .line 17
    :goto_0
    if-eqz v0, :cond_1

    .line 18
    .line 19
    iget-object v2, v0, LWi/w;->b:LWi/u;

    .line 20
    .line 21
    :cond_1
    if-eqz v2, :cond_2

    .line 22
    .line 23
    new-instance p1, Ljava/util/ArrayList;

    .line 24
    .line 25
    const/4 v0, 0x1

    .line 26
    invoke-direct {p1, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 27
    .line 28
    .line 29
    new-instance v0, LWi/g;

    .line 30
    .line 31
    invoke-direct {v0, p0, p1}, LWi/g;-><init>(LWi/f;Ljava/util/ArrayList;)V

    .line 32
    .line 33
    .line 34
    invoke-interface {v2, v0}, LWi/u;->a(LWi/u$c;)V

    .line 35
    .line 36
    .line 37
    return-object p1

    .line 38
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 39
    .line 40
    new-instance v0, Ljava/lang/StringBuilder;

    .line 41
    .line 42
    const-string v1, "Class for loading annotations is not found: "

    .line 43
    .line 44
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    iget-object p1, p1, Lqj/H$a;->f:Ldj/b;

    .line 48
    .line 49
    invoke-virtual {p1}, Ldj/b;->a()Ldj/c;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    throw p0
.end method

.method public final b(Lqj/H;LYi/m;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqj/H;",
            "LYi/m;",
            ")",
            "Ljava/util/List<",
            "TA;>;"
        }
    .end annotation

    .line 1
    const-string v0, "proto"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LWi/f$c;->BACKING_FIELD:LWi/f$c;

    .line 7
    .line 8
    invoke-virtual {p0, p1, p2, v0}, LWi/f;->r(Lqj/H;LYi/m;LWi/f$c;)Ljava/util/List;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public final c(Lqj/H;LYi/m;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqj/H;",
            "LYi/m;",
            ")",
            "Ljava/util/List<",
            "TA;>;"
        }
    .end annotation

    .line 1
    const-string v0, "proto"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LWi/f$c;->DELEGATE_FIELD:LWi/f$c;

    .line 7
    .line 8
    invoke-virtual {p0, p1, p2, v0}, LWi/f;->r(Lqj/H;LYi/m;LWi/f$c;)Ljava/util/List;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public final d(Lqj/H;Lej/h$d;Lqj/c;)Ljava/util/List;
    .locals 9

    .line 1
    const-string v0, "proto"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "kind"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, Lqj/c;->PROPERTY:Lqj/c;

    .line 12
    .line 13
    if-ne p3, v0, :cond_0

    .line 14
    .line 15
    check-cast p2, LYi/m;

    .line 16
    .line 17
    sget-object p3, LWi/f$c;->PROPERTY:LWi/f$c;

    .line 18
    .line 19
    invoke-virtual {p0, p1, p2, p3}, LWi/f;->r(Lqj/H;LYi/m;LWi/f$c;)Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0

    .line 24
    :cond_0
    iget-object v0, p1, Lqj/H;->b:Laj/g;

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    iget-object v2, p1, Lqj/H;->a:Laj/c;

    .line 28
    .line 29
    invoke-static {p2, v2, v0, p3, v1}, LWi/f;->n(Lej/h$d;Laj/c;Laj/g;Lqj/c;Z)LWi/x;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    if-nez v5, :cond_1

    .line 34
    .line 35
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 36
    .line 37
    return-object p0

    .line 38
    :cond_1
    const/4 v6, 0x0

    .line 39
    const/4 v7, 0x0

    .line 40
    const/16 v8, 0x3c

    .line 41
    .line 42
    move-object v3, p0

    .line 43
    move-object v4, p1

    .line 44
    invoke-static/range {v3 .. v8}, LWi/f;->m(LWi/f;Lqj/H;LWi/x;Ljava/lang/Boolean;ZI)Ljava/util/List;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    return-object p0
.end method

.method public final f(LYi/p;Laj/c;)Ljava/util/ArrayList;
    .locals 3

    .line 1
    const-string v0, "proto"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "nameResolver"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, Lbj/a;->f:Lej/h$f;

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Lej/h$d;->f(Lej/h$f;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const-string v0, "getExtension(...)"

    .line 18
    .line 19
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    check-cast p1, Ljava/lang/Iterable;

    .line 23
    .line 24
    new-instance v0, Ljava/util/ArrayList;

    .line 25
    .line 26
    const/16 v1, 0xa

    .line 27
    .line 28
    invoke-static {p1, v1}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 33
    .line 34
    .line 35
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-eqz v1, :cond_0

    .line 44
    .line 45
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    check-cast v1, LYi/a;

    .line 50
    .line 51
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    move-object v2, p0

    .line 55
    check-cast v2, LWi/j;

    .line 56
    .line 57
    iget-object v2, v2, LWi/j;->e:Lqj/f;

    .line 58
    .line 59
    invoke-virtual {v2, v1, p2}, Lqj/f;->a(LYi/a;Laj/c;)LFi/c;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_0
    return-object v0
.end method

.method public final h(Lqj/H;Lej/h$d;Lqj/c;)Ljava/util/List;
    .locals 6

    .line 1
    const-string v0, "proto"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "kind"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p1, Lqj/H;->b:Laj/g;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    iget-object v2, p1, Lqj/H;->a:Laj/c;

    .line 15
    .line 16
    invoke-static {p2, v2, v0, p3, v1}, LWi/f;->n(Lej/h$d;Laj/c;Laj/g;Lqj/c;Z)LWi/x;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    if-eqz p2, :cond_0

    .line 21
    .line 22
    new-instance v2, LWi/x;

    .line 23
    .line 24
    new-instance p3, Ljava/lang/StringBuilder;

    .line 25
    .line 26
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 27
    .line 28
    .line 29
    iget-object p2, p2, LWi/x;->a:Ljava/lang/String;

    .line 30
    .line 31
    const-string v0, "@0"

    .line 32
    .line 33
    invoke-static {p3, p2, v0}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    invoke-direct {v2, p2}, LWi/x;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    const/4 v3, 0x0

    .line 41
    const/4 v4, 0x0

    .line 42
    const/16 v5, 0x3c

    .line 43
    .line 44
    move-object v0, p0

    .line 45
    move-object v1, p1

    .line 46
    invoke-static/range {v0 .. v5}, LWi/f;->m(LWi/f;Lqj/H;LWi/x;Ljava/lang/Boolean;ZI)Ljava/util/List;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0

    .line 51
    :cond_0
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 52
    .line 53
    return-object p0
.end method

.method public final i(Lqj/H;LYi/f;)Ljava/util/List;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqj/H;",
            "LYi/f;",
            ")",
            "Ljava/util/List<",
            "TA;>;"
        }
    .end annotation

    .line 1
    const-string v0, "container"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget p2, p2, LYi/f;->d:I

    .line 7
    .line 8
    iget-object v0, p1, Lqj/H;->a:Laj/c;

    .line 9
    .line 10
    invoke-interface {v0, p2}, Laj/c;->c(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    move-object v0, p1

    .line 15
    check-cast v0, Lqj/H$a;

    .line 16
    .line 17
    iget-object v0, v0, Lqj/H$a;->f:Ldj/b;

    .line 18
    .line 19
    invoke-virtual {v0}, Ldj/b;->b()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-static {v0}, Lcj/b;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const-string v1, "desc"

    .line 28
    .line 29
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    new-instance v4, LWi/x;

    .line 33
    .line 34
    new-instance v1, Ljava/lang/StringBuilder;

    .line 35
    .line 36
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    const/16 p2, 0x23

    .line 43
    .line 44
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    invoke-direct {v4, p2}, LWi/x;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    const/4 v5, 0x0

    .line 58
    const/4 v6, 0x0

    .line 59
    const/16 v7, 0x3c

    .line 60
    .line 61
    move-object v2, p0

    .line 62
    move-object v3, p1

    .line 63
    invoke-static/range {v2 .. v7}, LWi/f;->m(LWi/f;Lqj/H;LWi/x;Ljava/lang/Boolean;ZI)Ljava/util/List;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    return-object p0
.end method

.method public final j(Lqj/H;Lej/h$d;Lqj/c;ILYi/t;)Ljava/util/List;
    .locals 7

    .line 1
    const-string p5, "callableProto"

    .line 2
    .line 3
    invoke-static {p2, p5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p5, "kind"

    .line 7
    .line 8
    invoke-static {p3, p5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p5, p1, Lqj/H;->b:Laj/g;

    .line 12
    .line 13
    iget-object v0, p1, Lqj/H;->a:Laj/c;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-static {p2, v0, p5, p3, v1}, LWi/f;->n(Lej/h$d;Laj/c;Laj/g;Lqj/c;Z)LWi/x;

    .line 17
    .line 18
    .line 19
    move-result-object p3

    .line 20
    if-eqz p3, :cond_7

    .line 21
    .line 22
    instance-of p5, p2, LYi/h;

    .line 23
    .line 24
    const/16 v0, 0x40

    .line 25
    .line 26
    const/16 v2, 0x20

    .line 27
    .line 28
    const/4 v3, 0x1

    .line 29
    if-eqz p5, :cond_1

    .line 30
    .line 31
    check-cast p2, LYi/h;

    .line 32
    .line 33
    iget p2, p2, LYi/h;->c:I

    .line 34
    .line 35
    and-int/lit8 p5, p2, 0x20

    .line 36
    .line 37
    if-ne p5, v2, :cond_0

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    and-int/2addr p2, v0

    .line 41
    if-ne p2, v0, :cond_5

    .line 42
    .line 43
    :goto_0
    move v1, v3

    .line 44
    goto :goto_2

    .line 45
    :cond_1
    instance-of p5, p2, LYi/m;

    .line 46
    .line 47
    if-eqz p5, :cond_3

    .line 48
    .line 49
    check-cast p2, LYi/m;

    .line 50
    .line 51
    iget p2, p2, LYi/m;->c:I

    .line 52
    .line 53
    and-int/lit8 p5, p2, 0x20

    .line 54
    .line 55
    if-ne p5, v2, :cond_2

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_2
    and-int/2addr p2, v0

    .line 59
    if-ne p2, v0, :cond_5

    .line 60
    .line 61
    :goto_1
    goto :goto_0

    .line 62
    :cond_3
    instance-of p5, p2, LYi/c;

    .line 63
    .line 64
    if-eqz p5, :cond_6

    .line 65
    .line 66
    move-object p2, p1

    .line 67
    check-cast p2, Lqj/H$a;

    .line 68
    .line 69
    sget-object p5, LYi/b$c;->ENUM_CLASS:LYi/b$c;

    .line 70
    .line 71
    iget-object v2, p2, Lqj/H$a;->g:LYi/b$c;

    .line 72
    .line 73
    if-ne v2, p5, :cond_4

    .line 74
    .line 75
    const/4 v1, 0x2

    .line 76
    goto :goto_2

    .line 77
    :cond_4
    iget-boolean p2, p2, Lqj/H$a;->h:Z

    .line 78
    .line 79
    if-eqz p2, :cond_5

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_5
    :goto_2
    add-int/2addr p4, v1

    .line 83
    new-instance v3, LWi/x;

    .line 84
    .line 85
    new-instance p2, Ljava/lang/StringBuilder;

    .line 86
    .line 87
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 88
    .line 89
    .line 90
    iget-object p3, p3, LWi/x;->a:Ljava/lang/String;

    .line 91
    .line 92
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {p2, p4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object p2

    .line 105
    invoke-direct {v3, p2}, LWi/x;-><init>(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    const/4 v4, 0x0

    .line 109
    const/4 v5, 0x0

    .line 110
    const/16 v6, 0x3c

    .line 111
    .line 112
    move-object v1, p0

    .line 113
    move-object v2, p1

    .line 114
    invoke-static/range {v1 .. v6}, LWi/f;->m(LWi/f;Lqj/H;LWi/x;Ljava/lang/Boolean;ZI)Ljava/util/List;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    return-object p0

    .line 119
    :cond_6
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 120
    .line 121
    new-instance p1, Ljava/lang/StringBuilder;

    .line 122
    .line 123
    const-string p3, "Unsupported message: "

    .line 124
    .line 125
    invoke-direct {p1, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 129
    .line 130
    .line 131
    move-result-object p2

    .line 132
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    throw p0

    .line 143
    :cond_7
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 144
    .line 145
    return-object p0
.end method

.method public final k(LYi/r;Laj/c;)Ljava/util/ArrayList;
    .locals 3

    .line 1
    const-string v0, "proto"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "nameResolver"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, Lbj/a;->h:Lej/h$f;

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Lej/h$d;->f(Lej/h$f;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const-string v0, "getExtension(...)"

    .line 18
    .line 19
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    check-cast p1, Ljava/lang/Iterable;

    .line 23
    .line 24
    new-instance v0, Ljava/util/ArrayList;

    .line 25
    .line 26
    const/16 v1, 0xa

    .line 27
    .line 28
    invoke-static {p1, v1}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 33
    .line 34
    .line 35
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-eqz v1, :cond_0

    .line 44
    .line 45
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    check-cast v1, LYi/a;

    .line 50
    .line 51
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    move-object v2, p0

    .line 55
    check-cast v2, LWi/j;

    .line 56
    .line 57
    iget-object v2, v2, LWi/j;->e:Lqj/f;

    .line 58
    .line 59
    invoke-virtual {v2, v1, p2}, Lqj/f;->a(LYi/a;Laj/c;)LFi/c;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_0
    return-object v0
.end method

.method public final l(Lqj/H;LWi/x;ZZLjava/lang/Boolean;Z)Ljava/util/List;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqj/H;",
            "LWi/x;",
            "ZZ",
            "Ljava/lang/Boolean;",
            "Z)",
            "Ljava/util/List<",
            "TA;>;"
        }
    .end annotation

    .line 1
    move-object v0, p0

    .line 2
    check-cast v0, LWi/j;

    .line 3
    .line 4
    iget-object v7, v0, LWi/j;->f:Lcj/e;

    .line 5
    .line 6
    iget-object v6, p0, LWi/f;->a:LJi/g;

    .line 7
    .line 8
    move-object v1, p1

    .line 9
    move v2, p3

    .line 10
    move v3, p4

    .line 11
    move-object v4, p5

    .line 12
    move v5, p6

    .line 13
    invoke-static/range {v1 .. v7}, LWi/f$b;->a(Lqj/H;ZZLjava/lang/Boolean;ZLJi/g;Lcj/e;)LWi/u;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    if-nez p1, :cond_2

    .line 18
    .line 19
    instance-of p1, v1, Lqj/H$a;

    .line 20
    .line 21
    const/4 p3, 0x0

    .line 22
    if-eqz p1, :cond_1

    .line 23
    .line 24
    move-object p1, v1

    .line 25
    check-cast p1, Lqj/H$a;

    .line 26
    .line 27
    iget-object p1, p1, Lqj/H;->c:LEi/b0;

    .line 28
    .line 29
    instance-of p4, p1, LWi/w;

    .line 30
    .line 31
    if-eqz p4, :cond_0

    .line 32
    .line 33
    check-cast p1, LWi/w;

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    move-object p1, p3

    .line 37
    :goto_0
    if-eqz p1, :cond_1

    .line 38
    .line 39
    iget-object p1, p1, LWi/w;->b:LWi/u;

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    move-object p1, p3

    .line 43
    :cond_2
    :goto_1
    sget-object p3, Lbi/x;->a:Lbi/x;

    .line 44
    .line 45
    if-nez p1, :cond_3

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_3
    check-cast p0, LWi/e;

    .line 49
    .line 50
    iget-object p0, p0, LWi/e;->b:Ltj/g;

    .line 51
    .line 52
    check-cast p0, Ltj/c$k;

    .line 53
    .line 54
    invoke-virtual {p0, p1}, Ltj/c$k;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    check-cast p0, LWi/i;

    .line 59
    .line 60
    iget-object p0, p0, LWi/i;->a:Ljava/util/HashMap;

    .line 61
    .line 62
    invoke-virtual {p0, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    check-cast p0, Ljava/util/List;

    .line 67
    .line 68
    if-nez p0, :cond_4

    .line 69
    .line 70
    :goto_2
    return-object p3

    .line 71
    :cond_4
    return-object p0
.end method

.method public final o(Ldj/b;)Z
    .locals 2

    .line 1
    invoke-virtual {p1}, Ldj/b;->e()Ldj/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p1}, Ldj/b;->f()Ldj/f;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Ldj/f;->e()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "Container"

    .line 16
    .line 17
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    move-object v0, p0

    .line 25
    check-cast v0, LWi/j;

    .line 26
    .line 27
    iget-object v0, v0, LWi/j;->f:Lcj/e;

    .line 28
    .line 29
    iget-object p0, p0, LWi/f;->a:LJi/g;

    .line 30
    .line 31
    invoke-static {p0, p1, v0}, LWi/t;->a(LWi/s;Ldj/b;Lcj/e;)LWi/u;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    if-eqz p0, :cond_1

    .line 36
    .line 37
    sget-object p1, LAi/b;->a:Ljava/util/LinkedHashSet;

    .line 38
    .line 39
    new-instance p1, Lkotlin/jvm/internal/B;

    .line 40
    .line 41
    invoke-direct {p1}, Lkotlin/jvm/internal/B;-><init>()V

    .line 42
    .line 43
    .line 44
    new-instance v0, LAi/a;

    .line 45
    .line 46
    invoke-direct {v0, p1}, LAi/a;-><init>(Lkotlin/jvm/internal/B;)V

    .line 47
    .line 48
    .line 49
    check-cast p0, LJi/f;

    .line 50
    .line 51
    invoke-virtual {p0, v0}, LJi/f;->a(LWi/u$c;)V

    .line 52
    .line 53
    .line 54
    iget-boolean p0, p1, Lkotlin/jvm/internal/B;->a:Z

    .line 55
    .line 56
    if-eqz p0, :cond_1

    .line 57
    .line 58
    const/4 p0, 0x1

    .line 59
    return p0

    .line 60
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 61
    return p0
.end method

.method public abstract p(Ldj/b;LEi/b0;Ljava/util/List;)LWi/k;
.end method

.method public final q(Ldj/b;LJi/b;Ljava/util/List;)LWi/k;
    .locals 1

    .line 1
    const-string v0, "result"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LAi/b;->a:Ljava/util/LinkedHashSet;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    const/4 p0, 0x0

    .line 15
    return-object p0

    .line 16
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, LWi/f;->p(Ldj/b;LEi/b0;Ljava/util/List;)LWi/k;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method public final r(Lqj/H;LYi/m;LWi/f$c;)Ljava/util/List;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqj/H;",
            "LYi/m;",
            "LWi/f$c;",
            ")",
            "Ljava/util/List<",
            "TA;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Laj/b;->B:Laj/b$a;

    .line 2
    .line 3
    iget v1, p2, LYi/m;->d:I

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Laj/b$a;->c(I)Ljava/lang/Boolean;

    .line 6
    .line 7
    .line 8
    move-result-object v5

    .line 9
    invoke-static {p2}, Lcj/h;->d(LYi/m;)Z

    .line 10
    .line 11
    .line 12
    move-result v6

    .line 13
    sget-object v0, LWi/f$c;->PROPERTY:LWi/f$c;

    .line 14
    .line 15
    sget-object v1, Lbi/x;->a:Lbi/x;

    .line 16
    .line 17
    iget-object v2, p1, Lqj/H;->b:Laj/g;

    .line 18
    .line 19
    iget-object v3, p1, Lqj/H;->a:Laj/c;

    .line 20
    .line 21
    if-ne p3, v0, :cond_1

    .line 22
    .line 23
    const/16 p3, 0x28

    .line 24
    .line 25
    invoke-static {p2, v3, v2, p3}, LWi/h;->b(LYi/m;Laj/c;Laj/g;I)LWi/x;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    if-nez v4, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/16 v7, 0x8

    .line 33
    .line 34
    move-object v2, p0

    .line 35
    move-object v3, p1

    .line 36
    invoke-static/range {v2 .. v7}, LWi/f;->m(LWi/f;Lqj/H;LWi/x;Ljava/lang/Boolean;ZI)Ljava/util/List;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    return-object p0

    .line 41
    :cond_1
    move-object v9, v2

    .line 42
    move-object v2, p0

    .line 43
    move-object p0, v9

    .line 44
    move-object v9, v3

    .line 45
    move-object v3, p1

    .line 46
    move-object p1, v9

    .line 47
    const/16 v0, 0x30

    .line 48
    .line 49
    invoke-static {p2, p1, p0, v0}, LWi/h;->b(LYi/m;Laj/c;Laj/g;I)LWi/x;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    if-nez v4, :cond_2

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_2
    iget-object p0, v4, LWi/x;->a:Ljava/lang/String;

    .line 57
    .line 58
    const-string p1, "$delegate"

    .line 59
    .line 60
    const/4 p2, 0x0

    .line 61
    invoke-static {p0, p1, p2}, LGj/A;->F(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 62
    .line 63
    .line 64
    move-result p0

    .line 65
    sget-object p1, LWi/f$c;->DELEGATE_FIELD:LWi/f$c;

    .line 66
    .line 67
    if-ne p3, p1, :cond_3

    .line 68
    .line 69
    const/4 p2, 0x1

    .line 70
    :cond_3
    if-eq p0, p2, :cond_4

    .line 71
    .line 72
    :goto_0
    return-object v1

    .line 73
    :cond_4
    move-object v7, v5

    .line 74
    const/4 v5, 0x1

    .line 75
    move v8, v6

    .line 76
    const/4 v6, 0x1

    .line 77
    invoke-virtual/range {v2 .. v8}, LWi/f;->l(Lqj/H;LWi/x;ZZLjava/lang/Boolean;Z)Ljava/util/List;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    return-object p0
.end method
