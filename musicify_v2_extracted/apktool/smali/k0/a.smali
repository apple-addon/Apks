.class public final Lk0/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Appendable;


# instance fields
.field public final a:Ll0/D0;

.field public final b:Ll0/E0;

.field public c:Ll0/n;

.field public d:J

.field public e:Lz1/W;

.field public f:LB0/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LB0/c<",
            "Lz1/c$d<",
            "Lz1/c$a;",
            ">;>;"
        }
    .end annotation
.end field

.field public g:Lkotlin/Pair;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/Pair<",
            "Lk0/g;",
            "Lz1/W;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lk0/b;Ll0/n;Ll0/D0;I)V
    .locals 2

    .line 1
    and-int/lit8 v0, p4, 0x2

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    move-object p2, v1

    .line 7
    :cond_0
    and-int/lit8 p4, p4, 0x8

    .line 8
    .line 9
    if-eqz p4, :cond_1

    .line 10
    .line 11
    move-object p3, v1

    .line 12
    :cond_1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object p3, p0, Lk0/a;->a:Ll0/D0;

    .line 16
    .line 17
    new-instance p3, Ll0/E0;

    .line 18
    .line 19
    invoke-direct {p3}, Ljava/lang/Object;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object p1, p3, Ll0/E0;->a:Ljava/lang/CharSequence;

    .line 23
    .line 24
    const/4 p4, -0x1

    .line 25
    iput p4, p3, Ll0/E0;->c:I

    .line 26
    .line 27
    iput p4, p3, Ll0/E0;->d:I

    .line 28
    .line 29
    iput-object p3, p0, Lk0/a;->b:Ll0/E0;

    .line 30
    .line 31
    if-eqz p2, :cond_2

    .line 32
    .line 33
    new-instance p3, Ll0/n;

    .line 34
    .line 35
    invoke-direct {p3, p2}, Ll0/n;-><init>(Ll0/n;)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_2
    move-object p3, v1

    .line 40
    :goto_0
    iput-object p3, p0, Lk0/a;->c:Ll0/n;

    .line 41
    .line 42
    iget-wide p2, p1, Lk0/b;->d:J

    .line 43
    .line 44
    iput-wide p2, p0, Lk0/a;->d:J

    .line 45
    .line 46
    iget-object p2, p1, Lk0/b;->e:Lz1/W;

    .line 47
    .line 48
    iput-object p2, p0, Lk0/a;->e:Lz1/W;

    .line 49
    .line 50
    iget-object p1, p1, Lk0/b;->a:Ljava/util/List;

    .line 51
    .line 52
    move-object p2, p1

    .line 53
    check-cast p2, Ljava/util/Collection;

    .line 54
    .line 55
    if-eqz p2, :cond_5

    .line 56
    .line 57
    invoke-interface {p2}, Ljava/util/Collection;->isEmpty()Z

    .line 58
    .line 59
    .line 60
    move-result p2

    .line 61
    if-eqz p2, :cond_3

    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_3
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 65
    .line 66
    .line 67
    move-result p2

    .line 68
    new-array p3, p2, [Lz1/c$d;

    .line 69
    .line 70
    const/4 p4, 0x0

    .line 71
    :goto_1
    if-ge p4, p2, :cond_4

    .line 72
    .line 73
    invoke-interface {p1, p4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    check-cast v0, Lz1/c$d;

    .line 78
    .line 79
    aput-object v0, p3, p4

    .line 80
    .line 81
    add-int/lit8 p4, p4, 0x1

    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_4
    new-instance v1, LB0/c;

    .line 85
    .line 86
    invoke-direct {v1, p2, p3}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    :cond_5
    :goto_2
    iput-object v1, p0, Lk0/a;->f:LB0/c;

    .line 90
    .line 91
    return-void
.end method

.method public static g(Lk0/a;JLz1/W;I)Lk0/b;
    .locals 9

    .line 1
    and-int/lit8 v0, p4, 0x1

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-wide p1, p0, Lk0/a;->d:J

    .line 6
    .line 7
    :cond_0
    move-wide v2, p1

    .line 8
    and-int/lit8 p1, p4, 0x2

    .line 9
    .line 10
    if-eqz p1, :cond_1

    .line 11
    .line 12
    iget-object p3, p0, Lk0/a;->e:Lz1/W;

    .line 13
    .line 14
    :cond_1
    move-object v4, p3

    .line 15
    iget-object p1, p0, Lk0/a;->f:LB0/c;

    .line 16
    .line 17
    const/4 p2, 0x0

    .line 18
    if-eqz p1, :cond_2

    .line 19
    .line 20
    invoke-virtual {p1}, LB0/c;->n()Ljava/util/List;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 25
    .line 26
    .line 27
    move-result p3

    .line 28
    if-nez p3, :cond_2

    .line 29
    .line 30
    move-object v6, p1

    .line 31
    goto :goto_0

    .line 32
    :cond_2
    move-object v6, p2

    .line 33
    :goto_0
    new-instance v0, Lk0/b;

    .line 34
    .line 35
    iget-object p0, p0, Lk0/a;->b:Ll0/E0;

    .line 36
    .line 37
    invoke-virtual {p0}, Ll0/E0;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    const/4 v5, 0x0

    .line 42
    const/16 v8, 0x8

    .line 43
    .line 44
    const/4 v7, 0x0

    .line 45
    invoke-direct/range {v0 .. v8}, Lk0/b;-><init>(Ljava/lang/CharSequence;JLz1/W;Lkotlin/Pair;Ljava/util/List;Ljava/util/List;I)V

    .line 46
    .line 47
    .line 48
    return-object v0
.end method


# virtual methods
.method public final a()Ll0/n;
    .locals 2

    .line 1
    iget-object v0, p0, Lk0/a;->c:Ll0/n;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ll0/n;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-direct {v0, v1}, Ll0/n;-><init>(Ll0/n;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lk0/a;->c:Ll0/n;

    .line 12
    .line 13
    :cond_0
    return-object v0
.end method

.method public final append(C)Ljava/lang/Appendable;
    .locals 4

    .line 1
    iget-object v0, p0, Lk0/a;->b:Ll0/E0;

    invoke-virtual {v0}, Ll0/E0;->length()I

    move-result v1

    invoke-virtual {v0}, Ll0/E0;->length()I

    move-result v2

    const/4 v3, 0x1

    .line 2
    invoke-virtual {p0, v1, v2, v3}, Lk0/a;->b(III)V

    .line 3
    invoke-virtual {v0}, Ll0/E0;->length()I

    move-result v1

    invoke-virtual {v0}, Ll0/E0;->length()I

    move-result v2

    invoke-static {p1}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, v1, v2, p1}, Ll0/E0;->b(Ll0/E0;IILjava/lang/CharSequence;)V

    return-object p0
.end method

.method public final append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;
    .locals 4

    if-eqz p1, :cond_0

    .line 4
    iget-object v0, p0, Lk0/a;->b:Ll0/E0;

    invoke-virtual {v0}, Ll0/E0;->length()I

    move-result v1

    invoke-virtual {v0}, Ll0/E0;->length()I

    move-result v2

    .line 5
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result v3

    invoke-virtual {p0, v1, v2, v3}, Lk0/a;->b(III)V

    .line 6
    invoke-virtual {v0}, Ll0/E0;->length()I

    move-result v1

    invoke-virtual {v0}, Ll0/E0;->length()I

    move-result v2

    .line 7
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result v3

    .line 8
    invoke-virtual {v0, v1, v2, v3, p1}, Ll0/E0;->a(IIILjava/lang/CharSequence;)V

    :cond_0
    return-object p0
.end method

.method public final append(Ljava/lang/CharSequence;II)Ljava/lang/Appendable;
    .locals 4

    if-eqz p1, :cond_0

    .line 9
    iget-object v0, p0, Lk0/a;->b:Ll0/E0;

    invoke-virtual {v0}, Ll0/E0;->length()I

    move-result v1

    invoke-virtual {v0}, Ll0/E0;->length()I

    move-result v2

    sub-int v3, p3, p2

    .line 10
    invoke-virtual {p0, v1, v2, v3}, Lk0/a;->b(III)V

    .line 11
    invoke-virtual {v0}, Ll0/E0;->length()I

    move-result v1

    invoke-virtual {v0}, Ll0/E0;->length()I

    move-result v2

    invoke-interface {p1, p2, p3}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object p1

    invoke-static {v0, v1, v2, p1}, Ll0/E0;->b(Ll0/E0;IILjava/lang/CharSequence;)V

    :cond_0
    return-object p0
.end method

.method public final b(III)V
    .locals 10

    .line 1
    invoke-virtual {p0}, Lk0/a;->a()Ll0/n;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-ne p1, p2, :cond_0

    .line 6
    .line 7
    if-nez p3, :cond_0

    .line 8
    .line 9
    goto/16 :goto_3

    .line 10
    .line 11
    :cond_0
    invoke-static {p1, p2}, Ljava/lang/Math;->min(II)I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-static {p1, p2}, Ljava/lang/Math;->max(II)I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    sub-int v3, v2, v1

    .line 20
    .line 21
    sub-int v3, p3, v3

    .line 22
    .line 23
    const/4 v4, 0x0

    .line 24
    const/4 v5, 0x0

    .line 25
    move-object v6, v5

    .line 26
    move v5, v4

    .line 27
    :goto_0
    iget-object v7, v0, Ll0/n;->a:LB0/c;

    .line 28
    .line 29
    iget v8, v7, LB0/c;->c:I

    .line 30
    .line 31
    if-ge v4, v8, :cond_8

    .line 32
    .line 33
    iget-object v7, v7, LB0/c;->a:[Ljava/lang/Object;

    .line 34
    .line 35
    aget-object v7, v7, v4

    .line 36
    .line 37
    check-cast v7, Ll0/n$a;

    .line 38
    .line 39
    iget v8, v7, Ll0/n$a;->a:I

    .line 40
    .line 41
    if-gt v1, v8, :cond_1

    .line 42
    .line 43
    if-gt v8, v2, :cond_1

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    iget v9, v7, Ll0/n$a;->b:I

    .line 47
    .line 48
    if-gt v1, v9, :cond_2

    .line 49
    .line 50
    if-gt v9, v2, :cond_2

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_2
    if-gt v1, v9, :cond_3

    .line 54
    .line 55
    if-gt v8, v1, :cond_3

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_3
    if-gt v2, v9, :cond_5

    .line 59
    .line 60
    if-gt v8, v2, :cond_5

    .line 61
    .line 62
    :goto_1
    if-nez v6, :cond_4

    .line 63
    .line 64
    move-object v6, v7

    .line 65
    goto :goto_2

    .line 66
    :cond_4
    iget v8, v7, Ll0/n$a;->b:I

    .line 67
    .line 68
    iput v8, v6, Ll0/n$a;->b:I

    .line 69
    .line 70
    iget v7, v7, Ll0/n$a;->d:I

    .line 71
    .line 72
    iput v7, v6, Ll0/n$a;->d:I

    .line 73
    .line 74
    :goto_2
    add-int/lit8 v4, v4, 0x1

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_5
    if-le v8, v2, :cond_6

    .line 78
    .line 79
    if-nez v5, :cond_6

    .line 80
    .line 81
    invoke-virtual {v0, v6, v1, v2, v3}, Ll0/n;->a(Ll0/n$a;III)V

    .line 82
    .line 83
    .line 84
    const/4 v5, 0x1

    .line 85
    :cond_6
    if-eqz v5, :cond_7

    .line 86
    .line 87
    iget v8, v7, Ll0/n$a;->a:I

    .line 88
    .line 89
    add-int/2addr v8, v3

    .line 90
    iput v8, v7, Ll0/n$a;->a:I

    .line 91
    .line 92
    iget v8, v7, Ll0/n$a;->b:I

    .line 93
    .line 94
    add-int/2addr v8, v3

    .line 95
    iput v8, v7, Ll0/n$a;->b:I

    .line 96
    .line 97
    :cond_7
    iget-object v8, v0, Ll0/n;->b:LB0/c;

    .line 98
    .line 99
    invoke-virtual {v8, v7}, LB0/c;->e(Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    goto :goto_2

    .line 103
    :cond_8
    if-nez v5, :cond_9

    .line 104
    .line 105
    invoke-virtual {v0, v6, v1, v2, v3}, Ll0/n;->a(Ll0/n$a;III)V

    .line 106
    .line 107
    .line 108
    :cond_9
    iget-object v1, v0, Ll0/n;->a:LB0/c;

    .line 109
    .line 110
    iget-object v2, v0, Ll0/n;->b:LB0/c;

    .line 111
    .line 112
    iput-object v2, v0, Ll0/n;->a:LB0/c;

    .line 113
    .line 114
    iput-object v1, v0, Ll0/n;->b:LB0/c;

    .line 115
    .line 116
    invoke-virtual {v1}, LB0/c;->o()V

    .line 117
    .line 118
    .line 119
    :goto_3
    iget-object v0, p0, Lk0/a;->a:Ll0/D0;

    .line 120
    .line 121
    if-eqz v0, :cond_a

    .line 122
    .line 123
    invoke-virtual {v0, p1, p2, p3}, Ll0/D0;->c(III)V

    .line 124
    .line 125
    .line 126
    :cond_a
    iget-wide v0, p0, Lk0/a;->d:J

    .line 127
    .line 128
    invoke-static {p1, p2, v0, v1, p3}, LRe/M;->b(IIJI)J

    .line 129
    .line 130
    .line 131
    move-result-wide p1

    .line 132
    iput-wide p1, p0, Lk0/a;->d:J

    .line 133
    .line 134
    return-void
.end method

.method public final c(IILjava/lang/CharSequence;)V
    .locals 3

    .line 1
    invoke-interface {p3}, Ljava/lang/CharSequence;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-gt p1, p2, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    const-string v2, "Expected start="

    .line 11
    .line 12
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string v2, " <= end="

    .line 19
    .line 20
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-static {v1}, LR/d;->a(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    :goto_0
    if-ltz v0, :cond_1

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    new-instance v1, Ljava/lang/StringBuilder;

    .line 37
    .line 38
    const-string v2, "Expected textStart=0 <= textEnd="

    .line 39
    .line 40
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-static {v1}, LR/d;->a(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    :goto_1
    invoke-virtual {p0, p1, p2, v0}, Lk0/a;->b(III)V

    .line 54
    .line 55
    .line 56
    iget-object v1, p0, Lk0/a;->b:Ll0/E0;

    .line 57
    .line 58
    invoke-virtual {v1, p1, p2, v0, p3}, Ll0/E0;->a(IIILjava/lang/CharSequence;)V

    .line 59
    .line 60
    .line 61
    const/4 p1, 0x0

    .line 62
    invoke-virtual {p0, p1}, Lk0/a;->e(Lz1/W;)V

    .line 63
    .line 64
    .line 65
    iput-object p1, p0, Lk0/a;->g:Lkotlin/Pair;

    .line 66
    .line 67
    return-void
.end method

.method public final d(Ljava/util/ArrayList;II)V
    .locals 7

    .line 1
    iget-object v0, p0, Lk0/a;->b:Ll0/E0;

    .line 2
    .line 3
    const-string v1, ") offset is outside of text region "

    .line 4
    .line 5
    if-ltz p2, :cond_7

    .line 6
    .line 7
    invoke-virtual {v0}, Ll0/E0;->length()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-gt p2, v2, :cond_7

    .line 12
    .line 13
    if-ltz p3, :cond_6

    .line 14
    .line 15
    invoke-virtual {v0}, Ll0/E0;->length()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-gt p3, v2, :cond_6

    .line 20
    .line 21
    if-ge p2, p3, :cond_5

    .line 22
    .line 23
    invoke-static {p2, p3}, LNj/u0;->d(II)J

    .line 24
    .line 25
    .line 26
    move-result-wide v0

    .line 27
    new-instance p3, Lz1/W;

    .line 28
    .line 29
    invoke-direct {p3, v0, v1}, Lz1/W;-><init>(J)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, p3}, Lk0/a;->e(Lz1/W;)V

    .line 33
    .line 34
    .line 35
    iget-object p3, p0, Lk0/a;->f:LB0/c;

    .line 36
    .line 37
    if-eqz p3, :cond_0

    .line 38
    .line 39
    invoke-virtual {p3}, LB0/c;->o()V

    .line 40
    .line 41
    .line 42
    :cond_0
    if-eqz p1, :cond_4

    .line 43
    .line 44
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 45
    .line 46
    .line 47
    move-result p3

    .line 48
    if-eqz p3, :cond_1

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_1
    iget-object p3, p0, Lk0/a;->f:LB0/c;

    .line 52
    .line 53
    const/4 v0, 0x0

    .line 54
    if-nez p3, :cond_2

    .line 55
    .line 56
    new-instance p3, LB0/c;

    .line 57
    .line 58
    const/16 v1, 0x10

    .line 59
    .line 60
    new-array v1, v1, [Lz1/c$d;

    .line 61
    .line 62
    invoke-direct {p3, v0, v1}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    iput-object p3, p0, Lk0/a;->f:LB0/c;

    .line 66
    .line 67
    :cond_2
    invoke-interface {p1}, Ljava/util/Collection;->size()I

    .line 68
    .line 69
    .line 70
    move-result p3

    .line 71
    :goto_0
    if-ge v0, p3, :cond_4

    .line 72
    .line 73
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    check-cast v1, Lz1/c$d;

    .line 78
    .line 79
    iget-object v2, p0, Lk0/a;->f:LB0/c;

    .line 80
    .line 81
    if-eqz v2, :cond_3

    .line 82
    .line 83
    iget v3, v1, Lz1/c$d;->b:I

    .line 84
    .line 85
    add-int/2addr v3, p2

    .line 86
    iget v4, v1, Lz1/c$d;->c:I

    .line 87
    .line 88
    add-int/2addr v4, p2

    .line 89
    const/16 v5, 0x9

    .line 90
    .line 91
    const/4 v6, 0x0

    .line 92
    invoke-static {v1, v6, v3, v4, v5}, Lz1/c$d;->a(Lz1/c$d;Lz1/c$a;III)Lz1/c$d;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    invoke-virtual {v2, v1}, LB0/c;->e(Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    :cond_3
    add-int/lit8 v0, v0, 0x1

    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_4
    :goto_1
    return-void

    .line 103
    :cond_5
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 104
    .line 105
    const-string p1, "Do not set reversed or empty range: "

    .line 106
    .line 107
    const-string v0, " > "

    .line 108
    .line 109
    invoke-static {p2, p3, p1, v0}, LJ3/r;->d(IILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    throw p0

    .line 117
    :cond_6
    new-instance p0, Ljava/lang/IndexOutOfBoundsException;

    .line 118
    .line 119
    const-string p1, "end ("

    .line 120
    .line 121
    invoke-static {p3, p1, v1}, LJ3/e;->c(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    invoke-virtual {v0}, Ll0/E0;->length()I

    .line 126
    .line 127
    .line 128
    move-result p2

    .line 129
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    invoke-direct {p0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    throw p0

    .line 140
    :cond_7
    new-instance p0, Ljava/lang/IndexOutOfBoundsException;

    .line 141
    .line 142
    const-string p1, "start ("

    .line 143
    .line 144
    invoke-static {p2, p1, v1}, LJ3/e;->c(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    invoke-virtual {v0}, Ll0/E0;->length()I

    .line 149
    .line 150
    .line 151
    move-result p2

    .line 152
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 153
    .line 154
    .line 155
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    invoke-direct {p0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    throw p0
.end method

.method public final e(Lz1/W;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    iget-wide v0, p1, Lz1/W;->a:J

    .line 4
    .line 5
    invoke-static {v0, v1}, Lz1/W;->d(J)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iput-object p1, p0, Lk0/a;->e:Lz1/W;

    .line 13
    .line 14
    return-void

    .line 15
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 16
    iput-object p1, p0, Lk0/a;->e:Lz1/W;

    .line 17
    .line 18
    iget-object p0, p0, Lk0/a;->f:LB0/c;

    .line 19
    .line 20
    if-eqz p0, :cond_2

    .line 21
    .line 22
    invoke-virtual {p0}, LB0/c;->o()V

    .line 23
    .line 24
    .line 25
    :cond_2
    return-void
.end method

.method public final f(J)V
    .locals 4

    .line 1
    iget-object v0, p0, Lk0/a;->b:Ll0/E0;

    .line 2
    .line 3
    invoke-virtual {v0}, Ll0/E0;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-static {v1, v0}, LNj/u0;->d(II)J

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    invoke-static {v0, v1, p1, p2}, Lz1/W;->a(JJ)Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-nez v2, :cond_0

    .line 17
    .line 18
    new-instance v2, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    const-string v3, "Expected "

    .line 21
    .line 22
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-static {p1, p2}, Lz1/W;->i(J)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string v3, " to be in "

    .line 33
    .line 34
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-static {v0, v1}, Lz1/W;->i(J)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-static {v0}, LR/d;->a(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    :cond_0
    iput-wide p1, p0, Lk0/a;->d:J

    .line 52
    .line 53
    const/4 p1, 0x0

    .line 54
    iput-object p1, p0, Lk0/a;->g:Lkotlin/Pair;

    .line 55
    .line 56
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lk0/a;->b:Ll0/E0;

    .line 2
    .line 3
    invoke-virtual {p0}, Ll0/E0;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
