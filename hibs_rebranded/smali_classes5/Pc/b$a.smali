.class public final LPc/b$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LPc/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LPc/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTimeSources.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimeSources.kt\nkotlin/time/AbstractLongTimeSource$LongTimeMark\n+ 2 Duration.kt\nkotlin/time/Duration\n*L\n1#1,180:1\n720#2,2:181\n*S KotlinDebug\n*F\n+ 1 TimeSources.kt\nkotlin/time/AbstractLongTimeSource$LongTimeMark\n*L\n66#1:181,2\n*E\n"
.end annotation

.annotation build Lzc/s0;
    value = {
        "SMAP\nTimeSources.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimeSources.kt\nkotlin/time/AbstractLongTimeSource$LongTimeMark\n+ 2 Duration.kt\nkotlin/time/Duration\n*L\n1#1,180:1\n720#2,2:181\n*S KotlinDebug\n*F\n+ 1 TimeSources.kt\nkotlin/time/AbstractLongTimeSource$LongTimeMark\n*L\n66#1:181,2\n*E\n"
    }
.end annotation


# instance fields
.field public final a:J

.field public final b:LPc/b;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public final c:J


# direct methods
.method public constructor <init>(JLPc/b;J)V
    .locals 1

    .line 1
    const-string v0, "timeSource"

    invoke-static {p3, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p1, p0, LPc/b$a;->a:J

    iput-object p3, p0, LPc/b$a;->b:LPc/b;

    iput-wide p4, p0, LPc/b$a;->c:J

    return-void
.end method

.method public synthetic constructor <init>(JLPc/b;JLzc/w;)V
    .locals 0

    .line 3
    invoke-direct/range {p0 .. p5}, LPc/b$a;-><init>(JLPc/b;J)V

    return-void
.end method


# virtual methods
.method public a()J
    .locals 4

    .line 1
    iget-wide v0, p0, LPc/b$a;->c:J

    .line 2
    .line 3
    invoke-static {v0, v1}, LPc/e;->b0(J)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-wide v0, p0, LPc/b$a;->c:J

    .line 10
    .line 11
    invoke-static {v0, v1}, LPc/e;->v0(J)J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object v0, p0, LPc/b$a;->b:LPc/b;

    .line 17
    .line 18
    invoke-virtual {v0}, LPc/b;->c()J

    .line 19
    .line 20
    .line 21
    move-result-wide v0

    .line 22
    iget-wide v2, p0, LPc/b$a;->a:J

    .line 23
    .line 24
    sub-long/2addr v0, v2

    .line 25
    iget-object v2, p0, LPc/b$a;->b:LPc/b;

    .line 26
    .line 27
    invoke-virtual {v2}, LPc/b;->b()LPc/h;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-static {v0, v1, v2}, LPc/g;->n0(JLPc/h;)J

    .line 32
    .line 33
    .line 34
    move-result-wide v0

    .line 35
    iget-wide v2, p0, LPc/b$a;->c:J

    .line 36
    .line 37
    invoke-static {v0, v1, v2, v3}, LPc/e;->e0(JJ)J

    .line 38
    .line 39
    .line 40
    move-result-wide v0

    .line 41
    :goto_0
    return-wide v0
.end method

.method public b()Z
    .locals 1

    .line 1
    invoke-static {p0}, LPc/d$a;->c(LPc/d;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public c()Z
    .locals 1

    .line 1
    invoke-static {p0}, LPc/d$a;->b(LPc/d;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public bridge synthetic compareTo(Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, LPc/d;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LPc/b$a;->y1(LPc/d;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final d()J
    .locals 13

    .line 1
    iget-wide v0, p0, LPc/b$a;->c:J

    .line 2
    .line 3
    invoke-static {v0, v1}, LPc/e;->b0(J)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-wide v0, p0, LPc/b$a;->c:J

    .line 10
    .line 11
    return-wide v0

    .line 12
    :cond_0
    iget-object v0, p0, LPc/b$a;->b:LPc/b;

    .line 13
    .line 14
    invoke-virtual {v0}, LPc/b;->b()LPc/h;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    sget-object v1, LPc/h;->d:LPc/h;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-ltz v2, :cond_1

    .line 25
    .line 26
    iget-wide v1, p0, LPc/b$a;->a:J

    .line 27
    .line 28
    invoke-static {v1, v2, v0}, LPc/g;->n0(JLPc/h;)J

    .line 29
    .line 30
    .line 31
    move-result-wide v0

    .line 32
    iget-wide v2, p0, LPc/b$a;->c:J

    .line 33
    .line 34
    invoke-static {v0, v1, v2, v3}, LPc/e;->f0(JJ)J

    .line 35
    .line 36
    .line 37
    move-result-wide v0

    .line 38
    return-wide v0

    .line 39
    :cond_1
    const-wide/16 v2, 0x1

    .line 40
    .line 41
    invoke-static {v2, v3, v1, v0}, LPc/j;->b(JLPc/h;LPc/h;)J

    .line 42
    .line 43
    .line 44
    move-result-wide v2

    .line 45
    iget-wide v4, p0, LPc/b$a;->a:J

    .line 46
    .line 47
    div-long v6, v4, v2

    .line 48
    .line 49
    rem-long/2addr v4, v2

    .line 50
    iget-wide v2, p0, LPc/b$a;->c:J

    .line 51
    .line 52
    invoke-static {v2, v3}, LPc/e;->N(J)J

    .line 53
    .line 54
    .line 55
    move-result-wide v8

    .line 56
    invoke-static {v2, v3}, LPc/e;->R(J)I

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    const v3, 0xf4240

    .line 61
    .line 62
    .line 63
    div-int v10, v2, v3

    .line 64
    .line 65
    rem-int/2addr v2, v3

    .line 66
    invoke-static {v4, v5, v0}, LPc/g;->n0(JLPc/h;)J

    .line 67
    .line 68
    .line 69
    move-result-wide v3

    .line 70
    sget-object v0, LPc/e;->b:LPc/e$a;

    .line 71
    .line 72
    sget-object v0, LPc/h;->b:LPc/h;

    .line 73
    .line 74
    invoke-static {v2, v0}, LPc/g;->m0(ILPc/h;)J

    .line 75
    .line 76
    .line 77
    move-result-wide v11

    .line 78
    invoke-static {v3, v4, v11, v12}, LPc/e;->f0(JJ)J

    .line 79
    .line 80
    .line 81
    move-result-wide v2

    .line 82
    int-to-long v4, v10

    .line 83
    add-long/2addr v6, v4

    .line 84
    invoke-static {v6, v7, v1}, LPc/g;->n0(JLPc/h;)J

    .line 85
    .line 86
    .line 87
    move-result-wide v0

    .line 88
    invoke-static {v2, v3, v0, v1}, LPc/e;->f0(JJ)J

    .line 89
    .line 90
    .line 91
    move-result-wide v0

    .line 92
    sget-object v2, LPc/h;->e:LPc/h;

    .line 93
    .line 94
    invoke-static {v8, v9, v2}, LPc/g;->n0(JLPc/h;)J

    .line 95
    .line 96
    .line 97
    move-result-wide v2

    .line 98
    invoke-static {v0, v1, v2, v3}, LPc/e;->f0(JJ)J

    .line 99
    .line 100
    .line 101
    move-result-wide v0

    .line 102
    return-wide v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4
    .param p1    # Ljava/lang/Object;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    .line 1
    instance-of v0, p1, LPc/b$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LPc/b$a;->b:LPc/b;

    .line 6
    .line 7
    move-object v1, p1

    .line 8
    check-cast v1, LPc/b$a;

    .line 9
    .line 10
    iget-object v1, v1, LPc/b$a;->b:LPc/b;

    .line 11
    .line 12
    invoke-static {v0, v1}, Lzc/L;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    check-cast p1, LPc/d;

    .line 19
    .line 20
    invoke-virtual {p0, p1}, LPc/b$a;->q1(LPc/d;)J

    .line 21
    .line 22
    .line 23
    move-result-wide v0

    .line 24
    sget-object p1, LPc/e;->b:LPc/e$a;

    .line 25
    .line 26
    invoke-virtual {p1}, LPc/e$a;->W()J

    .line 27
    .line 28
    .line 29
    move-result-wide v2

    .line 30
    invoke-static {v0, v1, v2, v3}, LPc/e;->n(JJ)Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-eqz p1, :cond_0

    .line 35
    .line 36
    const/4 p1, 0x1

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/4 p1, 0x0

    .line 39
    :goto_0
    return p1
.end method

.method public hashCode()I
    .locals 2

    .line 1
    invoke-virtual {p0}, LPc/b$a;->d()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, LPc/e;->X(J)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public q1(LPc/d;)J
    .locals 6
    .param p1    # LPc/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .line 1
    const-string v0, "other"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, LPc/b$a;

    .line 7
    .line 8
    if-eqz v0, :cond_2

    .line 9
    .line 10
    iget-object v0, p0, LPc/b$a;->b:LPc/b;

    .line 11
    .line 12
    move-object v1, p1

    .line 13
    check-cast v1, LPc/b$a;

    .line 14
    .line 15
    iget-object v2, v1, LPc/b$a;->b:LPc/b;

    .line 16
    .line 17
    invoke-static {v0, v2}, Lzc/L;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_2

    .line 22
    .line 23
    iget-wide v2, p0, LPc/b$a;->c:J

    .line 24
    .line 25
    iget-wide v4, v1, LPc/b$a;->c:J

    .line 26
    .line 27
    invoke-static {v2, v3, v4, v5}, LPc/e;->n(JJ)Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_0

    .line 32
    .line 33
    iget-wide v2, p0, LPc/b$a;->c:J

    .line 34
    .line 35
    invoke-static {v2, v3}, LPc/e;->b0(J)Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    if-eqz p1, :cond_0

    .line 40
    .line 41
    sget-object p1, LPc/e;->b:LPc/e$a;

    .line 42
    .line 43
    invoke-virtual {p1}, LPc/e$a;->W()J

    .line 44
    .line 45
    .line 46
    move-result-wide v0

    .line 47
    return-wide v0

    .line 48
    :cond_0
    iget-wide v2, p0, LPc/b$a;->c:J

    .line 49
    .line 50
    iget-wide v4, v1, LPc/b$a;->c:J

    .line 51
    .line 52
    invoke-static {v2, v3, v4, v5}, LPc/e;->e0(JJ)J

    .line 53
    .line 54
    .line 55
    move-result-wide v2

    .line 56
    iget-wide v4, p0, LPc/b$a;->a:J

    .line 57
    .line 58
    iget-wide v0, v1, LPc/b$a;->a:J

    .line 59
    .line 60
    sub-long/2addr v4, v0

    .line 61
    iget-object p1, p0, LPc/b$a;->b:LPc/b;

    .line 62
    .line 63
    invoke-virtual {p1}, LPc/b;->b()LPc/h;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-static {v4, v5, p1}, LPc/g;->n0(JLPc/h;)J

    .line 68
    .line 69
    .line 70
    move-result-wide v0

    .line 71
    invoke-static {v2, v3}, LPc/e;->v0(J)J

    .line 72
    .line 73
    .line 74
    move-result-wide v4

    .line 75
    invoke-static {v0, v1, v4, v5}, LPc/e;->n(JJ)Z

    .line 76
    .line 77
    .line 78
    move-result p1

    .line 79
    if-eqz p1, :cond_1

    .line 80
    .line 81
    sget-object p1, LPc/e;->b:LPc/e$a;

    .line 82
    .line 83
    invoke-virtual {p1}, LPc/e$a;->W()J

    .line 84
    .line 85
    .line 86
    move-result-wide v0

    .line 87
    goto :goto_0

    .line 88
    :cond_1
    invoke-static {v0, v1, v2, v3}, LPc/e;->f0(JJ)J

    .line 89
    .line 90
    .line 91
    move-result-wide v0

    .line 92
    :goto_0
    return-wide v0

    .line 93
    :cond_2
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 94
    .line 95
    new-instance v1, Ljava/lang/StringBuilder;

    .line 96
    .line 97
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 98
    .line 99
    .line 100
    const-string v2, "Subtracting or comparing time marks from different time sources is not possible: "

    .line 101
    .line 102
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    const-string v2, " and "

    .line 109
    .line 110
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    throw v0
.end method

.method public s(J)LPc/d;
    .locals 8
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 2
    new-instance v7, LPc/b$a;

    iget-wide v1, p0, LPc/b$a;->a:J

    iget-object v3, p0, LPc/b$a;->b:LPc/b;

    iget-wide v4, p0, LPc/b$a;->c:J

    invoke-static {v4, v5, p1, p2}, LPc/e;->f0(JJ)J

    move-result-wide v4

    const/4 v6, 0x0

    move-object v0, v7

    invoke-direct/range {v0 .. v6}, LPc/b$a;-><init>(JLPc/b;JLzc/w;)V

    return-object v7
.end method

.method public bridge synthetic s(J)LPc/r;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LPc/b$a;->s(J)LPc/d;

    move-result-object p1

    return-object p1
.end method

.method public toString()Ljava/lang/String;
    .locals 3
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "LongTimeMark("

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-wide v1, p0, LPc/b$a;->a:J

    .line 12
    .line 13
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, LPc/b$a;->b:LPc/b;

    .line 17
    .line 18
    invoke-virtual {v1}, LPc/b;->b()LPc/h;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-static {v1}, LPc/k;->h(LPc/h;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    const-string v1, " + "

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    iget-wide v1, p0, LPc/b$a;->c:J

    .line 35
    .line 36
    invoke-static {v1, v2}, LPc/e;->s0(J)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v1, " (="

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0}, LPc/b$a;->d()J

    .line 49
    .line 50
    .line 51
    move-result-wide v1

    .line 52
    invoke-static {v1, v2}, LPc/e;->s0(J)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    const-string v1, "), "

    .line 60
    .line 61
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    iget-object v1, p0, LPc/b$a;->b:LPc/b;

    .line 65
    .line 66
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    const/16 v1, 0x29

    .line 70
    .line 71
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    return-object v0
.end method

.method public u(J)LPc/d;
    .locals 0
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    invoke-static {p0, p1, p2}, LPc/d$a;->d(LPc/d;J)LPc/d;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic u(J)LPc/r;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, LPc/b$a;->u(J)LPc/d;

    move-result-object p1

    return-object p1
.end method

.method public y1(LPc/d;)I
    .locals 0
    .param p1    # LPc/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .line 1
    invoke-static {p0, p1}, LPc/d$a;->a(LPc/d;LPc/d;)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method
