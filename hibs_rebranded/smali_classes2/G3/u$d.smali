.class public LG3/u$d;
.super LT3/n;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LG3/u;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "d"
.end annotation


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final g:LG3/u$e;

.field public final h:LS3/c;


# direct methods
.method public constructor <init>(LG3/u$e;)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    sget-object v0, LT3/k;->a:LT3/k;

    invoke-direct {p0, p1, v0}, LG3/u$d;-><init>(LG3/u$e;LS3/c;)V

    return-void
.end method

.method public constructor <init>(LG3/u$e;LS3/c;)V
    .locals 1

    .line 2
    invoke-direct {p0}, LT3/n;-><init>()V

    .line 3
    const-string v0, "Can not pass `null` DefaultTyping"

    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    iput-object p1, p0, LG3/u$d;->g:LG3/u$e;

    .line 4
    const-string p1, "Can not pass `null` PolymorphicTypeValidator"

    invoke-static {p2, p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    iput-object p2, p0, LG3/u$d;->h:LS3/c;

    return-void
.end method

.method public static v(LG3/u$e;LS3/c;)LG3/u$d;
    .locals 1

    .line 1
    new-instance v0, LG3/u$d;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LG3/u$d;-><init>(LG3/u$e;LS3/c;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public d(LG3/f;LG3/j;Ljava/util/Collection;)LS3/e;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/f;",
            "LG3/j;",
            "Ljava/util/Collection<",
            "LS3/b;",
            ">;)",
            "LS3/e;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p2}, LG3/u$d;->w(LG3/j;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-super {p0, p1, p2, p3}, LT3/n;->d(LG3/f;LG3/j;Ljava/util/Collection;)LS3/e;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    :goto_0
    return-object p1
.end method

.method public f(LG3/C;LG3/j;Ljava/util/Collection;)LS3/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/C;",
            "LG3/j;",
            "Ljava/util/Collection<",
            "LS3/b;",
            ">;)",
            "LS3/h;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p2}, LG3/u$d;->w(LG3/j;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-super {p0, p1, p2, p3}, LT3/n;->f(LG3/C;LG3/j;Ljava/util/Collection;)LS3/h;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    :goto_0
    return-object p1
.end method

.method public r(LI3/i;)LS3/c;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/i<",
            "*>;)",
            "LS3/c;"
        }
    .end annotation

    .line 1
    iget-object p1, p0, LG3/u$d;->h:LS3/c;

    .line 2
    .line 3
    return-object p1
.end method

.method public w(LG3/j;)Z
    .locals 5

    .line 1
    invoke-virtual {p1}, LG3/j;->v()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    sget-object v0, LG3/u$c;->a:[I

    .line 10
    .line 11
    iget-object v2, p0, LG3/u$d;->g:LG3/u$e;

    .line 12
    .line 13
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    aget v0, v0, v2

    .line 18
    .line 19
    const-class v2, Lcom/fasterxml/jackson/core/A;

    .line 20
    .line 21
    const/4 v3, 0x1

    .line 22
    if-eq v0, v3, :cond_6

    .line 23
    .line 24
    const/4 v4, 0x2

    .line 25
    if-eq v0, v4, :cond_7

    .line 26
    .line 27
    const/4 v4, 0x3

    .line 28
    if-eq v0, v4, :cond_2

    .line 29
    .line 30
    const/4 v1, 0x4

    .line 31
    if-eq v0, v1, :cond_1

    .line 32
    .line 33
    invoke-virtual {p1}, LG3/j;->X()Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    return p1

    .line 38
    :cond_1
    return v3

    .line 39
    :cond_2
    :goto_0
    invoke-virtual {p1}, LG3/j;->m()Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_3

    .line 44
    .line 45
    invoke-virtual {p1}, LG3/j;->G()LG3/j;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    goto :goto_0

    .line 50
    :cond_3
    :goto_1
    invoke-virtual {p1}, LE3/a;->w()Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-eqz v0, :cond_4

    .line 55
    .line 56
    invoke-virtual {p1}, LG3/j;->Q()LG3/j;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    goto :goto_1

    .line 61
    :cond_4
    invoke-virtual {p1}, LG3/j;->s()Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-nez v0, :cond_5

    .line 66
    .line 67
    invoke-virtual {p1}, LG3/j;->g()Ljava/lang/Class;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-virtual {v2, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    if-nez p1, :cond_5

    .line 76
    .line 77
    const/4 v1, 0x1

    .line 78
    :cond_5
    return v1

    .line 79
    :cond_6
    :goto_2
    invoke-virtual {p1}, LG3/j;->m()Z

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    if-eqz v0, :cond_7

    .line 84
    .line 85
    invoke-virtual {p1}, LG3/j;->G()LG3/j;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    goto :goto_2

    .line 90
    :cond_7
    :goto_3
    invoke-virtual {p1}, LE3/a;->w()Z

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    if-eqz v0, :cond_8

    .line 95
    .line 96
    invoke-virtual {p1}, LG3/j;->Q()LG3/j;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    goto :goto_3

    .line 101
    :cond_8
    invoke-virtual {p1}, LG3/j;->X()Z

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    if-nez v0, :cond_9

    .line 106
    .line 107
    invoke-virtual {p1}, LG3/j;->p()Z

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    if-nez v0, :cond_a

    .line 112
    .line 113
    invoke-virtual {p1}, LG3/j;->g()Ljava/lang/Class;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    invoke-virtual {v2, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 118
    .line 119
    .line 120
    move-result p1

    .line 121
    if-nez p1, :cond_a

    .line 122
    .line 123
    :cond_9
    const/4 v1, 0x1

    .line 124
    :cond_a
    return v1
.end method
