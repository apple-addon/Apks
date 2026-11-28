.class public abstract LTf/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/Iterator;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LTf/b$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Ljava/util/Iterator<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public a:LTf/b$b;

.field public b:Ljava/lang/String;


# virtual methods
.method public final hasNext()Z
    .locals 9

    .line 1
    iget-object v0, p0, LTf/b;->a:LTf/b$b;

    .line 2
    .line 3
    sget-object v1, LTf/b$b;->FAILED:LTf/b$b;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eq v0, v1, :cond_0

    .line 8
    .line 9
    move v0, v3

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v0, v2

    .line 12
    :goto_0
    invoke-static {v0}, LF3/m;->y(Z)V

    .line 13
    .line 14
    .line 15
    sget-object v0, LTf/b$a;->a:[I

    .line 16
    .line 17
    iget-object v4, p0, LTf/b;->a:LTf/b$b;

    .line 18
    .line 19
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 20
    .line 21
    .line 22
    move-result v4

    .line 23
    aget v0, v0, v4

    .line 24
    .line 25
    if-eq v0, v3, :cond_a

    .line 26
    .line 27
    const/4 v4, 0x2

    .line 28
    if-eq v0, v4, :cond_9

    .line 29
    .line 30
    iput-object v1, p0, LTf/b;->a:LTf/b$b;

    .line 31
    .line 32
    move-object v0, p0

    .line 33
    check-cast v0, LTf/q$b;

    .line 34
    .line 35
    iget v1, v0, LTf/q$b;->e:I

    .line 36
    .line 37
    :cond_1
    :goto_1
    iget v4, v0, LTf/q$b;->e:I

    .line 38
    .line 39
    const/4 v5, -0x1

    .line 40
    if-eq v4, v5, :cond_8

    .line 41
    .line 42
    invoke-virtual {v0, v4}, LTf/q$b;->b(I)I

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    iget-object v6, v0, LTf/q$b;->c:Ljava/lang/CharSequence;

    .line 47
    .line 48
    if-ne v4, v5, :cond_2

    .line 49
    .line 50
    invoke-interface {v6}, Ljava/lang/CharSequence;->length()I

    .line 51
    .line 52
    .line 53
    move-result v4

    .line 54
    iput v5, v0, LTf/q$b;->e:I

    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_2
    invoke-virtual {v0, v4}, LTf/q$b;->a(I)I

    .line 58
    .line 59
    .line 60
    move-result v7

    .line 61
    iput v7, v0, LTf/q$b;->e:I

    .line 62
    .line 63
    :goto_2
    iget v7, v0, LTf/q$b;->e:I

    .line 64
    .line 65
    if-ne v7, v1, :cond_3

    .line 66
    .line 67
    add-int/lit8 v7, v7, 0x1

    .line 68
    .line 69
    iput v7, v0, LTf/q$b;->e:I

    .line 70
    .line 71
    invoke-interface {v6}, Ljava/lang/CharSequence;->length()I

    .line 72
    .line 73
    .line 74
    move-result v4

    .line 75
    if-le v7, v4, :cond_1

    .line 76
    .line 77
    iput v5, v0, LTf/q$b;->e:I

    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_3
    iget-object v7, v0, LTf/q$b;->d:LTf/c$m;

    .line 81
    .line 82
    if-ge v1, v4, :cond_4

    .line 83
    .line 84
    invoke-interface {v6, v1}, Ljava/lang/CharSequence;->charAt(I)C

    .line 85
    .line 86
    .line 87
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 88
    .line 89
    .line 90
    :cond_4
    if-le v4, v1, :cond_5

    .line 91
    .line 92
    add-int/lit8 v8, v4, -0x1

    .line 93
    .line 94
    invoke-interface {v6, v8}, Ljava/lang/CharSequence;->charAt(I)C

    .line 95
    .line 96
    .line 97
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 98
    .line 99
    .line 100
    :cond_5
    iget v8, v0, LTf/q$b;->f:I

    .line 101
    .line 102
    if-ne v8, v3, :cond_6

    .line 103
    .line 104
    invoke-interface {v6}, Ljava/lang/CharSequence;->length()I

    .line 105
    .line 106
    .line 107
    move-result v4

    .line 108
    iput v5, v0, LTf/q$b;->e:I

    .line 109
    .line 110
    if-le v4, v1, :cond_7

    .line 111
    .line 112
    add-int/lit8 v0, v4, -0x1

    .line 113
    .line 114
    invoke-interface {v6, v0}, Ljava/lang/CharSequence;->charAt(I)C

    .line 115
    .line 116
    .line 117
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 118
    .line 119
    .line 120
    goto :goto_3

    .line 121
    :cond_6
    sub-int/2addr v8, v3

    .line 122
    iput v8, v0, LTf/q$b;->f:I

    .line 123
    .line 124
    :cond_7
    :goto_3
    invoke-interface {v6, v1, v4}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    invoke-interface {v0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    goto :goto_4

    .line 133
    :cond_8
    sget-object v1, LTf/b$b;->DONE:LTf/b$b;

    .line 134
    .line 135
    iput-object v1, v0, LTf/b;->a:LTf/b$b;

    .line 136
    .line 137
    const/4 v0, 0x0

    .line 138
    :goto_4
    iput-object v0, p0, LTf/b;->b:Ljava/lang/String;

    .line 139
    .line 140
    iget-object v0, p0, LTf/b;->a:LTf/b$b;

    .line 141
    .line 142
    sget-object v1, LTf/b$b;->DONE:LTf/b$b;

    .line 143
    .line 144
    if-eq v0, v1, :cond_a

    .line 145
    .line 146
    sget-object v0, LTf/b$b;->READY:LTf/b$b;

    .line 147
    .line 148
    iput-object v0, p0, LTf/b;->a:LTf/b$b;

    .line 149
    .line 150
    :cond_9
    return v3

    .line 151
    :cond_a
    return v2
.end method

.method public final next()Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LTf/b;->hasNext()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    sget-object v0, LTf/b$b;->NOT_READY:LTf/b$b;

    .line 8
    .line 9
    iput-object v0, p0, LTf/b;->a:LTf/b$b;

    .line 10
    .line 11
    iget-object v0, p0, LTf/b;->b:Ljava/lang/String;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    iput-object v1, p0, LTf/b;->b:Ljava/lang/String;

    .line 15
    .line 16
    return-object v0

    .line 17
    :cond_0
    new-instance p0, Ljava/util/NoSuchElementException;

    .line 18
    .line 19
    invoke-direct {p0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 20
    .line 21
    .line 22
    throw p0
.end method

.method public final remove()V
    .locals 0

    .line 1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method
