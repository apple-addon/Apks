.class public final Landroidx/paging/F;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/paging/F$a;,
        Landroidx/paging/F$b;,
        Landroidx/paging/F$c;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Key:",
        "Ljava/lang/Object;",
        "Value:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:LT4/b0;

.field public final c:LE8/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LE8/h;"
        }
    .end annotation
.end field

.field public final d:LE8/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LE8/h;"
        }
    .end annotation
.end field

.field public final e:LQj/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/g<",
            "Landroidx/paging/W<",
            "TValue;>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Loi/l;LT4/b0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/paging/F;->a:Ljava/lang/Object;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/paging/F;->b:LT4/b0;

    .line 7
    .line 8
    new-instance p1, LE8/h;

    .line 9
    .line 10
    const/4 p2, 0x0

    .line 11
    invoke-direct {p1, p2}, LE8/h;-><init>(I)V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Landroidx/paging/F;->c:LE8/h;

    .line 15
    .line 16
    new-instance p1, LE8/h;

    .line 17
    .line 18
    invoke-direct {p1, p2}, LE8/h;-><init>(I)V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, Landroidx/paging/F;->d:LE8/h;

    .line 22
    .line 23
    new-instance p1, Landroidx/paging/G;

    .line 24
    .line 25
    const/4 p2, 0x0

    .line 26
    invoke-direct {p1, p0, p2}, Landroidx/paging/G;-><init>(Landroidx/paging/F;Lkotlin/coroutines/Continuation;)V

    .line 27
    .line 28
    .line 29
    invoke-static {p1}, LT4/o0;->a(Loi/p;)LQj/g;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    iput-object p1, p0, Landroidx/paging/F;->e:LQj/g;

    .line 34
    .line 35
    return-void
.end method

.method public static final a(Landroidx/paging/F;Landroidx/paging/b0;Lgi/c;)Ljava/lang/Object;
    .locals 9

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    instance-of v0, p2, LT4/I;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    move-object v0, p2

    .line 9
    check-cast v0, LT4/I;

    .line 10
    .line 11
    iget v1, v0, LT4/I;->e:I

    .line 12
    .line 13
    const/high16 v2, -0x80000000

    .line 14
    .line 15
    and-int v3, v1, v2

    .line 16
    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    sub-int/2addr v1, v2

    .line 20
    iput v1, v0, LT4/I;->e:I

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance v0, LT4/I;

    .line 24
    .line 25
    invoke-direct {v0, p0, p2}, LT4/I;-><init>(Landroidx/paging/F;Lgi/c;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    iget-object p2, v0, LT4/I;->c:Ljava/lang/Object;

    .line 29
    .line 30
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 31
    .line 32
    iget v2, v0, LT4/I;->e:I

    .line 33
    .line 34
    const/4 v3, 0x1

    .line 35
    if-eqz v2, :cond_3

    .line 36
    .line 37
    if-ne v2, v3, :cond_2

    .line 38
    .line 39
    iget-object p1, v0, LT4/I;->b:Landroidx/paging/b0;

    .line 40
    .line 41
    iget-object p0, v0, LT4/I;->a:Landroidx/paging/F;

    .line 42
    .line 43
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    :cond_1
    move-object v4, p0

    .line 47
    goto :goto_1

    .line 48
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 51
    .line 52
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p0

    .line 56
    :cond_3
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    iput-object p0, v0, LT4/I;->a:Landroidx/paging/F;

    .line 60
    .line 61
    iput-object p1, v0, LT4/I;->b:Landroidx/paging/b0;

    .line 62
    .line 63
    iput v3, v0, LT4/I;->e:I

    .line 64
    .line 65
    iget-object p2, p0, Landroidx/paging/F;->a:Ljava/lang/Object;

    .line 66
    .line 67
    invoke-interface {p2, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    if-ne p2, v1, :cond_1

    .line 72
    .line 73
    return-object v1

    .line 74
    :goto_1
    check-cast p2, Landroidx/paging/b0;

    .line 75
    .line 76
    instance-of p0, p2, LT4/o;

    .line 77
    .line 78
    if-eqz p0, :cond_4

    .line 79
    .line 80
    move-object p0, p2

    .line 81
    check-cast p0, LT4/o;

    .line 82
    .line 83
    iget-object v0, v4, Landroidx/paging/F;->b:LT4/b0;

    .line 84
    .line 85
    iget v0, v0, LT4/b0;->a:I

    .line 86
    .line 87
    invoke-interface {p0, v0}, LT4/o;->a(I)V

    .line 88
    .line 89
    .line 90
    :cond_4
    if-eq p2, p1, :cond_8

    .line 91
    .line 92
    new-instance v2, LT4/J;

    .line 93
    .line 94
    const-string v7, "invalidate()V"

    .line 95
    .line 96
    const/4 v8, 0x0

    .line 97
    const/4 v3, 0x0

    .line 98
    const-class v5, Landroidx/paging/F;

    .line 99
    .line 100
    const-string v6, "invalidate"

    .line 101
    .line 102
    invoke-direct/range {v2 .. v8}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 106
    .line 107
    .line 108
    iget-object p0, p2, Landroidx/paging/b0;->a:LT4/A;

    .line 109
    .line 110
    invoke-virtual {p0, v2}, LT4/A;->b(Ljava/lang/Object;)V

    .line 111
    .line 112
    .line 113
    if-eqz p1, :cond_5

    .line 114
    .line 115
    new-instance v2, LT4/K;

    .line 116
    .line 117
    const-string v7, "invalidate()V"

    .line 118
    .line 119
    const/4 v8, 0x0

    .line 120
    const/4 v3, 0x0

    .line 121
    const-class v5, Landroidx/paging/F;

    .line 122
    .line 123
    const-string v6, "invalidate"

    .line 124
    .line 125
    invoke-direct/range {v2 .. v8}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 126
    .line 127
    .line 128
    iget-object p0, p1, Landroidx/paging/b0;->a:LT4/A;

    .line 129
    .line 130
    invoke-virtual {p0, v2}, LT4/A;->c(Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    :cond_5
    if-eqz p1, :cond_6

    .line 134
    .line 135
    invoke-virtual {p1}, Landroidx/paging/b0;->c()V

    .line 136
    .line 137
    .line 138
    :cond_6
    sget-object p0, Landroid/os/Build;->ID:Ljava/lang/String;

    .line 139
    .line 140
    if-eqz p0, :cond_7

    .line 141
    .line 142
    const-string p0, "Paging"

    .line 143
    .line 144
    const/4 p1, 0x3

    .line 145
    invoke-static {p0, p1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 146
    .line 147
    .line 148
    move-result p0

    .line 149
    if-eqz p0, :cond_7

    .line 150
    .line 151
    new-instance p0, Ljava/lang/StringBuilder;

    .line 152
    .line 153
    const-string p1, "Generated new PagingSource "

    .line 154
    .line 155
    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object p0

    .line 165
    const-string p1, "message"

    .line 166
    .line 167
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    :cond_7
    return-object p2

    .line 171
    :cond_8
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 172
    .line 173
    const-string p1, "An instance of PagingSource was re-used when Pager expected to create a new\ninstance. Ensure that the pagingSourceFactory passed to Pager always returns a\nnew instance of PagingSource."

    .line 174
    .line 175
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    throw p0
.end method
