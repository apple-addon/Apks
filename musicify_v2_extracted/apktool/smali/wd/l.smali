.class public abstract Lwd/l;
.super Lvd/d;
.source "MusicApp"


# instance fields
.field public final a:Lvd/b;

.field public final b:Lod/c;


# direct methods
.method public constructor <init>(Lvd/b;Lod/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lvd/d;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lwd/l;->a:Lvd/b;

    .line 5
    .line 6
    iput-object p2, p0, Lwd/l;->b:Lod/c;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public b()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final e(Lcom/fasterxml/jackson/core/f;Lmd/a;)Lmd/a;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p2, Lmd/a;->c:Ljava/lang/Object;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p2, Lmd/a;->a:Ljava/lang/Object;

    .line 6
    .line 7
    iget-object v1, p2, Lmd/a;->b:Ljava/lang/Class;

    .line 8
    .line 9
    iget-object p0, p0, Lwd/l;->a:Lvd/b;

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    invoke-interface {p0, v0}, Lvd/b;->a(Ljava/lang/Object;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-interface {p0, v1, v0}, Lvd/b;->b(Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    :goto_0
    iput-object p0, p2, Lmd/a;->c:Ljava/lang/Object;

    .line 23
    .line 24
    :cond_1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    iget-object p0, p2, Lmd/a;->c:Ljava/lang/Object;

    .line 28
    .line 29
    instance-of v0, p0, Ljava/lang/String;

    .line 30
    .line 31
    if-eqz v0, :cond_2

    .line 32
    .line 33
    check-cast p0, Ljava/lang/String;

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_2
    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    :goto_1
    const/4 v0, 0x1

    .line 41
    iput-boolean v0, p2, Lmd/a;->g:Z

    .line 42
    .line 43
    iget-object v1, p2, Lmd/a;->e:Lmd/a$a;

    .line 44
    .line 45
    sget-object v2, Lcom/fasterxml/jackson/core/k;->START_OBJECT:Lcom/fasterxml/jackson/core/k;

    .line 46
    .line 47
    iget-object v3, p2, Lmd/a;->f:Lcom/fasterxml/jackson/core/k;

    .line 48
    .line 49
    if-eq v3, v2, :cond_4

    .line 50
    .line 51
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    .line 53
    .line 54
    sget-object v4, Lmd/a$a;->METADATA_PROPERTY:Lmd/a$a;

    .line 55
    .line 56
    if-eq v1, v4, :cond_3

    .line 57
    .line 58
    sget-object v4, Lmd/a$a;->PAYLOAD_PROPERTY:Lmd/a$a;

    .line 59
    .line 60
    if-ne v1, v4, :cond_4

    .line 61
    .line 62
    :cond_3
    sget-object v1, Lmd/a$a;->WRAPPER_ARRAY:Lmd/a$a;

    .line 63
    .line 64
    iput-object v1, p2, Lmd/a;->e:Lmd/a$a;

    .line 65
    .line 66
    :cond_4
    sget-object v4, Lcom/fasterxml/jackson/core/f$a;->a:[I

    .line 67
    .line 68
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    aget v1, v4, v1

    .line 73
    .line 74
    if-eq v1, v0, :cond_7

    .line 75
    .line 76
    const/4 v0, 0x2

    .line 77
    if-eq v1, v0, :cond_7

    .line 78
    .line 79
    const/4 v0, 0x3

    .line 80
    if-eq v1, v0, :cond_6

    .line 81
    .line 82
    const/4 v0, 0x4

    .line 83
    if-eq v1, v0, :cond_5

    .line 84
    .line 85
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/f;->e0()V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p1, p0}, Lcom/fasterxml/jackson/core/f;->o0(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    goto :goto_2

    .line 92
    :cond_5
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/f;->f0()V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p1, p0}, Lcom/fasterxml/jackson/core/f;->n(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    goto :goto_2

    .line 99
    :cond_6
    iget-object v0, p2, Lmd/a;->a:Ljava/lang/Object;

    .line 100
    .line 101
    invoke-virtual {p1, v0}, Lcom/fasterxml/jackson/core/f;->l0(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    iget-object v0, p2, Lmd/a;->d:Ljava/lang/String;

    .line 105
    .line 106
    invoke-virtual {p1, v0, p0}, Lcom/fasterxml/jackson/core/f;->A0(Ljava/lang/String;Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    return-object p2

    .line 110
    :cond_7
    :goto_2
    if-ne v3, v2, :cond_8

    .line 111
    .line 112
    iget-object p0, p2, Lmd/a;->a:Ljava/lang/Object;

    .line 113
    .line 114
    invoke-virtual {p1, p0}, Lcom/fasterxml/jackson/core/f;->l0(Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    return-object p2

    .line 118
    :cond_8
    sget-object p0, Lcom/fasterxml/jackson/core/k;->START_ARRAY:Lcom/fasterxml/jackson/core/k;

    .line 119
    .line 120
    if-ne v3, p0, :cond_9

    .line 121
    .line 122
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/f;->e0()V

    .line 123
    .line 124
    .line 125
    :cond_9
    return-object p2
.end method

.method public final f(Lcom/fasterxml/jackson/core/f;Lmd/a;)Lmd/a;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget-object p0, p2, Lmd/a;->f:Lcom/fasterxml/jackson/core/k;

    .line 5
    .line 6
    sget-object v0, Lcom/fasterxml/jackson/core/k;->START_OBJECT:Lcom/fasterxml/jackson/core/k;

    .line 7
    .line 8
    if-ne p0, v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/f;->m()V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    sget-object v0, Lcom/fasterxml/jackson/core/k;->START_ARRAY:Lcom/fasterxml/jackson/core/k;

    .line 15
    .line 16
    if-ne p0, v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/f;->l()V

    .line 19
    .line 20
    .line 21
    :cond_1
    :goto_0
    iget-boolean p0, p2, Lmd/a;->g:Z

    .line 22
    .line 23
    if-eqz p0, :cond_5

    .line 24
    .line 25
    sget-object p0, Lcom/fasterxml/jackson/core/f$a;->a:[I

    .line 26
    .line 27
    iget-object v0, p2, Lmd/a;->e:Lmd/a$a;

    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    aget p0, p0, v0

    .line 34
    .line 35
    const/4 v0, 0x1

    .line 36
    if-eq p0, v0, :cond_3

    .line 37
    .line 38
    const/4 v0, 0x2

    .line 39
    if-eq p0, v0, :cond_5

    .line 40
    .line 41
    const/4 v0, 0x3

    .line 42
    if-eq p0, v0, :cond_5

    .line 43
    .line 44
    const/4 v0, 0x5

    .line 45
    if-eq p0, v0, :cond_2

    .line 46
    .line 47
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/f;->m()V

    .line 48
    .line 49
    .line 50
    return-object p2

    .line 51
    :cond_2
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/f;->l()V

    .line 52
    .line 53
    .line 54
    return-object p2

    .line 55
    :cond_3
    iget-object p0, p2, Lmd/a;->c:Ljava/lang/Object;

    .line 56
    .line 57
    instance-of v0, p0, Ljava/lang/String;

    .line 58
    .line 59
    if-eqz v0, :cond_4

    .line 60
    .line 61
    check-cast p0, Ljava/lang/String;

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_4
    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    :goto_1
    iget-object v0, p2, Lmd/a;->d:Ljava/lang/String;

    .line 69
    .line 70
    invoke-virtual {p1, v0, p0}, Lcom/fasterxml/jackson/core/f;->A0(Ljava/lang/String;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    :cond_5
    return-object p2
.end method
