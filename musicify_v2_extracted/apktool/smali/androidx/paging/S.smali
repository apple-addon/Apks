.class public final Landroidx/paging/S;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LT4/g0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/paging/S$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LT4/g0<",
        "TT;>;"
    }
.end annotation


# static fields
.field public static final e:Landroidx/paging/S;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/S<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final a:Ljava/util/ArrayList;

.field public b:I

.field public c:I

.field public d:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Landroidx/paging/S;

    .line 2
    .line 3
    sget-object v1, Landroidx/paging/C$b;->g:Landroidx/paging/C$b;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroidx/paging/S;-><init>(Landroidx/paging/C$b;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Landroidx/paging/S;->e:Landroidx/paging/S;

    .line 9
    .line 10
    return-void
.end method

.method public constructor <init>(Landroidx/paging/C$b;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/C$b<",
            "TT;>;)V"
        }
    .end annotation

    const-string v0, "insertEvent"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    iget-object v0, p1, Landroidx/paging/C$b;->b:Ljava/util/List;

    iget v1, p1, Landroidx/paging/C$b;->c:I

    iget p1, p1, Landroidx/paging/C$b;->d:I

    invoke-direct {p0, v0, v1, p1}, Landroidx/paging/S;-><init>(Ljava/util/List;II)V

    return-void
.end method

.method public constructor <init>(Ljava/util/List;II)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/paging/n0<",
            "TT;>;>;II)V"
        }
    .end annotation

    const-string v0, "pages"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    move-object v0, p1

    check-cast v0, Ljava/util/Collection;

    invoke-static {v0}, Lbi/v;->O0(Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object v0

    iput-object v0, p0, Landroidx/paging/S;->a:Ljava/util/ArrayList;

    .line 3
    check-cast p1, Ljava/lang/Iterable;

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    const/4 v0, 0x0

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/paging/n0;

    .line 4
    iget-object v1, v1, Landroidx/paging/n0;->b:Ljava/util/List;

    .line 5
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    add-int/2addr v0, v1

    goto :goto_0

    .line 6
    :cond_0
    iput v0, p0, Landroidx/paging/S;->b:I

    .line 7
    iput p2, p0, Landroidx/paging/S;->c:I

    .line 8
    iput p3, p0, Landroidx/paging/S;->d:I

    return-void
.end method


# virtual methods
.method public final a(I)Landroidx/paging/o0$a;
    .locals 10

    .line 1
    iget v0, p0, Landroidx/paging/S;->c:I

    .line 2
    .line 3
    sub-int v0, p1, v0

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    iget-object v2, p0, Landroidx/paging/S;->a:Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v3

    .line 12
    check-cast v3, Landroidx/paging/n0;

    .line 13
    .line 14
    iget-object v3, v3, Landroidx/paging/n0;->b:Ljava/util/List;

    .line 15
    .line 16
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-lt v0, v3, :cond_0

    .line 21
    .line 22
    invoke-static {v2}, Lbi/o;->s(Ljava/util/List;)I

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    if-ge v1, v3, :cond_0

    .line 27
    .line 28
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    check-cast v2, Landroidx/paging/n0;

    .line 33
    .line 34
    iget-object v2, v2, Landroidx/paging/n0;->b:Ljava/util/List;

    .line 35
    .line 36
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    sub-int/2addr v0, v2

    .line 41
    add-int/lit8 v1, v1, 0x1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    check-cast v1, Landroidx/paging/n0;

    .line 49
    .line 50
    iget v2, p0, Landroidx/paging/S;->c:I

    .line 51
    .line 52
    sub-int v6, p1, v2

    .line 53
    .line 54
    invoke-virtual {p0}, Landroidx/paging/S;->getSize()I

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    sub-int/2addr v2, p1

    .line 59
    iget p1, p0, Landroidx/paging/S;->d:I

    .line 60
    .line 61
    sub-int/2addr v2, p1

    .line 62
    const/4 p1, 0x1

    .line 63
    add-int/lit8 v7, v2, -0x1

    .line 64
    .line 65
    invoke-virtual {p0}, Landroidx/paging/S;->b()I

    .line 66
    .line 67
    .line 68
    move-result v8

    .line 69
    invoke-virtual {p0}, Landroidx/paging/S;->c()I

    .line 70
    .line 71
    .line 72
    move-result v9

    .line 73
    new-instance v3, Landroidx/paging/o0$a;

    .line 74
    .line 75
    iget-object p0, v1, Landroidx/paging/n0;->d:Ljava/util/List;

    .line 76
    .line 77
    if-eqz p0, :cond_1

    .line 78
    .line 79
    move-object v2, p0

    .line 80
    check-cast v2, Ljava/util/Collection;

    .line 81
    .line 82
    invoke-static {v2}, Lbi/o;->r(Ljava/util/Collection;)Lui/f;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    invoke-virtual {v2, v0}, Lui/f;->g(I)Z

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    if-ne v2, p1, :cond_1

    .line 91
    .line 92
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    check-cast p0, Ljava/lang/Number;

    .line 97
    .line 98
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 99
    .line 100
    .line 101
    move-result v0

    .line 102
    :cond_1
    move v5, v0

    .line 103
    iget v4, v1, Landroidx/paging/n0;->c:I

    .line 104
    .line 105
    invoke-direct/range {v3 .. v9}, Landroidx/paging/o0$a;-><init>(IIIIII)V

    .line 106
    .line 107
    .line 108
    return-object v3
.end method

.method public final b()I
    .locals 4

    .line 1
    iget-object p0, p0, Landroidx/paging/S;->a:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-static {p0}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroidx/paging/n0;

    .line 8
    .line 9
    iget-object p0, p0, Landroidx/paging/n0;->a:[I

    .line 10
    .line 11
    const-string v0, "<this>"

    .line 12
    .line 13
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    array-length v0, p0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    const/4 p0, 0x0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    const/4 v0, 0x0

    .line 22
    aget v0, p0, v0

    .line 23
    .line 24
    array-length v1, p0

    .line 25
    const/4 v2, 0x1

    .line 26
    sub-int/2addr v1, v2

    .line 27
    if-gt v2, v1, :cond_2

    .line 28
    .line 29
    :goto_0
    aget v3, p0, v2

    .line 30
    .line 31
    if-le v0, v3, :cond_1

    .line 32
    .line 33
    move v0, v3

    .line 34
    :cond_1
    if-eq v2, v1, :cond_2

    .line 35
    .line 36
    add-int/lit8 v2, v2, 0x1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_2
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    :goto_1
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 47
    .line 48
    .line 49
    move-result p0

    .line 50
    return p0
.end method

.method public final c()I
    .locals 4

    .line 1
    iget-object p0, p0, Landroidx/paging/S;->a:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-static {p0}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroidx/paging/n0;

    .line 8
    .line 9
    iget-object p0, p0, Landroidx/paging/n0;->a:[I

    .line 10
    .line 11
    const-string v0, "<this>"

    .line 12
    .line 13
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    array-length v0, p0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    const/4 p0, 0x0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    const/4 v0, 0x0

    .line 22
    aget v0, p0, v0

    .line 23
    .line 24
    array-length v1, p0

    .line 25
    const/4 v2, 0x1

    .line 26
    sub-int/2addr v1, v2

    .line 27
    if-gt v2, v1, :cond_2

    .line 28
    .line 29
    :goto_0
    aget v3, p0, v2

    .line 30
    .line 31
    if-ge v0, v3, :cond_1

    .line 32
    .line 33
    move v0, v3

    .line 34
    :cond_1
    if-eq v2, v1, :cond_2

    .line 35
    .line 36
    add-int/lit8 v2, v2, 0x1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_2
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    :goto_1
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 47
    .line 48
    .line 49
    move-result p0

    .line 50
    return p0
.end method

.method public final d()I
    .locals 0

    .line 1
    iget p0, p0, Landroidx/paging/S;->b:I

    .line 2
    .line 3
    return p0
.end method

.method public final e(Landroidx/paging/C;)Landroidx/paging/X;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/C<",
            "TT;>;)",
            "Landroidx/paging/X<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "pageEvent"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, Landroidx/paging/C$b;

    .line 7
    .line 8
    iget-object v1, p0, Landroidx/paging/S;->a:Ljava/util/ArrayList;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    const/4 v3, 0x1

    .line 12
    if-eqz v0, :cond_6

    .line 13
    .line 14
    check-cast p1, Landroidx/paging/C$b;

    .line 15
    .line 16
    iget-object v0, p1, Landroidx/paging/C$b;->b:Ljava/util/List;

    .line 17
    .line 18
    move-object v4, v0

    .line 19
    check-cast v4, Ljava/lang/Iterable;

    .line 20
    .line 21
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 22
    .line 23
    .line 24
    move-result-object v5

    .line 25
    move v6, v2

    .line 26
    :goto_0
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    .line 28
    .line 29
    move-result v7

    .line 30
    if-eqz v7, :cond_0

    .line 31
    .line 32
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v7

    .line 36
    check-cast v7, Landroidx/paging/n0;

    .line 37
    .line 38
    iget-object v7, v7, Landroidx/paging/n0;->b:Ljava/util/List;

    .line 39
    .line 40
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 41
    .line 42
    .line 43
    move-result v7

    .line 44
    add-int/2addr v6, v7

    .line 45
    goto :goto_0

    .line 46
    :cond_0
    sget-object v5, Landroidx/paging/S$a;->a:[I

    .line 47
    .line 48
    iget-object v7, p1, Landroidx/paging/C$b;->a:LT4/D;

    .line 49
    .line 50
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 51
    .line 52
    .line 53
    move-result v7

    .line 54
    aget v5, v5, v7

    .line 55
    .line 56
    if-eq v5, v3, :cond_5

    .line 57
    .line 58
    const/4 v3, 0x2

    .line 59
    if-eq v5, v3, :cond_3

    .line 60
    .line 61
    const/4 v2, 0x3

    .line 62
    if-ne v5, v2, :cond_2

    .line 63
    .line 64
    iget v2, p0, Landroidx/paging/S;->d:I

    .line 65
    .line 66
    iget v3, p0, Landroidx/paging/S;->b:I

    .line 67
    .line 68
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 69
    .line 70
    .line 71
    move-result v5

    .line 72
    check-cast v0, Ljava/util/Collection;

    .line 73
    .line 74
    invoke-virtual {v1, v5, v0}, Ljava/util/ArrayList;->addAll(ILjava/util/Collection;)Z

    .line 75
    .line 76
    .line 77
    iget v0, p0, Landroidx/paging/S;->b:I

    .line 78
    .line 79
    add-int/2addr v0, v6

    .line 80
    iput v0, p0, Landroidx/paging/S;->b:I

    .line 81
    .line 82
    iget p1, p1, Landroidx/paging/C$b;->d:I

    .line 83
    .line 84
    iput p1, p0, Landroidx/paging/S;->d:I

    .line 85
    .line 86
    iget p1, p0, Landroidx/paging/S;->c:I

    .line 87
    .line 88
    add-int/2addr p1, v3

    .line 89
    new-instance v0, Ljava/util/ArrayList;

    .line 90
    .line 91
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 92
    .line 93
    .line 94
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 99
    .line 100
    .line 101
    move-result v3

    .line 102
    if-eqz v3, :cond_1

    .line 103
    .line 104
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v3

    .line 108
    check-cast v3, Landroidx/paging/n0;

    .line 109
    .line 110
    iget-object v3, v3, Landroidx/paging/n0;->b:Ljava/util/List;

    .line 111
    .line 112
    check-cast v3, Ljava/lang/Iterable;

    .line 113
    .line 114
    invoke-static {v3, v0}, Lbi/s;->D(Ljava/lang/Iterable;Ljava/util/Collection;)V

    .line 115
    .line 116
    .line 117
    goto :goto_1

    .line 118
    :cond_1
    iget p0, p0, Landroidx/paging/S;->d:I

    .line 119
    .line 120
    new-instance v1, Landroidx/paging/X$a;

    .line 121
    .line 122
    invoke-direct {v1, p1, p0, v2, v0}, Landroidx/paging/X$a;-><init>(IIILjava/util/ArrayList;)V

    .line 123
    .line 124
    .line 125
    return-object v1

    .line 126
    :cond_2
    new-instance p0, Lai/n;

    .line 127
    .line 128
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 129
    .line 130
    .line 131
    throw p0

    .line 132
    :cond_3
    iget v3, p0, Landroidx/paging/S;->c:I

    .line 133
    .line 134
    check-cast v0, Ljava/util/Collection;

    .line 135
    .line 136
    invoke-virtual {v1, v2, v0}, Ljava/util/ArrayList;->addAll(ILjava/util/Collection;)Z

    .line 137
    .line 138
    .line 139
    iget v0, p0, Landroidx/paging/S;->b:I

    .line 140
    .line 141
    add-int/2addr v0, v6

    .line 142
    iput v0, p0, Landroidx/paging/S;->b:I

    .line 143
    .line 144
    iget p1, p1, Landroidx/paging/C$b;->c:I

    .line 145
    .line 146
    iput p1, p0, Landroidx/paging/S;->c:I

    .line 147
    .line 148
    new-instance p1, Ljava/util/ArrayList;

    .line 149
    .line 150
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 151
    .line 152
    .line 153
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 158
    .line 159
    .line 160
    move-result v1

    .line 161
    if-eqz v1, :cond_4

    .line 162
    .line 163
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object v1

    .line 167
    check-cast v1, Landroidx/paging/n0;

    .line 168
    .line 169
    iget-object v1, v1, Landroidx/paging/n0;->b:Ljava/util/List;

    .line 170
    .line 171
    check-cast v1, Ljava/lang/Iterable;

    .line 172
    .line 173
    invoke-static {v1, p1}, Lbi/s;->D(Ljava/lang/Iterable;Ljava/util/Collection;)V

    .line 174
    .line 175
    .line 176
    goto :goto_2

    .line 177
    :cond_4
    iget p0, p0, Landroidx/paging/S;->c:I

    .line 178
    .line 179
    new-instance v0, Landroidx/paging/X$d;

    .line 180
    .line 181
    invoke-direct {v0, p1, p0, v3}, Landroidx/paging/X$d;-><init>(Ljava/util/ArrayList;II)V

    .line 182
    .line 183
    .line 184
    return-object v0

    .line 185
    :cond_5
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 186
    .line 187
    const-string p1, "Paging received a refresh event in the middle of an actively loading generation\nof PagingData. If you see this exception, it is most likely a bug in the library.\nPlease file a bug so we can fix it at:\nhttps://issuetracker.google.com/issues/new?component=413106"

    .line 188
    .line 189
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    throw p0

    .line 193
    :cond_6
    instance-of v0, p1, Landroidx/paging/C$a;

    .line 194
    .line 195
    if-eqz v0, :cond_b

    .line 196
    .line 197
    check-cast p1, Landroidx/paging/C$a;

    .line 198
    .line 199
    new-instance v0, Lui/f;

    .line 200
    .line 201
    iget v4, p1, Landroidx/paging/C$a;->c:I

    .line 202
    .line 203
    iget v5, p1, Landroidx/paging/C$a;->b:I

    .line 204
    .line 205
    invoke-direct {v0, v5, v4, v3}, Lui/d;-><init>(III)V

    .line 206
    .line 207
    .line 208
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 209
    .line 210
    .line 211
    move-result-object v1

    .line 212
    move v3, v2

    .line 213
    :cond_7
    :goto_3
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 214
    .line 215
    .line 216
    move-result v4

    .line 217
    if-eqz v4, :cond_9

    .line 218
    .line 219
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object v4

    .line 223
    check-cast v4, Landroidx/paging/n0;

    .line 224
    .line 225
    iget-object v5, v4, Landroidx/paging/n0;->a:[I

    .line 226
    .line 227
    array-length v6, v5

    .line 228
    move v7, v2

    .line 229
    :goto_4
    if-ge v7, v6, :cond_7

    .line 230
    .line 231
    aget v8, v5, v7

    .line 232
    .line 233
    invoke-virtual {v0, v8}, Lui/f;->g(I)Z

    .line 234
    .line 235
    .line 236
    move-result v8

    .line 237
    if-eqz v8, :cond_8

    .line 238
    .line 239
    iget-object v4, v4, Landroidx/paging/n0;->b:Ljava/util/List;

    .line 240
    .line 241
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 242
    .line 243
    .line 244
    move-result v4

    .line 245
    add-int/2addr v3, v4

    .line 246
    invoke-interface {v1}, Ljava/util/Iterator;->remove()V

    .line 247
    .line 248
    .line 249
    goto :goto_3

    .line 250
    :cond_8
    add-int/lit8 v7, v7, 0x1

    .line 251
    .line 252
    goto :goto_4

    .line 253
    :cond_9
    iget v0, p0, Landroidx/paging/S;->b:I

    .line 254
    .line 255
    sub-int/2addr v0, v3

    .line 256
    iput v0, p0, Landroidx/paging/S;->b:I

    .line 257
    .line 258
    sget-object v1, LT4/D;->PREPEND:LT4/D;

    .line 259
    .line 260
    iget-object v2, p1, Landroidx/paging/C$a;->a:LT4/D;

    .line 261
    .line 262
    iget p1, p1, Landroidx/paging/C$a;->d:I

    .line 263
    .line 264
    if-ne v2, v1, :cond_a

    .line 265
    .line 266
    iget v0, p0, Landroidx/paging/S;->c:I

    .line 267
    .line 268
    iput p1, p0, Landroidx/paging/S;->c:I

    .line 269
    .line 270
    new-instance p0, Landroidx/paging/X$c;

    .line 271
    .line 272
    invoke-direct {p0, v3, p1, v0}, Landroidx/paging/X$c;-><init>(III)V

    .line 273
    .line 274
    .line 275
    return-object p0

    .line 276
    :cond_a
    iget v1, p0, Landroidx/paging/S;->d:I

    .line 277
    .line 278
    iput p1, p0, Landroidx/paging/S;->d:I

    .line 279
    .line 280
    new-instance v2, Landroidx/paging/X$b;

    .line 281
    .line 282
    iget p0, p0, Landroidx/paging/S;->c:I

    .line 283
    .line 284
    add-int/2addr p0, v0

    .line 285
    invoke-direct {v2, p0, v3, p1, v1}, Landroidx/paging/X$b;-><init>(IIII)V

    .line 286
    .line 287
    .line 288
    return-object v2

    .line 289
    :cond_b
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 290
    .line 291
    const-string p1, "Paging received an event to process StaticList or LoadStateUpdate while\nprocessing Inserts and Drops. If you see this exception, it is most\nlikely a bug in the library. Please file a bug so we can fix it at:\nhttps://issuetracker.google.com/issues/new?component=413106"

    .line 292
    .line 293
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 294
    .line 295
    .line 296
    throw p0
.end method

.method public final f()I
    .locals 0

    .line 1
    iget p0, p0, Landroidx/paging/S;->c:I

    .line 2
    .line 3
    return p0
.end method

.method public final getItem(I)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TT;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Landroidx/paging/S;->a:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    :goto_0
    if-ge v1, v0, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    check-cast v2, Landroidx/paging/n0;

    .line 15
    .line 16
    iget-object v2, v2, Landroidx/paging/n0;->b:Ljava/util/List;

    .line 17
    .line 18
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-le v2, p1, :cond_0

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_0
    sub-int/2addr p1, v2

    .line 26
    add-int/lit8 v1, v1, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    :goto_1
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    check-cast p0, Landroidx/paging/n0;

    .line 34
    .line 35
    iget-object p0, p0, Landroidx/paging/n0;->b:Ljava/util/List;

    .line 36
    .line 37
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    return-object p0
.end method

.method public final getSize()I
    .locals 2

    .line 1
    iget v0, p0, Landroidx/paging/S;->c:I

    .line 2
    .line 3
    iget v1, p0, Landroidx/paging/S;->b:I

    .line 4
    .line 5
    add-int/2addr v0, v1

    .line 6
    iget p0, p0, Landroidx/paging/S;->d:I

    .line 7
    .line 8
    add-int/2addr v0, p0

    .line 9
    return v0
.end method

.method public final n()I
    .locals 0

    .line 1
    iget p0, p0, Landroidx/paging/S;->d:I

    .line 2
    .line 3
    return p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 7

    .line 1
    iget v0, p0, Landroidx/paging/S;->b:I

    .line 2
    .line 3
    new-instance v1, Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 6
    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    if-ge v2, v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0, v2}, Landroidx/paging/S;->getItem(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    add-int/lit8 v2, v2, 0x1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v4, 0x0

    .line 22
    const/4 v5, 0x0

    .line 23
    const/4 v2, 0x0

    .line 24
    const/4 v3, 0x0

    .line 25
    const/16 v6, 0x3f

    .line 26
    .line 27
    invoke-static/range {v1 .. v6}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    new-instance v1, Ljava/lang/StringBuilder;

    .line 32
    .line 33
    const-string v2, "[("

    .line 34
    .line 35
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    iget v2, p0, Landroidx/paging/S;->c:I

    .line 39
    .line 40
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v2, " placeholders), "

    .line 44
    .line 45
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    const-string v0, ", ("

    .line 52
    .line 53
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    iget p0, p0, Landroidx/paging/S;->d:I

    .line 57
    .line 58
    const-string v0, " placeholders)]"

    .line 59
    .line 60
    invoke-static {p0, v0, v1}, LG8/m;->b(ILjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    return-object p0
.end method
