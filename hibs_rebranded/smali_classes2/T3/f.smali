.class public LT3/f;
.super LT3/a;
.source "SourceFile"


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final i:Lv3/F$a;


# direct methods
.method public constructor <init>(LG3/j;LS3/f;Ljava/lang/String;ZLG3/j;)V
    .locals 7

    .line 1
    sget-object v6, Lv3/F$a;->a:Lv3/F$a;

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move v4, p4

    move-object v5, p5

    invoke-direct/range {v0 .. v6}, LT3/f;-><init>(LG3/j;LS3/f;Ljava/lang/String;ZLG3/j;Lv3/F$a;)V

    return-void
.end method

.method public constructor <init>(LG3/j;LS3/f;Ljava/lang/String;ZLG3/j;Lv3/F$a;)V
    .locals 0

    .line 2
    invoke-direct/range {p0 .. p5}, LT3/a;-><init>(LG3/j;LS3/f;Ljava/lang/String;ZLG3/j;)V

    .line 3
    iput-object p6, p0, LT3/f;->i:Lv3/F$a;

    return-void
.end method

.method public constructor <init>(LT3/f;LG3/d;)V
    .locals 0

    .line 4
    invoke-direct {p0, p1, p2}, LT3/a;-><init>(LT3/a;LG3/d;)V

    .line 5
    iget-object p1, p1, LT3/f;->i:Lv3/F$a;

    iput-object p1, p0, LT3/f;->i:Lv3/F$a;

    return-void
.end method


