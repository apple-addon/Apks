.class public final Lfk/u;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lbk/c;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lbk/c<",
        "LHj/a;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:Lfk/u;

.field public static final b:Lfk/g0;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lfk/u;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lfk/u;->a:Lfk/u;

    .line 7
    .line 8
    new-instance v0, Lfk/g0;

    .line 9
    .line 10
    const-string v1, "kotlin.time.Duration"

    .line 11
    .line 12
    sget-object v2, Ldk/d$i;->a:Ldk/d$i;

    .line 13
    .line 14
    invoke-direct {v0, v1, v2}, Lfk/g0;-><init>(Ljava/lang/String;Ldk/d;)V

    .line 15
    .line 16
    .line 17
    sput-object v0, Lfk/u;->b:Lfk/g0;

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final deserialize(Lek/c;)Ljava/lang/Object;
    .locals 3

    .line 1
    const-string p0, "decoder"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget p0, LHj/a;->d:I

    .line 7
    .line 8
    invoke-interface {p1}, Lek/c;->p0()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    const-string p1, "value"

    .line 13
    .line 14
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    :try_start_0
    invoke-static {p0}, LGj/a;->d(Ljava/lang/String;)J

    .line 18
    .line 19
    .line 20
    move-result-wide p0
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    new-instance v0, LHj/a;

    .line 22
    .line 23
    invoke-direct {v0, p0, p1}, LHj/a;-><init>(J)V

    .line 24
    .line 25
    .line 26
    return-object v0

    .line 27
    :catch_0
    move-exception p1

    .line 28
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 29
    .line 30
    const-string v1, "Invalid ISO duration string format: \'"

    .line 31
    .line 32
    const-string v2, "\'."

    .line 33
    .line 34
    invoke-static {v1, p0, v2}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-direct {v0, p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 39
    .line 40
    .line 41
    throw v0
.end method

.method public final getDescriptor()Ldk/e;
    .locals 0

    .line 1
    sget-object p0, Lfk/u;->b:Lfk/g0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final serialize(Lek/d;Ljava/lang/Object;)V
    .locals 11

    .line 1
    check-cast p2, LHj/a;

    .line 2
    .line 3
    iget-wide v0, p2, LHj/a;->a:J

    .line 4
    .line 5
    const-string p0, "encoder"

    .line 6
    .line 7
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    sget p0, LHj/a;->d:I

    .line 11
    .line 12
    new-instance v2, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    .line 16
    .line 17
    const-wide/16 v3, 0x0

    .line 18
    .line 19
    cmp-long p0, v0, v3

    .line 20
    .line 21
    if-gez p0, :cond_0

    .line 22
    .line 23
    const/16 p2, 0x2d

    .line 24
    .line 25
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    :cond_0
    const-string p2, "PT"

    .line 29
    .line 30
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    if-gez p0, :cond_1

    .line 34
    .line 35
    invoke-static {v0, v1}, LHj/a;->v(J)J

    .line 36
    .line 37
    .line 38
    move-result-wide v5

    .line 39
    goto :goto_0

    .line 40
    :cond_1
    move-wide v5, v0

    .line 41
    :goto_0
    sget-object p0, LHj/c;->HOURS:LHj/c;

    .line 42
    .line 43
    invoke-static {v5, v6, p0}, LHj/a;->t(JLHj/c;)J

    .line 44
    .line 45
    .line 46
    move-result-wide v7

    .line 47
    invoke-static {v5, v6}, LHj/a;->o(J)I

    .line 48
    .line 49
    .line 50
    move-result p0

    .line 51
    move-wide v9, v3

    .line 52
    invoke-static {v5, v6}, LHj/a;->q(J)I

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    invoke-static {v5, v6}, LHj/a;->p(J)I

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    invoke-static {v0, v1}, LHj/a;->r(J)Z

    .line 61
    .line 62
    .line 63
    move-result p2

    .line 64
    if-eqz p2, :cond_2

    .line 65
    .line 66
    const-wide v7, 0x9184e729fffL

    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    :cond_2
    cmp-long p2, v7, v9

    .line 72
    .line 73
    const/4 v0, 0x0

    .line 74
    const/4 v1, 0x1

    .line 75
    if-eqz p2, :cond_3

    .line 76
    .line 77
    move p2, v1

    .line 78
    goto :goto_1

    .line 79
    :cond_3
    move p2, v0

    .line 80
    :goto_1
    if-nez v3, :cond_5

    .line 81
    .line 82
    if-eqz v4, :cond_4

    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_4
    move v5, v0

    .line 86
    goto :goto_3

    .line 87
    :cond_5
    :goto_2
    move v5, v1

    .line 88
    :goto_3
    if-nez p0, :cond_6

    .line 89
    .line 90
    if-eqz v5, :cond_7

    .line 91
    .line 92
    if-eqz p2, :cond_7

    .line 93
    .line 94
    :cond_6
    move v0, v1

    .line 95
    :cond_7
    if-eqz p2, :cond_8

    .line 96
    .line 97
    invoke-virtual {v2, v7, v8}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    const/16 v1, 0x48

    .line 101
    .line 102
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    :cond_8
    if-eqz v0, :cond_9

    .line 106
    .line 107
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    const/16 p0, 0x4d

    .line 111
    .line 112
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    :cond_9
    if-nez v5, :cond_a

    .line 116
    .line 117
    if-nez p2, :cond_b

    .line 118
    .line 119
    if-nez v0, :cond_b

    .line 120
    .line 121
    :cond_a
    const-string v6, "S"

    .line 122
    .line 123
    const/4 v7, 0x1

    .line 124
    const/16 v5, 0x9

    .line 125
    .line 126
    invoke-static/range {v2 .. v7}, LHj/a;->e(Ljava/lang/StringBuilder;IIILjava/lang/String;Z)V

    .line 127
    .line 128
    .line 129
    :cond_b
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    invoke-interface {p1, p0}, Lek/d;->D0(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    return-void
.end method
