.class public final Lhk/V;
.super Lde/f;
.source "MusicApp"

# interfaces
.implements Lgk/p;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lhk/V$a;
    }
.end annotation


# instance fields
.field public final b:Lhk/o;

.field public final c:Lgk/c;

.field public final d:Lhk/a0;

.field public final e:[Lgk/p;

.field public final f:Lik/c;

.field public final g:Lgk/i;

.field public h:Z

.field public j:Ljava/lang/String;

.field public k:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lhk/o;Lgk/c;Lhk/a0;[Lgk/p;)V
    .locals 1

    .line 1
    const-string v0, "composer"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "json"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/16 v0, 0x10

    .line 12
    .line 13
    invoke-direct {p0, v0}, Lde/f;-><init>(I)V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Lhk/V;->b:Lhk/o;

    .line 17
    .line 18
    iput-object p2, p0, Lhk/V;->c:Lgk/c;

    .line 19
    .line 20
    iput-object p3, p0, Lhk/V;->d:Lhk/a0;

    .line 21
    .line 22
    iput-object p4, p0, Lhk/V;->e:[Lgk/p;

    .line 23
    .line 24
    iget-object p1, p2, Lgk/c;->b:Lik/c;

    .line 25
    .line 26
    iput-object p1, p0, Lhk/V;->f:Lik/c;

    .line 27
    .line 28
    iget-object p1, p2, Lgk/c;->a:Lgk/i;

    .line 29
    .line 30
    iput-object p1, p0, Lhk/V;->g:Lgk/i;

    .line 31
    .line 32
    invoke-virtual {p3}, Ljava/lang/Enum;->ordinal()I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-eqz p4, :cond_1

    .line 37
    .line 38
    aget-object p2, p4, p1

    .line 39
    .line 40
    if-nez p2, :cond_0

    .line 41
    .line 42
    if-eq p2, p0, :cond_1

    .line 43
    .line 44
    :cond_0
    aput-object p0, p4, p1

    .line 45
    .line 46
    :cond_1
    return-void
.end method


# virtual methods
.method public final D0(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lhk/V;->b:Lhk/o;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lhk/o;->j(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final E(Lgk/l;)V
    .locals 1

    .line 1
    const-string v0, "element"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lhk/V;->j:Ljava/lang/String;

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    instance-of v0, p1, Lgk/y;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object p0, p0, Lhk/V;->k:Ljava/lang/String;

    .line 16
    .line 17
    invoke-static {p1, p0}, Lhk/S;->d(Lgk/l;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const/4 p0, 0x0

    .line 21
    throw p0

    .line 22
    :cond_1
    :goto_0
    sget-object v0, Lgk/n;->a:Lgk/n;

    .line 23
    .line 24
    invoke-virtual {p0, v0, p1}, Lhk/V;->P(Lbk/j;Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final G(Ldk/e;I)V
    .locals 1

    .line 1
    const-string v0, "enumDescriptor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, p2}, Ldk/e;->e(I)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1}, Lhk/V;->D0(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final H(Ldk/e;)Lek/d;
    .locals 5

    .line 1
    const-string v0, "descriptor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lhk/W;->a(Ldk/e;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    iget-object v1, p0, Lhk/V;->d:Lhk/a0;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    iget-object v3, p0, Lhk/V;->c:Lgk/c;

    .line 14
    .line 15
    iget-object v4, p0, Lhk/V;->b:Lhk/o;

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    instance-of p1, v4, Lhk/q;

    .line 20
    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget-object p1, v4, Lhk/o;->a:Lhk/H;

    .line 25
    .line 26
    iget-boolean p0, p0, Lhk/V;->h:Z

    .line 27
    .line 28
    new-instance v4, Lhk/q;

    .line 29
    .line 30
    invoke-direct {v4, p1, p0}, Lhk/q;-><init>(Lhk/H;Z)V

    .line 31
    .line 32
    .line 33
    :goto_0
    new-instance p0, Lhk/V;

    .line 34
    .line 35
    invoke-direct {p0, v4, v3, v1, v2}, Lhk/V;-><init>(Lhk/o;Lgk/c;Lhk/a0;[Lgk/p;)V

    .line 36
    .line 37
    .line 38
    return-object p0

    .line 39
    :cond_1
    invoke-interface {p1}, Ldk/e;->isInline()Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_3

    .line 44
    .line 45
    sget-object v0, Lgk/m;->a:Lfk/F;

    .line 46
    .line 47
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-eqz v0, :cond_3

    .line 52
    .line 53
    instance-of p1, v4, Lhk/p;

    .line 54
    .line 55
    if-eqz p1, :cond_2

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_2
    iget-object p1, v4, Lhk/o;->a:Lhk/H;

    .line 59
    .line 60
    iget-boolean p0, p0, Lhk/V;->h:Z

    .line 61
    .line 62
    new-instance v4, Lhk/p;

    .line 63
    .line 64
    invoke-direct {v4, p1, p0}, Lhk/p;-><init>(Lhk/H;Z)V

    .line 65
    .line 66
    .line 67
    :goto_1
    new-instance p0, Lhk/V;

    .line 68
    .line 69
    invoke-direct {p0, v4, v3, v1, v2}, Lhk/V;-><init>(Lhk/o;Lgk/c;Lhk/a0;[Lgk/p;)V

    .line 70
    .line 71
    .line 72
    return-object p0

    .line 73
    :cond_3
    iget-object v0, p0, Lhk/V;->j:Ljava/lang/String;

    .line 74
    .line 75
    if-eqz v0, :cond_4

    .line 76
    .line 77
    invoke-interface {p1}, Ldk/e;->h()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    iput-object p1, p0, Lhk/V;->k:Ljava/lang/String;

    .line 82
    .line 83
    :cond_4
    return-object p0
.end method

.method public final M0(Ldk/e;I)V
    .locals 7

    .line 1
    const-string v0, "descriptor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lhk/V$a;->a:[I

    .line 7
    .line 8
    iget-object v1, p0, Lhk/V;->d:Lhk/a0;

    .line 9
    .line 10
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    aget v0, v0, v1

    .line 15
    .line 16
    const/16 v1, 0x2c

    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    iget-object v3, p0, Lhk/V;->b:Lhk/o;

    .line 20
    .line 21
    if-eq v0, v2, :cond_7

    .line 22
    .line 23
    const/16 v4, 0x3a

    .line 24
    .line 25
    const/4 v5, 0x0

    .line 26
    const/4 v6, 0x2

    .line 27
    if-eq v0, v6, :cond_4

    .line 28
    .line 29
    const/4 v6, 0x3

    .line 30
    if-eq v0, v6, :cond_1

    .line 31
    .line 32
    iget-boolean v0, v3, Lhk/o;->b:Z

    .line 33
    .line 34
    if-nez v0, :cond_0

    .line 35
    .line 36
    invoke-virtual {v3, v1}, Lhk/o;->e(C)V

    .line 37
    .line 38
    .line 39
    :cond_0
    invoke-virtual {v3}, Lhk/o;->b()V

    .line 40
    .line 41
    .line 42
    const-string v0, "json"

    .line 43
    .line 44
    iget-object v1, p0, Lhk/V;->c:Lgk/c;

    .line 45
    .line 46
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    invoke-static {p1, v1}, Lhk/B;->d(Ldk/e;Lgk/c;)V

    .line 50
    .line 51
    .line 52
    invoke-interface {p1, p2}, Ldk/e;->e(I)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-virtual {p0, p1}, Lhk/V;->D0(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v3, v4}, Lhk/o;->e(C)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v3}, Lhk/o;->k()V

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :cond_1
    if-nez p2, :cond_2

    .line 67
    .line 68
    iput-boolean v2, p0, Lhk/V;->h:Z

    .line 69
    .line 70
    :cond_2
    if-ne p2, v2, :cond_3

    .line 71
    .line 72
    invoke-virtual {v3, v1}, Lhk/o;->e(C)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v3}, Lhk/o;->k()V

    .line 76
    .line 77
    .line 78
    iput-boolean v5, p0, Lhk/V;->h:Z

    .line 79
    .line 80
    :cond_3
    return-void

    .line 81
    :cond_4
    iget-boolean p1, v3, Lhk/o;->b:Z

    .line 82
    .line 83
    if-nez p1, :cond_6

    .line 84
    .line 85
    rem-int/2addr p2, v6

    .line 86
    if-nez p2, :cond_5

    .line 87
    .line 88
    invoke-virtual {v3, v1}, Lhk/o;->e(C)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v3}, Lhk/o;->b()V

    .line 92
    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_5
    invoke-virtual {v3, v4}, Lhk/o;->e(C)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v3}, Lhk/o;->k()V

    .line 99
    .line 100
    .line 101
    move v2, v5

    .line 102
    :goto_0
    iput-boolean v2, p0, Lhk/V;->h:Z

    .line 103
    .line 104
    return-void

    .line 105
    :cond_6
    iput-boolean v2, p0, Lhk/V;->h:Z

    .line 106
    .line 107
    invoke-virtual {v3}, Lhk/o;->b()V

    .line 108
    .line 109
    .line 110
    return-void

    .line 111
    :cond_7
    iget-boolean p0, v3, Lhk/o;->b:Z

    .line 112
    .line 113
    if-nez p0, :cond_8

    .line 114
    .line 115
    invoke-virtual {v3, v1}, Lhk/o;->e(C)V

    .line 116
    .line 117
    .line 118
    :cond_8
    invoke-virtual {v3}, Lhk/o;->b()V

    .line 119
    .line 120
    .line 121
    return-void
.end method

.method public final P(Lbk/j;Ljava/lang/Object;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lbk/j<",
            "-TT;>;TT;)V"
        }
    .end annotation

    .line 1
    const-string v0, "serializer"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lhk/V;->c:Lgk/c;

    .line 7
    .line 8
    iget-object v1, v0, Lgk/c;->a:Lgk/i;

    .line 9
    .line 10
    instance-of v2, p1, Lfk/b;

    .line 11
    .line 12
    if-eqz v2, :cond_0

    .line 13
    .line 14
    iget-object v1, v1, Lgk/i;->j:Lgk/a;

    .line 15
    .line 16
    sget-object v3, Lgk/a;->NONE:Lgk/a;

    .line 17
    .line 18
    if-eq v1, v3, :cond_3

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-object v1, v1, Lgk/i;->j:Lgk/a;

    .line 22
    .line 23
    sget-object v3, Lhk/S$a;->a:[I

    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    aget v1, v3, v1

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eq v1, v3, :cond_3

    .line 33
    .line 34
    const/4 v3, 0x2

    .line 35
    if-eq v1, v3, :cond_3

    .line 36
    .line 37
    const/4 v3, 0x3

    .line 38
    if-ne v1, v3, :cond_2

    .line 39
    .line 40
    invoke-interface {p1}, Lbk/j;->getDescriptor()Ldk/e;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-interface {v1}, Ldk/e;->getKind()Ldk/i;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    sget-object v3, Ldk/j$a;->a:Ldk/j$a;

    .line 49
    .line 50
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    if-nez v3, :cond_1

    .line 55
    .line 56
    sget-object v3, Ldk/j$d;->a:Ldk/j$d;

    .line 57
    .line 58
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    if-eqz v1, :cond_3

    .line 63
    .line 64
    :cond_1
    :goto_0
    invoke-interface {p1}, Lbk/j;->getDescriptor()Ldk/e;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-static {v1, v0}, Lhk/S;->c(Ldk/e;Lgk/c;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    goto :goto_1

    .line 73
    :cond_2
    new-instance p0, Lai/n;

    .line 74
    .line 75
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 76
    .line 77
    .line 78
    throw p0

    .line 79
    :cond_3
    const/4 v0, 0x0

    .line 80
    :goto_1
    if-eqz v2, :cond_6

    .line 81
    .line 82
    move-object v1, p1

    .line 83
    check-cast v1, Lfk/b;

    .line 84
    .line 85
    if-eqz p2, :cond_5

    .line 86
    .line 87
    invoke-static {v1, p0, p2}, LD0/n;->e(Lfk/b;Lek/d;Ljava/lang/Object;)Lbk/j;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    if-eqz v0, :cond_4

    .line 92
    .line 93
    invoke-static {p1, v1, v0}, Lhk/S;->a(Lbk/j;Lbk/j;Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    invoke-interface {v1}, Lbk/j;->getDescriptor()Ldk/e;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    invoke-interface {p1}, Ldk/e;->getKind()Ldk/i;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    invoke-static {p1}, Lhk/S;->b(Ldk/i;)V

    .line 105
    .line 106
    .line 107
    :cond_4
    move-object p1, v1

    .line 108
    goto :goto_2

    .line 109
    :cond_5
    new-instance p0, Ljava/lang/StringBuilder;

    .line 110
    .line 111
    const-string p1, "Value for serializer "

    .line 112
    .line 113
    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    invoke-interface {v1}, Lbk/j;->getDescriptor()Ldk/e;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    const-string p1, " should always be non-null. Please report issue to the kotlinx.serialization tracker."

    .line 124
    .line 125
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object p0

    .line 132
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 133
    .line 134
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object p0

    .line 138
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    throw p1

    .line 142
    :cond_6
    :goto_2
    if-eqz v0, :cond_7

    .line 143
    .line 144
    invoke-interface {p1}, Lbk/j;->getDescriptor()Ldk/e;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    invoke-interface {v1}, Ldk/e;->h()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    iput-object v0, p0, Lhk/V;->j:Ljava/lang/String;

    .line 153
    .line 154
    iput-object v1, p0, Lhk/V;->k:Ljava/lang/String;

    .line 155
    .line 156
    :cond_7
    invoke-interface {p1, p0, p2}, Lbk/j;->serialize(Lek/d;Ljava/lang/Object;)V

    .line 157
    .line 158
    .line 159
    return-void
.end method

.method public final T(J)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lhk/V;->h:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p1}, Lhk/V;->D0(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget-object p0, p0, Lhk/V;->b:Lhk/o;

    .line 14
    .line 15
    invoke-virtual {p0, p1, p2}, Lhk/o;->g(J)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ldk/e;",
            "I",
            "Lbk/j<",
            "-TT;>;TT;)V"
        }
    .end annotation

    .line 1
    const-string v0, "descriptor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "serializer"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    if-nez p4, :cond_1

    .line 12
    .line 13
    iget-object v0, p0, Lhk/V;->g:Lgk/i;

    .line 14
    .line 15
    iget-boolean v0, v0, Lgk/i;->e:Z

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    return-void

    .line 21
    :cond_1
    :goto_0
    invoke-super {p0, p1, p2, p3, p4}, Lde/f;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final a()Lde/f;
    .locals 0

    .line 1
    iget-object p0, p0, Lhk/V;->f:Lik/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b0()V
    .locals 1

    .line 1
    iget-object p0, p0, Lhk/V;->b:Lhk/o;

    .line 2
    .line 3
    const-string v0, "null"

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Lhk/o;->h(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final c(Ldk/e;)V
    .locals 1

    .line 1
    const-string v0, "descriptor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lhk/V;->d:Lhk/a0;

    .line 7
    .line 8
    iget-char v0, p1, Lhk/a0;->end:C

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object p0, p0, Lhk/V;->b:Lhk/o;

    .line 13
    .line 14
    invoke-virtual {p0}, Lhk/o;->l()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Lhk/o;->c()V

    .line 18
    .line 19
    .line 20
    iget-char p1, p1, Lhk/a0;->end:C

    .line 21
    .line 22
    invoke-virtual {p0, p1}, Lhk/o;->e(C)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public final e(Ldk/e;)Lek/b;
    .locals 5

    .line 1
    const-string v0, "descriptor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lhk/V;->c:Lgk/c;

    .line 7
    .line 8
    invoke-static {p1, v0}, Lhk/b0;->b(Ldk/e;Lgk/c;)Lhk/a0;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    iget-char v2, v1, Lhk/a0;->begin:C

    .line 13
    .line 14
    iget-object v3, p0, Lhk/V;->b:Lhk/o;

    .line 15
    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    invoke-virtual {v3, v2}, Lhk/o;->e(C)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v3}, Lhk/o;->a()V

    .line 22
    .line 23
    .line 24
    :cond_0
    iget-object v2, p0, Lhk/V;->j:Ljava/lang/String;

    .line 25
    .line 26
    if-eqz v2, :cond_2

    .line 27
    .line 28
    iget-object v4, p0, Lhk/V;->k:Ljava/lang/String;

    .line 29
    .line 30
    if-nez v4, :cond_1

    .line 31
    .line 32
    invoke-interface {p1}, Ldk/e;->h()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    :cond_1
    invoke-virtual {v3}, Lhk/o;->b()V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0, v2}, Lhk/V;->D0(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    const/16 p1, 0x3a

    .line 43
    .line 44
    invoke-virtual {v3, p1}, Lhk/o;->e(C)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v3}, Lhk/o;->k()V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0, v4}, Lhk/V;->D0(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    const/4 p1, 0x0

    .line 54
    iput-object p1, p0, Lhk/V;->j:Ljava/lang/String;

    .line 55
    .line 56
    iput-object p1, p0, Lhk/V;->k:Ljava/lang/String;

    .line 57
    .line 58
    :cond_2
    iget-object p1, p0, Lhk/V;->d:Lhk/a0;

    .line 59
    .line 60
    if-ne p1, v1, :cond_3

    .line 61
    .line 62
    return-object p0

    .line 63
    :cond_3
    iget-object p0, p0, Lhk/V;->e:[Lgk/p;

    .line 64
    .line 65
    if-eqz p0, :cond_4

    .line 66
    .line 67
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 68
    .line 69
    .line 70
    move-result p1

    .line 71
    aget-object p1, p0, p1

    .line 72
    .line 73
    if-eqz p1, :cond_4

    .line 74
    .line 75
    return-object p1

    .line 76
    :cond_4
    new-instance p1, Lhk/V;

    .line 77
    .line 78
    invoke-direct {p1, v3, v0, v1, p0}, Lhk/V;-><init>(Lhk/o;Lgk/c;Lhk/a0;[Lgk/p;)V

    .line 79
    .line 80
    .line 81
    return-object p1
.end method

.method public final f0(S)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lhk/V;->h:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p1}, Lhk/V;->D0(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget-object p0, p0, Lhk/V;->b:Lhk/o;

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Lhk/o;->i(S)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final g()Lgk/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lhk/V;->c:Lgk/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public final h0(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lhk/V;->h:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p1}, Lhk/V;->D0(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget-object p0, p0, Lhk/V;->b:Lhk/o;

    .line 14
    .line 15
    iget-object p0, p0, Lhk/o;->a:Lhk/H;

    .line 16
    .line 17
    invoke-static {p1}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p0, p1}, Lhk/H;->b(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final k0(F)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lhk/V;->h:Z

    .line 2
    .line 3
    iget-object v1, p0, Lhk/V;->b:Lhk/o;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {p1}, Ljava/lang/String;->valueOf(F)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p0, v0}, Lhk/V;->D0(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object p0, v1, Lhk/o;->a:Lhk/H;

    .line 16
    .line 17
    invoke-static {p1}, Ljava/lang/String;->valueOf(F)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {p0, v0}, Lhk/H;->b(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    :goto_0
    invoke-static {p1}, Ljava/lang/Float;->isInfinite(F)Z

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    if-nez p0, :cond_1

    .line 29
    .line 30
    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    if-nez p0, :cond_1

    .line 35
    .line 36
    return-void

    .line 37
    :cond_1
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    iget-object p1, v1, Lhk/o;->a:Lhk/H;

    .line 42
    .line 43
    invoke-virtual {p1}, Lhk/H;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-static {p1, p0}, LO1/q;->b(Ljava/lang/String;Ljava/lang/Number;)Lhk/w;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    throw p0
.end method

.method public final l0(C)V
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lhk/V;->D0(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final r(D)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lhk/V;->h:Z

    .line 2
    .line 3
    iget-object v1, p0, Lhk/V;->b:Lhk/o;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(D)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p0, v0}, Lhk/V;->D0(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object p0, v1, Lhk/o;->a:Lhk/H;

    .line 16
    .line 17
    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(D)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {p0, v0}, Lhk/H;->b(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    :goto_0
    invoke-static {p1, p2}, Ljava/lang/Double;->isInfinite(D)Z

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    if-nez p0, :cond_1

    .line 29
    .line 30
    invoke-static {p1, p2}, Ljava/lang/Double;->isNaN(D)Z

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    if-nez p0, :cond_1

    .line 35
    .line 36
    return-void

    .line 37
    :cond_1
    invoke-static {p1, p2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    iget-object p1, v1, Lhk/o;->a:Lhk/H;

    .line 42
    .line 43
    invoke-virtual {p1}, Lhk/H;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-static {p1, p0}, LO1/q;->b(Ljava/lang/String;Ljava/lang/Number;)Lhk/w;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    throw p0
.end method

.method public final u0(Ldk/e;)Z
    .locals 1

    .line 1
    const-string v0, "descriptor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lhk/V;->g:Lgk/i;

    .line 7
    .line 8
    iget-boolean p0, p0, Lgk/i;->a:Z

    .line 9
    .line 10
    return p0
.end method

.method public final w(B)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lhk/V;->h:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p1}, Lhk/V;->D0(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget-object p0, p0, Lhk/V;->b:Lhk/o;

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Lhk/o;->d(B)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final x0(I)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lhk/V;->h:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p1}, Lhk/V;->D0(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget-object p0, p0, Lhk/V;->b:Lhk/o;

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Lhk/o;->f(I)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