# virtual methods
.method public c(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/fasterxml/jackson/core/p;->m:Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Lcom/fasterxml/jackson/core/l;->u3(Lcom/fasterxml/jackson/core/p;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-super {p0, p1, p2}, LT3/a;->d(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1

    .line 14
    :cond_0
    invoke-virtual {p0, p1, p2}, LT3/f;->e(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public e(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->s()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->a3()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0, p1, p2, v0}, LT3/p;->m(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1

    .line 18
    :cond_0
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->J()Lcom/fasterxml/jackson/core/p;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    sget-object v1, Lcom/fasterxml/jackson/core/p;->k:Lcom/fasterxml/jackson/core/p;

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    if-ne v0, v1, :cond_1

    .line 26
    .line 27
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    sget-object v1, Lcom/fasterxml/jackson/core/p;->o:Lcom/fasterxml/jackson/core/p;

    .line 33
    .line 34
    if-eq v0, v1, :cond_2

    .line 35
    .line 36
    invoke-virtual {p0, p1, p2, v2}, LT3/f;->x(Lcom/fasterxml/jackson/core/l;LG3/g;La4/B;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    return-object p1

    .line 41
    :cond_2
    :goto_0
    sget-object v1, Lcom/fasterxml/jackson/core/p;->o:Lcom/fasterxml/jackson/core/p;

    .line 42
    .line 43
    if-ne v0, v1, :cond_5

    .line 44
    .line 45
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->S0()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 50
    .line 51
    .line 52
    iget-object v1, p0, LT3/p;->e:Ljava/lang/String;

    .line 53
    .line 54
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    if-eqz v1, :cond_3

    .line 59
    .line 60
    invoke-virtual {p0, p1, p2, v2}, LT3/f;->w(Lcom/fasterxml/jackson/core/l;LG3/g;La4/B;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    return-object p1

    .line 65
    :cond_3
    if-nez v2, :cond_4

    .line 66
    .line 67
    new-instance v1, La4/B;

    .line 68
    .line 69
    invoke-direct {v1, p1, p2}, La4/B;-><init>(Lcom/fasterxml/jackson/core/l;LG3/g;)V

    .line 70
    .line 71
    .line 72
    move-object v2, v1

    .line 73
    :cond_4
    invoke-virtual {v2, v0}, La4/B;->m3(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v2, p1}, La4/B;->J(Lcom/fasterxml/jackson/core/l;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    goto :goto_0

    .line 84
    :cond_5
    invoke-virtual {p0, p1, p2, v2}, LT3/f;->x(Lcom/fasterxml/jackson/core/l;LG3/g;La4/B;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    return-object p1
.end method

.method public g(LG3/d;)LS3/e;
    .locals 1

    .line 1
    iget-object v0, p0, LT3/p;->c:LG3/d;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    new-instance v0, LT3/f;

    .line 8
    .line 9
    invoke-direct {v0, p0, p1}, LT3/f;-><init>(LT3/f;LG3/d;)V

    .line 10
    .line 11
    .line 12
    :goto_0
    return-object v0
.end method

.method public k()Lv3/F$a;
    .locals 1

    .line 1
    iget-object v0, p0, LT3/f;->i:Lv3/F$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public w(Lcom/fasterxml/jackson/core/l;LG3/g;La4/B;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->F2()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p2, v0}, LT3/p;->o(LG3/g;Ljava/lang/String;)LG3/k;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-boolean v2, p0, LT3/p;->f:Z

    .line 10
    .line 11
    if-eqz v2, :cond_1

    .line 12
    .line 13
    if-nez p3, :cond_0

    .line 14
    .line 15
    new-instance p3, La4/B;

    .line 16
    .line 17
    invoke-direct {p3, p1, p2}, La4/B;-><init>(Lcom/fasterxml/jackson/core/l;LG3/g;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->S0()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {p3, v2}, La4/B;->m3(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p3, v0}, La4/B;->b4(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    :cond_1
    if-eqz p3, :cond_2

    .line 31
    .line 32
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->C()V

    .line 33
    .line 34
    .line 35
    const/4 v0, 0x0

    .line 36
    invoke-virtual {p3, p1}, La4/B;->v4(Lcom/fasterxml/jackson/core/l;)Lcom/fasterxml/jackson/core/l;

    .line 37
    .line 38
    .line 39
    move-result-object p3

    .line 40
    invoke-static {v0, p3, p1}, LF3/j;->i4(ZLcom/fasterxml/jackson/core/l;Lcom/fasterxml/jackson/core/l;)LF3/j;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    :cond_2
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1, p1, p2}, LG3/k;->deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    return-object p1
.end method

.method public x(Lcom/fasterxml/jackson/core/l;LG3/g;La4/B;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    invoke-virtual {p0, p2}, LT3/p;->n(LG3/g;)LG3/k;

    .line 4
    .line 5
    .line 6
    move-result-object v2

    .line 7
    if-nez v2, :cond_5

    .line 8
    .line 9
    iget-object v2, p0, LT3/p;->b:LG3/j;

    .line 10
    .line 11
    invoke-static {p1, p2, v2}, LS3/e;->a(Lcom/fasterxml/jackson/core/l;LG3/g;LG3/j;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    return-object v2

    .line 18
    :cond_0
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->y3()Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_1

    .line 23
    .line 24
    invoke-super {p0, p1, p2}, LT3/a;->c(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1

    .line 29
    :cond_1
    sget-object v2, Lcom/fasterxml/jackson/core/p;->q:Lcom/fasterxml/jackson/core/p;

    .line 30
    .line 31
    invoke-virtual {p1, v2}, Lcom/fasterxml/jackson/core/l;->u3(Lcom/fasterxml/jackson/core/p;)Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    const/4 v3, 0x0

    .line 36
    if-eqz v2, :cond_2

    .line 37
    .line 38
    sget-object v2, LG3/h;->v:LG3/h;

    .line 39
    .line 40
    invoke-virtual {p2, v2}, LG3/g;->z0(LG3/h;)Z

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    if-eqz v2, :cond_2

    .line 45
    .line 46
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->F2()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    if-eqz v2, :cond_2

    .line 59
    .line 60
    return-object v3

    .line 61
    :cond_2
    iget-object v2, p0, LT3/p;->e:Ljava/lang/String;

    .line 62
    .line 63
    new-array v4, v1, [Ljava/lang/Object;

    .line 64
    .line 65
    aput-object v2, v4, v0

    .line 66
    .line 67
    const-string v2, "missing type id property \'%s\'"

    .line 68
    .line 69
    invoke-static {v2, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    iget-object v4, p0, LT3/p;->c:LG3/d;

    .line 74
    .line 75
    if-eqz v4, :cond_3

    .line 76
    .line 77
    invoke-interface {v4}, LG3/d;->getName()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    const/4 v5, 0x2

    .line 82
    new-array v5, v5, [Ljava/lang/Object;

    .line 83
    .line 84
    aput-object v2, v5, v0

    .line 85
    .line 86
    aput-object v4, v5, v1

    .line 87
    .line 88
    const-string v0, "%s (for POJO property \'%s\')"

    .line 89
    .line 90
    invoke-static {v0, v5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    :cond_3
    invoke-virtual {p0, p2, v2}, LT3/p;->p(LG3/g;Ljava/lang/String;)LG3/j;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    if-nez v0, :cond_4

    .line 99
    .line 100
    return-object v3

    .line 101
    :cond_4
    iget-object v1, p0, LT3/p;->c:LG3/d;

    .line 102
    .line 103
    invoke-virtual {p2, v0, v1}, LG3/g;->M(LG3/j;LG3/d;)LG3/k;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    :cond_5
    if-eqz p3, :cond_6

    .line 108
    .line 109
    invoke-virtual {p3}, La4/B;->i3()V

    .line 110
    .line 111
    .line 112
    invoke-virtual {p3, p1}, La4/B;->v4(Lcom/fasterxml/jackson/core/l;)Lcom/fasterxml/jackson/core/l;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 117
    .line 118
    .line 119
    :cond_6
    invoke-virtual {v2, p1, p2}, LG3/k;->deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    return-object p1
.end method
