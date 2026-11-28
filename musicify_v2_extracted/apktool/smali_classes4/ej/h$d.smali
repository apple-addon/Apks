.class public abstract Lej/h$d;
.super Lej/h;
.source "MusicApp"

# interfaces
.implements Lej/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lej/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lej/h$d$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<MessageType:",
        "Lej/h$d<",
        "TMessageType;>;>",
        "Lej/h;",
        "Lej/q;"
    }
.end annotation


# instance fields
.field public final a:Lej/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lej/g<",
            "Lej/h$e;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lej/h;-><init>()V

    .line 2
    new-instance v0, Lej/g;

    invoke-direct {v0}, Lej/g;-><init>()V

    .line 3
    iput-object v0, p0, Lej/h$d;->a:Lej/g;

    return-void
.end method

.method public constructor <init>(Lej/h$c;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lej/h$c<",
            "TMessageType;*>;)V"
        }
    .end annotation

    .line 4
    invoke-direct {p0}, Lej/h;-><init>()V

    .line 5
    iget-object v0, p1, Lej/h$c;->b:Lej/g;

    .line 6
    invoke-virtual {v0}, Lej/g;->g()V

    const/4 v0, 0x0

    .line 7
    iput-boolean v0, p1, Lej/h$c;->c:Z

    .line 8
    iget-object p1, p1, Lej/h$c;->b:Lej/g;

    .line 9
    iput-object p1, p0, Lej/h$d;->a:Lej/g;

    return-void
.end method


# virtual methods
.method public final d()Z
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    iget-object v2, p0, Lej/h$d;->a:Lej/g;

    .line 4
    .line 5
    iget-object v2, v2, Lej/g;->a:Lej/t;

    .line 6
    .line 7
    iget-object v3, v2, Lej/u;->b:Ljava/util/List;

    .line 8
    .line 9
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    if-ge v1, v3, :cond_1

    .line 14
    .line 15
    iget-object v2, v2, Lej/u;->b:Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    check-cast v2, Ljava/util/Map$Entry;

    .line 22
    .line 23
    invoke-static {v2}, Lej/g;->f(Ljava/util/Map$Entry;)Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-nez v2, :cond_0

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    invoke-virtual {v2}, Lej/u;->c()Ljava/lang/Iterable;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    :cond_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    if-eqz v1, :cond_3

    .line 46
    .line 47
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    check-cast v1, Ljava/util/Map$Entry;

    .line 52
    .line 53
    invoke-static {v1}, Lej/g;->f(Ljava/util/Map$Entry;)Z

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    if-nez v1, :cond_2

    .line 58
    .line 59
    :goto_1
    return v0

    .line 60
    :cond_3
    const/4 p0, 0x1

    .line 61
    return p0
.end method

.method public final e()I
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    iget-object v2, p0, Lej/h$d;->a:Lej/g;

    .line 4
    .line 5
    iget-object v2, v2, Lej/g;->a:Lej/t;

    .line 6
    .line 7
    iget-object v3, v2, Lej/u;->b:Ljava/util/List;

    .line 8
    .line 9
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    if-ge v0, v3, :cond_0

    .line 14
    .line 15
    iget-object v2, v2, Lej/u;->b:Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    check-cast v2, Ljava/util/Map$Entry;

    .line 22
    .line 23
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    check-cast v3, Lej/g$b;

    .line 28
    .line 29
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-static {v3, v2}, Lej/g;->d(Lej/g$b;Ljava/lang/Object;)I

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    add-int/2addr v1, v2

    .line 38
    add-int/lit8 v0, v0, 0x1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    invoke-virtual {v2}, Lej/u;->c()Ljava/lang/Iterable;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-eqz v0, :cond_1

    .line 54
    .line 55
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    check-cast v0, Ljava/util/Map$Entry;

    .line 60
    .line 61
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    check-cast v2, Lej/g$b;

    .line 66
    .line 67
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-static {v2, v0}, Lej/g;->d(Lej/g$b;Ljava/lang/Object;)I

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    add-int/2addr v1, v0

    .line 76
    goto :goto_1

    .line 77
    :cond_1
    return v1
.end method

