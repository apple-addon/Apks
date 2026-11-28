.class public final Luc/M;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LKc/m;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LKc/m<",
        "Ljava/nio/file/Path;",
        ">;"
    }
.end annotation

.annotation build Luc/s;
.end annotation


# instance fields
.field public final a:Ljava/nio/file/Path;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public final b:[Luc/S;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/nio/file/Path;[Luc/S;)V
    .locals 1
    .param p1    # Ljava/nio/file/Path;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # [Luc/S;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .line 1
    const-string v0, "start"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "options"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Luc/M;->a:Ljava/nio/file/Path;

    .line 15
    .line 16
    iput-object p2, p0, Luc/M;->b:[Luc/S;

    .line 17
    .line 18
    return-void
.end method

.method public static final synthetic c(Luc/M;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Luc/M;->i()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic d(Luc/M;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Luc/M;->j()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic e(Luc/M;)[Ljava/nio/file/LinkOption;
    .locals 0

    .line 1
    invoke-virtual {p0}, Luc/M;->k()[Ljava/nio/file/LinkOption;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic f(Luc/M;)Ljava/nio/file/Path;
    .locals 0

    .line 1
    iget-object p0, p0, Luc/M;->a:Ljava/nio/file/Path;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final g()Ljava/util/Iterator;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Ljava/nio/file/Path;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Luc/M$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Luc/M$a;-><init>(Luc/M;Ljc/d;)V

    .line 5
    .line 6
    .line 7
    invoke-static {v0}, LKc/p;->a(Lyc/p;)Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final h()Ljava/util/Iterator;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Ljava/nio/file/Path;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Luc/M$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Luc/M$b;-><init>(Luc/M;Ljc/d;)V

    .line 5
    .line 6
    .line 7
    invoke-static {v0}, LKc/p;->a(Lyc/p;)Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final i()Z
    .locals 2

    .line 1
    iget-object v0, p0, Luc/M;->b:[Luc/S;

    .line 2
    .line 3
    sget-object v1, Luc/S;->c:Luc/S;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcc/l;->T8([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public iterator()Ljava/util/Iterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Ljava/nio/file/Path;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    invoke-virtual {p0}, Luc/M;->l()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Luc/M;->g()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {p0}, Luc/M;->h()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    :goto_0
    return-object v0
.end method

.method public final j()Z
    .locals 2

    .line 1
    iget-object v0, p0, Luc/M;->b:[Luc/S;

    .line 2
    .line 3
    sget-object v1, Luc/S;->a:Luc/S;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcc/l;->T8([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public final k()[Ljava/nio/file/LinkOption;
    .locals 2

    .line 1
    sget-object v0, Luc/y;->a:Luc/y;

    .line 2
    .line 3
    invoke-virtual {p0}, Luc/M;->i()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-virtual {v0, v1}, Luc/y;->a(Z)[Ljava/nio/file/LinkOption;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final l()Z
    .locals 2

    .line 1
    iget-object v0, p0, Luc/M;->b:[Luc/S;

    .line 2
    .line 3
    sget-object v1, Luc/S;->b:Luc/S;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcc/l;->T8([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public final m(LKc/o;Luc/A;Luc/j;Lyc/l;Ljc/d;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LKc/o<",
            "-",
            "Ljava/nio/file/Path;",
            ">;",
            "Luc/A;",
            "Luc/j;",
            "Lyc/l<",
            "-",
            "Ljava/util/List<",
            "Luc/A;",
            ">;",
            "Lac/T0;",
            ">;",
            "Ljc/d<",
            "-",
            "Lac/T0;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-virtual {p2}, Luc/A;->d()Ljava/nio/file/Path;

    .line 4
    .line 5
    .line 6
    move-result-object v2

    .line 7
    invoke-static {p0}, Luc/M;->e(Luc/M;)[Ljava/nio/file/LinkOption;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    array-length v4, v3

    .line 12
    invoke-static {v3, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    check-cast v3, [Ljava/nio/file/LinkOption;

    .line 17
    .line 18
    array-length v4, v3

    .line 19
    invoke-static {v3, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    check-cast v3, [Ljava/nio/file/LinkOption;

    .line 24
    .line 25
    invoke-static {v2, v3}, Luc/c;->a(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    if-eqz v3, :cond_2

    .line 30
    .line 31
    invoke-static {p2}, Luc/Q;->a(Luc/A;)Z

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    if-nez v3, :cond_1

    .line 36
    .line 37
    invoke-static {p0}, Luc/M;->d(Luc/M;)Z

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    if-eqz v3, :cond_0

    .line 42
    .line 43
    invoke-static {v1}, Lzc/I;->e(I)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1, v2, p5}, LKc/o;->a(Ljava/lang/Object;Ljc/d;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    invoke-static {v0}, Lzc/I;->e(I)V

    .line 50
    .line 51
    .line 52
    :cond_0
    invoke-static {p0}, Luc/M;->e(Luc/M;)[Ljava/nio/file/LinkOption;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    array-length p5, p1

    .line 57
    invoke-static {p1, p5}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    check-cast p1, [Ljava/nio/file/LinkOption;

    .line 62
    .line 63
    array-length p5, p1

    .line 64
    invoke-static {p1, p5}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    check-cast p1, [Ljava/nio/file/LinkOption;

    .line 69
    .line 70
    invoke-static {v2, p1}, Luc/c;->a(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    if-eqz p1, :cond_3

    .line 75
    .line 76
    invoke-virtual {p3, p2}, Luc/j;->c(Luc/A;)Ljava/util/List;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-interface {p4, p1}, Lyc/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_1
    invoke-static {}, Luc/L;->a()V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    invoke-static {p1}, Luc/K;->a(Ljava/lang/String;)Ljava/nio/file/FileSystemLoopException;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    throw p1

    .line 96
    :cond_2
    invoke-static {}, Luc/d;->a()Ljava/nio/file/LinkOption;

    .line 97
    .line 98
    .line 99
    move-result-object p2

    .line 100
    new-array p3, v0, [Ljava/nio/file/LinkOption;

    .line 101
    .line 102
    aput-object p2, p3, v1

    .line 103
    .line 104
    invoke-static {p3, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object p2

    .line 108
    check-cast p2, [Ljava/nio/file/LinkOption;

    .line 109
    .line 110
    invoke-static {v2, p2}, Luc/J;->a(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 111
    .line 112
    .line 113
    move-result p2

    .line 114
    if-eqz p2, :cond_3

    .line 115
    .line 116
    invoke-static {v1}, Lzc/I;->e(I)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {p1, v2, p5}, LKc/o;->a(Ljava/lang/Object;Ljc/d;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    invoke-static {v0}, Lzc/I;->e(I)V

    .line 123
    .line 124
    .line 125
    sget-object p1, Lac/T0;->a:Lac/T0;

    .line 126
    .line 127
    return-object p1

    .line 128
    :cond_3
    :goto_0
    sget-object p1, Lac/T0;->a:Lac/T0;

    .line 129
    .line 130
    return-object p1
.end method