.method public final f(Lej/h$f;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<Type:",
            "Ljava/lang/Object;",
            ">(",
            "Lej/h$f<",
            "TMessageType;TType;>;)TType;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lej/h$d;->j(Lej/h$f;)V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lej/h$d;->a:Lej/g;

    .line 5
    .line 6
    iget-object v0, p1, Lej/h$f;->d:Lej/h$e;

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lej/g;->e(Lej/g$b;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    if-nez p0, :cond_0

    .line 13
    .line 14
    iget-object p0, p1, Lej/h$f;->b:Ljava/lang/Object;

    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    iget-boolean v1, v0, Lej/h$e;->c:Z

    .line 18
    .line 19
    if-eqz v1, :cond_3

    .line 20
    .line 21
    iget-object v0, v0, Lej/h$e;->b:Lej/x;

    .line 22
    .line 23
    invoke-virtual {v0}, Lej/x;->a()Lej/y;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    sget-object v1, Lej/y;->ENUM:Lej/y;

    .line 28
    .line 29
    if-ne v0, v1, :cond_2

    .line 30
    .line 31
    new-instance v0, Ljava/util/ArrayList;

    .line 32
    .line 33
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 34
    .line 35
    .line 36
    check-cast p0, Ljava/util/List;

    .line 37
    .line 38
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-eqz v1, :cond_1

    .line 47
    .line 48
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {p1, v1}, Lej/h$f;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_1
    return-object v0

    .line 61
    :cond_2
    return-object p0

    .line 62
    :cond_3
    invoke-virtual {p1, p0}, Lej/h$f;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    return-object p0
.end method

.method public final g(Lej/h$f;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<Type:",
            "Ljava/lang/Object;",
            ">(",
            "Lej/h$f<",
            "TMessageType;TType;>;)Z"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lej/h$d;->j(Lej/h$f;)V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lej/h$d;->a:Lej/g;

    .line 5
    .line 6
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    iget-object p1, p1, Lej/h$f;->d:Lej/h$e;

    .line 10
    .line 11
    iget-boolean v0, p1, Lej/h$e;->c:Z

    .line 12
    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    iget-object p0, p0, Lej/g;->a:Lej/t;

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lej/u;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    if-eqz p0, :cond_0

    .line 22
    .line 23
    const/4 p0, 0x1

    .line 24
    return p0

    .line 25
    :cond_0
    const/4 p0, 0x0

    .line 26
    return p0

    .line 27
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 28
    .line 29
    const-string p1, "hasField() can only be called on non-repeated fields."

    .line 30
    .line 31
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw p0
.end method

.method public final h()V
    .locals 0

    .line 1
    iget-object p0, p0, Lej/h$d;->a:Lej/g;

    .line 2
    .line 3
    invoke-virtual {p0}, Lej/g;->g()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final i(Lej/d;Lej/e;Lej/f;I)Z
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-interface {p0}, Lej/q;->getDefaultInstanceForType()Lej/p;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    and-int/lit8 v1, p4, 0x7

    .line 6
    .line 7
    ushr-int/lit8 v2, p4, 0x3

    .line 8
    .line 9
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    new-instance v3, Lej/f$a;

    .line 13
    .line 14
    invoke-direct {v3, v2, v0}, Lej/f$a;-><init>(ILej/p;)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p3, Lej/f;->a:Ljava/util/Map;

    .line 18
    .line 19
    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Lej/h$f;

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    const/4 v3, 0x0

    .line 27
    const/4 v4, 0x1

    .line 28
    if-nez v0, :cond_1

    .line 29
    .line 30
    :cond_0
    move v5, v3

    .line 31
    move v1, v4

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    iget-object v5, v0, Lej/h$f;->d:Lej/h$e;

    .line 34
    .line 35
    iget-object v6, v5, Lej/h$e;->b:Lej/x;

    .line 36
    .line 37
    sget-object v7, Lej/g;->d:Lej/g;

    .line 38
    .line 39
    invoke-virtual {v6}, Lej/x;->e()I

    .line 40
    .line 41
    .line 42
    move-result v6

    .line 43
    if-ne v1, v6, :cond_2

    .line 44
    .line 45
    move v1, v3

    .line 46
    move v5, v1

    .line 47
    goto :goto_0

    .line 48
    :cond_2
    iget-boolean v6, v5, Lej/h$e;->c:Z

    .line 49
    .line 50
    if-eqz v6, :cond_0

    .line 51
    .line 52
    iget-object v5, v5, Lej/h$e;->b:Lej/x;

    .line 53
    .line 54
    invoke-virtual {v5}, Lej/x;->g()Z

    .line 55
    .line 56
    .line 57
    move-result v5

    .line 58
    if-eqz v5, :cond_0

    .line 59
    .line 60
    if-ne v1, v2, :cond_0

    .line 61
    .line 62
    move v1, v3

    .line 63
    move v5, v4

    .line 64
    :goto_0
    if-eqz v1, :cond_3

    .line 65
    .line 66
    invoke-virtual {p1, p4, p2}, Lej/d;->q(ILej/e;)Z

    .line 67
    .line 68
    .line 69
    move-result p0

    .line 70
    return p0

    .line 71
    :cond_3
    const/4 p2, 0x0

    .line 72
    iget-object p0, p0, Lej/h$d;->a:Lej/g;

    .line 73
    .line 74
    if-eqz v5, :cond_7

    .line 75
    .line 76
    invoke-virtual {p1}, Lej/d;->k()I

    .line 77
    .line 78
    .line 79
    move-result p3

    .line 80
    invoke-virtual {p1, p3}, Lej/d;->d(I)I

    .line 81
    .line 82
    .line 83
    move-result p3

    .line 84
    iget-object p4, v0, Lej/h$f;->d:Lej/h$e;

    .line 85
    .line 86
    iget-object v0, p4, Lej/h$e;->b:Lej/x;

    .line 87
    .line 88
    sget-object v1, Lej/x;->ENUM:Lej/x;

    .line 89
    .line 90
    if-ne v0, v1, :cond_5

    .line 91
    .line 92
    invoke-virtual {p1}, Lej/d;->b()I

    .line 93
    .line 94
    .line 95
    move-result p0

    .line 96
    if-gtz p0, :cond_4

    .line 97
    .line 98
    goto :goto_2

    .line 99
    :cond_4
    invoke-virtual {p1}, Lej/d;->k()I

    .line 100
    .line 101
    .line 102
    throw p2

    .line 103
    :cond_5
    :goto_1
    invoke-virtual {p1}, Lej/d;->b()I

    .line 104
    .line 105
    .line 106
    move-result p2

    .line 107
    if-lez p2, :cond_6

    .line 108
    .line 109
    iget-object p2, p4, Lej/h$e;->b:Lej/x;

    .line 110
    .line 111
    invoke-static {p1, p2}, Lej/g;->i(Lej/d;Lej/x;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object p2

    .line 115
    invoke-virtual {p0, p4, p2}, Lej/g;->a(Lej/h$e;Ljava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    goto :goto_1

    .line 119
    :cond_6
    :goto_2
    invoke-virtual {p1, p3}, Lej/d;->c(I)V

    .line 120
    .line 121
    .line 122
    return v4

    .line 123
    :cond_7
    sget-object p4, Lej/h$a;->a:[I

    .line 124
    .line 125
    iget-object v1, v0, Lej/h$f;->d:Lej/h$e;

    .line 126
    .line 127
    iget-object v1, v1, Lej/h$e;->b:Lej/x;

    .line 128
    .line 129
    invoke-virtual {v1}, Lej/x;->a()Lej/y;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 134
    .line 135
    .line 136
    move-result v1

    .line 137
    aget p4, p4, v1

    .line 138
    .line 139
    iget-object v1, v0, Lej/h$f;->d:Lej/h$e;

    .line 140
    .line 141
    if-eq p4, v4, :cond_9

    .line 142
    .line 143
    if-eq p4, v2, :cond_8

    .line 144
    .line 145
    iget-object p2, v1, Lej/h$e;->b:Lej/x;

    .line 146
    .line 147
    invoke-static {p1, p2}, Lej/g;->i(Lej/d;Lej/x;)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    goto :goto_4

    .line 152
    :cond_8
    invoke-virtual {p1}, Lej/d;->k()I

    .line 153
    .line 154
    .line 155
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 156
    .line 157
    .line 158
    throw p2

    .line 159
    :cond_9
    iget-boolean p4, v1, Lej/h$e;->c:Z

    .line 160
    .line 161
    if-nez p4, :cond_a

    .line 162
    .line 163
    invoke-virtual {p0, v1}, Lej/g;->e(Lej/g$b;)Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object p4

    .line 167
    check-cast p4, Lej/p;

    .line 168
    .line 169
    if-eqz p4, :cond_a

    .line 170
    .line 171
    invoke-interface {p4}, Lej/p;->toBuilder()Lej/p$a;

    .line 172
    .line 173
    .line 174
    move-result-object p2

    .line 175
    :cond_a
    if-nez p2, :cond_b

    .line 176
    .line 177
    iget-object p2, v0, Lej/h$f;->c:Lej/h;

    .line 178
    .line 179
    invoke-interface {p2}, Lej/p;->newBuilderForType()Lej/p$a;

    .line 180
    .line 181
    .line 182
    move-result-object p2

    .line 183
    :cond_b
    sget-object p4, Lej/x;->GROUP:Lej/x;

    .line 184
    .line 185
    const-string v2, "Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit."

    .line 186
    .line 187
    iget-object v5, v1, Lej/h$e;->b:Lej/x;

    .line 188
    .line 189
    const/16 v6, 0x40

    .line 190
    .line 191
    if-ne v5, p4, :cond_d

    .line 192
    .line 193
    iget p4, p1, Lej/d;->i:I

    .line 194
    .line 195
    if-ge p4, v6, :cond_c

    .line 196
    .line 197
    add-int/2addr p4, v4

    .line 198
    iput p4, p1, Lej/d;->i:I

    .line 199
    .line 200
    invoke-interface {p2, p1, p3}, Lej/p$a;->d0(Lej/d;Lej/f;)Lej/p$a;

    .line 201
    .line 202
    .line 203
    iget p3, v1, Lej/h$e;->a:I

    .line 204
    .line 205
    shl-int/lit8 p3, p3, 0x3

    .line 206
    .line 207
    or-int/lit8 p3, p3, 0x4

    .line 208
    .line 209
    invoke-virtual {p1, p3}, Lej/d;->a(I)V

    .line 210
    .line 211
    .line 212
    iget p3, p1, Lej/d;->i:I

    .line 213
    .line 214
    sub-int/2addr p3, v4

    .line 215
    iput p3, p1, Lej/d;->i:I

    .line 216
    .line 217
    goto :goto_3

    .line 218
    :cond_c
    new-instance p0, Lej/j;

    .line 219
    .line 220
    invoke-direct {p0, v2}, Lej/j;-><init>(Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    throw p0

    .line 224
    :cond_d
    invoke-virtual {p1}, Lej/d;->k()I

    .line 225
    .line 226
    .line 227
    move-result p4

    .line 228
    iget v5, p1, Lej/d;->i:I

    .line 229
    .line 230
    if-ge v5, v6, :cond_f

    .line 231
    .line 232
    invoke-virtual {p1, p4}, Lej/d;->d(I)I

    .line 233
    .line 234
    .line 235
    move-result p4

    .line 236
    iget v2, p1, Lej/d;->i:I

    .line 237
    .line 238
    add-int/2addr v2, v4

    .line 239
    iput v2, p1, Lej/d;->i:I

    .line 240
    .line 241
    invoke-interface {p2, p1, p3}, Lej/p$a;->d0(Lej/d;Lej/f;)Lej/p$a;

    .line 242
    .line 243
    .line 244
    invoke-virtual {p1, v3}, Lej/d;->a(I)V

    .line 245
    .line 246
    .line 247
    iget p3, p1, Lej/d;->i:I

    .line 248
    .line 249
    sub-int/2addr p3, v4

    .line 250
    iput p3, p1, Lej/d;->i:I

    .line 251
    .line 252
    invoke-virtual {p1, p4}, Lej/d;->c(I)V

    .line 253
    .line 254
    .line 255
    :goto_3
    invoke-interface {p2}, Lej/p$a;->build()Lej/p;

    .line 256
    .line 257
    .line 258
    move-result-object p1

    .line 259
    :goto_4
    iget-boolean p2, v1, Lej/h$e;->c:Z

    .line 260
    .line 261
    if-eqz p2, :cond_e

    .line 262
    .line 263
    invoke-virtual {v0, p1}, Lej/h$f;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    move-result-object p1

    .line 267
    invoke-virtual {p0, v1, p1}, Lej/g;->a(Lej/h$e;Ljava/lang/Object;)V

    .line 268
    .line 269
    .line 270
    return v4

    .line 271
    :cond_e
    invoke-virtual {v0, p1}, Lej/h$f;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 272
    .line 273
    .line 274
    move-result-object p1

    .line 275
    invoke-virtual {p0, v1, p1}, Lej/g;->j(Lej/g$b;Ljava/lang/Object;)V

    .line 276
    .line 277
    .line 278
    return v4

    .line 279
    :cond_f
    new-instance p0, Lej/j;

    .line 280
    .line 281
    invoke-direct {p0, v2}, Lej/j;-><init>(Ljava/lang/String;)V

    .line 282
    .line 283
    .line 284
    throw p0
.end method

.method public final j(Lej/h$f;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lej/h$f<",
            "TMessageType;*>;)V"
        }
    .end annotation

    .line 1
    iget-object p1, p1, Lej/h$f;->a:Lej/h$d;

    .line 2
    .line 3
    invoke-interface {p0}, Lej/q;->getDefaultInstanceForType()Lej/p;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-ne p1, p0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 11
    .line 12
    const-string p1, "This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings."

    .line 13
    .line 14
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw p0
.end method
