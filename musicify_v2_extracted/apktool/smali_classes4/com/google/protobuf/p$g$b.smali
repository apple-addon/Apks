.class public final Lcom/google/protobuf/p$g$b;
.super Lcom/google/protobuf/I$b;
.source "MusicApp"

# interfaces
.implements Lcom/google/protobuf/j0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/protobuf/p$g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/protobuf/I$b<",
        "Lcom/google/protobuf/p$g$b;",
        ">;",
        "Lcom/google/protobuf/j0;"
    }
.end annotation


# instance fields
.field public a:I

.field public b:Ljava/io/Serializable;

.field public c:I

.field public d:I

.field public e:I

.field public f:Ljava/io/Serializable;

.field public g:Ljava/io/Serializable;

.field public h:Ljava/io/Serializable;

.field public j:I

.field public k:Ljava/io/Serializable;

.field public l:Lcom/google/protobuf/p$h;

.field public x:Lcom/google/protobuf/C0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/C0<",
            "Lcom/google/protobuf/p$h;",
            "Lcom/google/protobuf/p$h$b;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public y:Z


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/google/protobuf/I$b;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, ""

    .line 5
    .line 6
    iput-object v0, p0, Lcom/google/protobuf/p$g$b;->b:Ljava/io/Serializable;

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    iput v1, p0, Lcom/google/protobuf/p$g$b;->d:I

    .line 10
    .line 11
    iput v1, p0, Lcom/google/protobuf/p$g$b;->e:I

    .line 12
    .line 13
    iput-object v0, p0, Lcom/google/protobuf/p$g$b;->f:Ljava/io/Serializable;

    .line 14
    .line 15
    iput-object v0, p0, Lcom/google/protobuf/p$g$b;->g:Ljava/io/Serializable;

    .line 16
    .line 17
    iput-object v0, p0, Lcom/google/protobuf/p$g$b;->h:Ljava/io/Serializable;

    .line 18
    .line 19
    iput-object v0, p0, Lcom/google/protobuf/p$g$b;->k:Ljava/io/Serializable;

    .line 20
    .line 21
    sget-boolean v0, Lcom/google/protobuf/I;->alwaysUseFieldBuilders:Z

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/google/protobuf/p$g$b;->c()Lcom/google/protobuf/C0;

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method


# virtual methods
.method public final a()Lcom/google/protobuf/p$g;
    .locals 5

    .line 1
    new-instance v0, Lcom/google/protobuf/p$g;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/google/protobuf/I;-><init>(Lcom/google/protobuf/I$b;)V

    .line 4
    .line 5
    .line 6
    const-string v1, ""

    .line 7
    .line 8
    iput-object v1, v0, Lcom/google/protobuf/p$g;->b:Ljava/io/Serializable;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    iput v2, v0, Lcom/google/protobuf/p$g;->c:I

    .line 12
    .line 13
    const/4 v3, 0x1

    .line 14
    iput v3, v0, Lcom/google/protobuf/p$g;->d:I

    .line 15
    .line 16
    iput v3, v0, Lcom/google/protobuf/p$g;->e:I

    .line 17
    .line 18
    iput-object v1, v0, Lcom/google/protobuf/p$g;->f:Ljava/io/Serializable;

    .line 19
    .line 20
    iput-object v1, v0, Lcom/google/protobuf/p$g;->g:Ljava/io/Serializable;

    .line 21
    .line 22
    iput-object v1, v0, Lcom/google/protobuf/p$g;->h:Ljava/io/Serializable;

    .line 23
    .line 24
    iput v2, v0, Lcom/google/protobuf/p$g;->j:I

    .line 25
    .line 26
    iput-object v1, v0, Lcom/google/protobuf/p$g;->k:Ljava/io/Serializable;

    .line 27
    .line 28
    iput-boolean v2, v0, Lcom/google/protobuf/p$g;->x:Z

    .line 29
    .line 30
    const/4 v1, -0x1

    .line 31
    iput-byte v1, v0, Lcom/google/protobuf/p$g;->y:B

    .line 32
    .line 33
    iget v1, p0, Lcom/google/protobuf/p$g$b;->a:I

    .line 34
    .line 35
    if-eqz v1, :cond_c

    .line 36
    .line 37
    and-int/lit8 v4, v1, 0x1

    .line 38
    .line 39
    if-eqz v4, :cond_0

    .line 40
    .line 41
    iget-object v2, p0, Lcom/google/protobuf/p$g$b;->b:Ljava/io/Serializable;

    .line 42
    .line 43
    iput-object v2, v0, Lcom/google/protobuf/p$g;->b:Ljava/io/Serializable;

    .line 44
    .line 45
    move v2, v3

    .line 46
    :cond_0
    and-int/lit8 v3, v1, 0x2

    .line 47
    .line 48
    if-eqz v3, :cond_1

    .line 49
    .line 50
    iget v3, p0, Lcom/google/protobuf/p$g$b;->c:I

    .line 51
    .line 52
    iput v3, v0, Lcom/google/protobuf/p$g;->c:I

    .line 53
    .line 54
    or-int/lit8 v2, v2, 0x2

    .line 55
    .line 56
    :cond_1
    and-int/lit8 v3, v1, 0x4

    .line 57
    .line 58
    if-eqz v3, :cond_2

    .line 59
    .line 60
    iget v3, p0, Lcom/google/protobuf/p$g$b;->d:I

    .line 61
    .line 62
    iput v3, v0, Lcom/google/protobuf/p$g;->d:I

    .line 63
    .line 64
    or-int/lit8 v2, v2, 0x4

    .line 65
    .line 66
    :cond_2
    and-int/lit8 v3, v1, 0x8

    .line 67
    .line 68
    if-eqz v3, :cond_3

    .line 69
    .line 70
    iget v3, p0, Lcom/google/protobuf/p$g$b;->e:I

    .line 71
    .line 72
    iput v3, v0, Lcom/google/protobuf/p$g;->e:I

    .line 73
    .line 74
    or-int/lit8 v2, v2, 0x8

    .line 75
    .line 76
    :cond_3
    and-int/lit8 v3, v1, 0x10

    .line 77
    .line 78
    if-eqz v3, :cond_4

    .line 79
    .line 80
    iget-object v3, p0, Lcom/google/protobuf/p$g$b;->f:Ljava/io/Serializable;

    .line 81
    .line 82
    iput-object v3, v0, Lcom/google/protobuf/p$g;->f:Ljava/io/Serializable;

    .line 83
    .line 84
    or-int/lit8 v2, v2, 0x10

    .line 85
    .line 86
    :cond_4
    and-int/lit8 v3, v1, 0x20

    .line 87
    .line 88
    if-eqz v3, :cond_5

    .line 89
    .line 90
    iget-object v3, p0, Lcom/google/protobuf/p$g$b;->g:Ljava/io/Serializable;

    .line 91
    .line 92
    iput-object v3, v0, Lcom/google/protobuf/p$g;->g:Ljava/io/Serializable;

    .line 93
    .line 94
    or-int/lit8 v2, v2, 0x20

    .line 95
    .line 96
    :cond_5
    and-int/lit8 v3, v1, 0x40

    .line 97
    .line 98
    if-eqz v3, :cond_6

    .line 99
    .line 100
    iget-object v3, p0, Lcom/google/protobuf/p$g$b;->h:Ljava/io/Serializable;

    .line 101
    .line 102
    iput-object v3, v0, Lcom/google/protobuf/p$g;->h:Ljava/io/Serializable;

    .line 103
    .line 104
    or-int/lit8 v2, v2, 0x40

    .line 105
    .line 106
    :cond_6
    and-int/lit16 v3, v1, 0x80

    .line 107
    .line 108
    if-eqz v3, :cond_7

    .line 109
    .line 110
    iget v3, p0, Lcom/google/protobuf/p$g$b;->j:I

    .line 111
    .line 112
    iput v3, v0, Lcom/google/protobuf/p$g;->j:I

    .line 113
    .line 114
    or-int/lit16 v2, v2, 0x80

    .line 115
    .line 116
    :cond_7
    and-int/lit16 v3, v1, 0x100

    .line 117
    .line 118
    if-eqz v3, :cond_8

    .line 119
    .line 120
    iget-object v3, p0, Lcom/google/protobuf/p$g$b;->k:Ljava/io/Serializable;

    .line 121
    .line 122
    iput-object v3, v0, Lcom/google/protobuf/p$g;->k:Ljava/io/Serializable;

    .line 123
    .line 124
    or-int/lit16 v2, v2, 0x100

    .line 125
    .line 126
    :cond_8
    and-int/lit16 v3, v1, 0x200

    .line 127
    .line 128
    if-eqz v3, :cond_a

    .line 129
    .line 130
    iget-object v3, p0, Lcom/google/protobuf/p$g$b;->x:Lcom/google/protobuf/C0;

    .line 131
    .line 132
    if-nez v3, :cond_9

    .line 133
    .line 134
    iget-object v3, p0, Lcom/google/protobuf/p$g$b;->l:Lcom/google/protobuf/p$h;

    .line 135
    .line 136
    goto :goto_0

    .line 137
    :cond_9
    invoke-virtual {v3}, Lcom/google/protobuf/C0;->b()Lcom/google/protobuf/a;

    .line 138
    .line 139
    .line 140
    move-result-object v3

    .line 141
    check-cast v3, Lcom/google/protobuf/p$h;

    .line 142
    .line 143
    :goto_0
    iput-object v3, v0, Lcom/google/protobuf/p$g;->l:Lcom/google/protobuf/p$h;

    .line 144
    .line 145
    or-int/lit16 v2, v2, 0x200

    .line 146
    .line 147
    :cond_a
    and-int/lit16 v1, v1, 0x400

    .line 148
    .line 149
    if-eqz v1, :cond_b

    .line 150
    .line 151
    iget-boolean v1, p0, Lcom/google/protobuf/p$g$b;->y:Z

    .line 152
    .line 153
    iput-boolean v1, v0, Lcom/google/protobuf/p$g;->x:Z

    .line 154
    .line 155
    or-int/lit16 v2, v2, 0x400

    .line 156
    .line 157
    :cond_b
    iget v1, v0, Lcom/google/protobuf/p$g;->a:I

    .line 158
    .line 159
    or-int/2addr v1, v2

    .line 160
    iput v1, v0, Lcom/google/protobuf/p$g;->a:I

    .line 161
    .line 162
    :cond_c
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onBuilt()V

    .line 163
    .line 164
    .line 165
    return-object v0
.end method

.method public final addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$g$b;

    return-object p0
.end method

.method public final addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$g$b;

    return-object p0
.end method

.method public final b()V
    .locals 3

    .line 1
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clear()Lcom/google/protobuf/I$b;

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/google/protobuf/p$g$b;->a:I

    .line 6
    .line 7
    const-string v1, ""

    .line 8
    .line 9
    iput-object v1, p0, Lcom/google/protobuf/p$g$b;->b:Ljava/io/Serializable;

    .line 10
    .line 11
    iput v0, p0, Lcom/google/protobuf/p$g$b;->c:I

    .line 12
    .line 13
    const/4 v2, 0x1

    .line 14
    iput v2, p0, Lcom/google/protobuf/p$g$b;->d:I

    .line 15
    .line 16
    iput v2, p0, Lcom/google/protobuf/p$g$b;->e:I

    .line 17
    .line 18
    iput-object v1, p0, Lcom/google/protobuf/p$g$b;->f:Ljava/io/Serializable;

    .line 19
    .line 20
    iput-object v1, p0, Lcom/google/protobuf/p$g$b;->g:Ljava/io/Serializable;

    .line 21
    .line 22
    iput-object v1, p0, Lcom/google/protobuf/p$g$b;->h:Ljava/io/Serializable;

    .line 23
    .line 24
    iput v0, p0, Lcom/google/protobuf/p$g$b;->j:I

    .line 25
    .line 26
    iput-object v1, p0, Lcom/google/protobuf/p$g$b;->k:Ljava/io/Serializable;

    .line 27
    .line 28
    const/4 v1, 0x0

    .line 29
    iput-object v1, p0, Lcom/google/protobuf/p$g$b;->l:Lcom/google/protobuf/p$h;

    .line 30
    .line 31
    iget-object v2, p0, Lcom/google/protobuf/p$g$b;->x:Lcom/google/protobuf/C0;

    .line 32
    .line 33
    if-eqz v2, :cond_0

    .line 34
    .line 35
    iput-object v1, v2, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 36
    .line 37
    iput-object v1, p0, Lcom/google/protobuf/p$g$b;->x:Lcom/google/protobuf/C0;

    .line 38
    .line 39
    :cond_0
    iput-boolean v0, p0, Lcom/google/protobuf/p$g$b;->y:Z

    .line 40
    .line 41
    return-void
.end method

.method public final build()Lcom/google/protobuf/d0;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/p$g$b;->a()Lcom/google/protobuf/p$g;

    move-result-object p0

    .line 2
    invoke-virtual {p0}, Lcom/google/protobuf/p$g;->isInitialized()Z

    move-result v0

    if-eqz v0, :cond_0

    return-object p0

    .line 3
    :cond_0
    invoke-static {p0}, Lcom/google/protobuf/a$a;->newUninitializedMessageException(Lcom/google/protobuf/d0;)Lcom/google/protobuf/K0;

    move-result-object p0

    throw p0
.end method

.method public final build()Lcom/google/protobuf/g0;
    .locals 1

    .line 4
    invoke-virtual {p0}, Lcom/google/protobuf/p$g$b;->a()Lcom/google/protobuf/p$g;

    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/p$g;->isInitialized()Z

    move-result v0

    if-eqz v0, :cond_0

    return-object p0

    .line 6
    :cond_0
    invoke-static {p0}, Lcom/google/protobuf/a$a;->newUninitializedMessageException(Lcom/google/protobuf/d0;)Lcom/google/protobuf/K0;

    move-result-object p0

    throw p0
.end method

.method public final bridge synthetic buildPartial()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/p$g$b;->a()Lcom/google/protobuf/p$g;

    move-result-object p0

    return-object p0
.end method

.method public final bridge synthetic buildPartial()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/google/protobuf/p$g$b;->a()Lcom/google/protobuf/p$g;

    move-result-object p0

    return-object p0
.end method

.method public final c()Lcom/google/protobuf/C0;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/C0<",
            "Lcom/google/protobuf/p$h;",
            "Lcom/google/protobuf/p$h$b;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/p$g$b;->x:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    new-instance v1, Lcom/google/protobuf/C0;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/google/protobuf/p$g$b;->l:Lcom/google/protobuf/p$h;

    .line 10
    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    sget-object v0, Lcom/google/protobuf/p$h;->x:Lcom/google/protobuf/p$h;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {v0}, Lcom/google/protobuf/C0;->e()Lcom/google/protobuf/a;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Lcom/google/protobuf/p$h;

    .line 21
    .line 22
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->getParentForChildren()Lcom/google/protobuf/I$c;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->isClean()Z

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    invoke-direct {v1, v0, v2, v3}, Lcom/google/protobuf/C0;-><init>(Lcom/google/protobuf/a;Lcom/google/protobuf/a$b;Z)V

    .line 31
    .line 32
    .line 33
    iput-object v1, p0, Lcom/google/protobuf/p$g$b;->x:Lcom/google/protobuf/C0;

    .line 34
    .line 35
    const/4 v0, 0x0

    .line 36
    iput-object v0, p0, Lcom/google/protobuf/p$g$b;->l:Lcom/google/protobuf/p$h;

    .line 37
    .line 38
    :cond_2
    iget-object p0, p0, Lcom/google/protobuf/p$g$b;->x:Lcom/google/protobuf/C0;

    .line 39
    .line 40
    return-object p0
.end method

.method public final bridge synthetic clear()Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/google/protobuf/p$g$b;->b()V

    return-object p0
.end method

.method public final bridge synthetic clear()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/p$g$b;->b()V

    return-object p0
.end method

.method public final bridge synthetic clear()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/google/protobuf/p$g$b;->b()V

    return-object p0
.end method

.method public final bridge synthetic clear()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/google/protobuf/p$g$b;->b()V

    return-object p0
.end method

.method public final clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$g$b;

    return-object p0
.end method

.method public final clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$g$b;

    return-object p0
.end method

.method public final clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$g$b;

    return-object p0
.end method

.method public final clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$g$b;

    return-object p0
.end method

.method public final clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$g$b;

    return-object p0
.end method

.method public final clone()Lcom/google/protobuf/I$b;
    .locals 0

    .line 3
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$g$b;

    return-object p0
.end method

.method public final clone()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$g$b;

    return-object p0
.end method

.method public final clone()Lcom/google/protobuf/b$a;
    .locals 0

    .line 2
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$g$b;

    return-object p0
.end method

.method public final clone()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 4
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$g$b;

    return-object p0
.end method

.method public final clone()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 5
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$g$b;

    return-object p0
.end method

.method public final clone()Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 6
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$g$b;

    return-object p0
.end method

.method public final e(Lcom/google/protobuf/p$g;)V
    .locals 4

    .line 1
    sget-object v0, Lcom/google/protobuf/p$g;->H:Lcom/google/protobuf/p$g;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget v0, p1, Lcom/google/protobuf/p$g;->a:I

    .line 7
    .line 8
    and-int/lit8 v0, v0, 0x1

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    iget-object v0, p1, Lcom/google/protobuf/p$g;->b:Ljava/io/Serializable;

    .line 13
    .line 14
    iput-object v0, p0, Lcom/google/protobuf/p$g$b;->b:Ljava/io/Serializable;

    .line 15
    .line 16
    iget v0, p0, Lcom/google/protobuf/p$g$b;->a:I

    .line 17
    .line 18
    or-int/lit8 v0, v0, 0x1

    .line 19
    .line 20
    iput v0, p0, Lcom/google/protobuf/p$g$b;->a:I

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 23
    .line 24
    .line 25
    :cond_1
    invoke-virtual {p1}, Lcom/google/protobuf/p$g;->i()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    iget v0, p1, Lcom/google/protobuf/p$g;->c:I

    .line 32
    .line 33
    iput v0, p0, Lcom/google/protobuf/p$g$b;->c:I

    .line 34
    .line 35
    iget v0, p0, Lcom/google/protobuf/p$g$b;->a:I

    .line 36
    .line 37
    or-int/lit8 v0, v0, 0x2

    .line 38
    .line 39
    iput v0, p0, Lcom/google/protobuf/p$g$b;->a:I

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 42
    .line 43
    .line 44
    :cond_2
    invoke-virtual {p1}, Lcom/google/protobuf/p$g;->hasLabel()Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-eqz v0, :cond_4

    .line 49
    .line 50
    iget v0, p1, Lcom/google/protobuf/p$g;->d:I

    .line 51
    .line 52
    invoke-static {v0}, Lcom/google/protobuf/p$g$c;->a(I)Lcom/google/protobuf/p$g$c;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    if-nez v0, :cond_3

    .line 57
    .line 58
    sget-object v0, Lcom/google/protobuf/p$g$c;->LABEL_OPTIONAL:Lcom/google/protobuf/p$g$c;

    .line 59
    .line 60
    :cond_3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 61
    .line 62
    .line 63
    iget v1, p0, Lcom/google/protobuf/p$g$b;->a:I

    .line 64
    .line 65
    or-int/lit8 v1, v1, 0x4

    .line 66
    .line 67
    iput v1, p0, Lcom/google/protobuf/p$g$b;->a:I

    .line 68
    .line 69
    invoke-virtual {v0}, Lcom/google/protobuf/p$g$c;->getNumber()I

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    iput v0, p0, Lcom/google/protobuf/p$g$b;->d:I

    .line 74
    .line 75
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 76
    .line 77
    .line 78
    :cond_4
    invoke-virtual {p1}, Lcom/google/protobuf/p$g;->hasType()Z

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    if-eqz v0, :cond_6

    .line 83
    .line 84
    iget v0, p1, Lcom/google/protobuf/p$g;->e:I

    .line 85
    .line 86
    invoke-static {v0}, Lcom/google/protobuf/p$g$d;->a(I)Lcom/google/protobuf/p$g$d;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    if-nez v0, :cond_5

    .line 91
    .line 92
    sget-object v0, Lcom/google/protobuf/p$g$d;->TYPE_DOUBLE:Lcom/google/protobuf/p$g$d;

    .line 93
    .line 94
    :cond_5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 95
    .line 96
    .line 97
    iget v1, p0, Lcom/google/protobuf/p$g$b;->a:I

    .line 98
    .line 99
    or-int/lit8 v1, v1, 0x8

    .line 100
    .line 101
    iput v1, p0, Lcom/google/protobuf/p$g$b;->a:I

    .line 102
    .line 103
    invoke-virtual {v0}, Lcom/google/protobuf/p$g$d;->getNumber()I

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    iput v0, p0, Lcom/google/protobuf/p$g$b;->e:I

    .line 108
    .line 109
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 110
    .line 111
    .line 112
    :cond_6
    invoke-virtual {p1}, Lcom/google/protobuf/p$g;->l()Z

    .line 113
    .line 114
    .line 115
    move-result v0

    .line 116
    if-eqz v0, :cond_7

    .line 117
    .line 118
    iget-object v0, p1, Lcom/google/protobuf/p$g;->f:Ljava/io/Serializable;

    .line 119
    .line 120
    iput-object v0, p0, Lcom/google/protobuf/p$g$b;->f:Ljava/io/Serializable;

    .line 121
    .line 122
    iget v0, p0, Lcom/google/protobuf/p$g$b;->a:I

    .line 123
    .line 124
    or-int/lit8 v0, v0, 0x10

    .line 125
    .line 126
    iput v0, p0, Lcom/google/protobuf/p$g$b;->a:I

    .line 127
    .line 128
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 129
    .line 130
    .line 131
    :cond_7
    invoke-virtual {p1}, Lcom/google/protobuf/p$g;->g()Z

    .line 132
    .line 133
    .line 134
    move-result v0

    .line 135
    if-eqz v0, :cond_8

    .line 136
    .line 137
    iget-object v0, p1, Lcom/google/protobuf/p$g;->g:Ljava/io/Serializable;

    .line 138
    .line 139
    iput-object v0, p0, Lcom/google/protobuf/p$g$b;->g:Ljava/io/Serializable;

    .line 140
    .line 141
    iget v0, p0, Lcom/google/protobuf/p$g$b;->a:I

    .line 142
    .line 143
    or-int/lit8 v0, v0, 0x20

    .line 144
    .line 145
    iput v0, p0, Lcom/google/protobuf/p$g$b;->a:I

    .line 146
    .line 147
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 148
    .line 149
    .line 150
    :cond_8
    invoke-virtual {p1}, Lcom/google/protobuf/p$g;->f()Z

    .line 151
    .line 152
    .line 153
    move-result v0

    .line 154
    if-eqz v0, :cond_9

    .line 155
    .line 156
    iget-object v0, p1, Lcom/google/protobuf/p$g;->h:Ljava/io/Serializable;

    .line 157
    .line 158
    iput-object v0, p0, Lcom/google/protobuf/p$g$b;->h:Ljava/io/Serializable;

    .line 159
    .line 160
    iget v0, p0, Lcom/google/protobuf/p$g$b;->a:I

    .line 161
    .line 162
    or-int/lit8 v0, v0, 0x40

    .line 163
    .line 164
    iput v0, p0, Lcom/google/protobuf/p$g$b;->a:I

    .line 165
    .line 166
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 167
    .line 168
    .line 169
    :cond_9
    invoke-virtual {p1}, Lcom/google/protobuf/p$g;->j()Z

    .line 170
    .line 171
    .line 172
    move-result v0

    .line 173
    if-eqz v0, :cond_a

    .line 174
    .line 175
    iget v0, p1, Lcom/google/protobuf/p$g;->j:I

    .line 176
    .line 177
    iput v0, p0, Lcom/google/protobuf/p$g$b;->j:I

    .line 178
    .line 179
    iget v0, p0, Lcom/google/protobuf/p$g$b;->a:I

    .line 180
    .line 181
    or-int/lit16 v0, v0, 0x80

    .line 182
    .line 183
    iput v0, p0, Lcom/google/protobuf/p$g$b;->a:I

    .line 184
    .line 185
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 186
    .line 187
    .line 188
    :cond_a
    invoke-virtual {p1}, Lcom/google/protobuf/p$g;->h()Z

    .line 189
    .line 190
    .line 191
    move-result v0

    .line 192
    if-eqz v0, :cond_b

    .line 193
    .line 194
    iget-object v0, p1, Lcom/google/protobuf/p$g;->k:Ljava/io/Serializable;

    .line 195
    .line 196
    iput-object v0, p0, Lcom/google/protobuf/p$g$b;->k:Ljava/io/Serializable;

    .line 197
    .line 198
    iget v0, p0, Lcom/google/protobuf/p$g$b;->a:I

    .line 199
    .line 200
    or-int/lit16 v0, v0, 0x100

    .line 201
    .line 202
    iput v0, p0, Lcom/google/protobuf/p$g$b;->a:I

    .line 203
    .line 204
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 205
    .line 206
    .line 207
    :cond_b
    invoke-virtual {p1}, Lcom/google/protobuf/p$g;->hasOptions()Z

    .line 208
    .line 209
    .line 210
    move-result v0

    .line 211
    if-eqz v0, :cond_e

    .line 212
    .line 213
    invoke-virtual {p1}, Lcom/google/protobuf/p$g;->d()Lcom/google/protobuf/p$h;

    .line 214
    .line 215
    .line 216
    move-result-object v0

    .line 217
    iget-object v1, p0, Lcom/google/protobuf/p$g$b;->x:Lcom/google/protobuf/C0;

    .line 218
    .line 219
    if-nez v1, :cond_d

    .line 220
    .line 221
    iget v1, p0, Lcom/google/protobuf/p$g$b;->a:I

    .line 222
    .line 223
    and-int/lit16 v2, v1, 0x200

    .line 224
    .line 225
    if-eqz v2, :cond_c

    .line 226
    .line 227
    iget-object v2, p0, Lcom/google/protobuf/p$g$b;->l:Lcom/google/protobuf/p$h;

    .line 228
    .line 229
    if-eqz v2, :cond_c

    .line 230
    .line 231
    sget-object v3, Lcom/google/protobuf/p$h;->x:Lcom/google/protobuf/p$h;

    .line 232
    .line 233
    if-eq v2, v3, :cond_c

    .line 234
    .line 235
    or-int/lit16 v1, v1, 0x200

    .line 236
    .line 237
    iput v1, p0, Lcom/google/protobuf/p$g$b;->a:I

    .line 238
    .line 239
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 240
    .line 241
    .line 242
    invoke-virtual {p0}, Lcom/google/protobuf/p$g$b;->c()Lcom/google/protobuf/C0;

    .line 243
    .line 244
    .line 245
    move-result-object v1

    .line 246
    invoke-virtual {v1}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    .line 247
    .line 248
    .line 249
    move-result-object v1

    .line 250
    check-cast v1, Lcom/google/protobuf/p$h$b;

    .line 251
    .line 252
    invoke-virtual {v1, v0}, Lcom/google/protobuf/p$h$b;->m(Lcom/google/protobuf/p$h;)V

    .line 253
    .line 254
    .line 255
    goto :goto_0

    .line 256
    :cond_c
    iput-object v0, p0, Lcom/google/protobuf/p$g$b;->l:Lcom/google/protobuf/p$h;

    .line 257
    .line 258
    goto :goto_0

    .line 259
    :cond_d
    invoke-virtual {v1, v0}, Lcom/google/protobuf/C0;->g(Lcom/google/protobuf/a;)V

    .line 260
    .line 261
    .line 262
    :goto_0
    iget v0, p0, Lcom/google/protobuf/p$g$b;->a:I

    .line 263
    .line 264
    or-int/lit16 v0, v0, 0x200

    .line 265
    .line 266
    iput v0, p0, Lcom/google/protobuf/p$g$b;->a:I

    .line 267
    .line 268
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 269
    .line 270
    .line 271
    :cond_e
    invoke-virtual {p1}, Lcom/google/protobuf/p$g;->k()Z

    .line 272
    .line 273
    .line 274
    move-result v0

    .line 275
    if-eqz v0, :cond_f

    .line 276
    .line 277
    iget-boolean v0, p1, Lcom/google/protobuf/p$g;->x:Z

    .line 278
    .line 279
    iput-boolean v0, p0, Lcom/google/protobuf/p$g$b;->y:Z

    .line 280
    .line 281
    iget v0, p0, Lcom/google/protobuf/p$g$b;->a:I

    .line 282
    .line 283
    or-int/lit16 v0, v0, 0x400

    .line 284
    .line 285
    iput v0, p0, Lcom/google/protobuf/p$g$b;->a:I

    .line 286
    .line 287
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 288
    .line 289
    .line 290
    :cond_f
    iget-object p1, p1, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 291
    .line 292
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    .line 293
    .line 294
    .line 295
    move-result-object p1

    .line 296
    check-cast p1, Lcom/google/protobuf/p$g$b;

    .line 297
    .line 298
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 299
    .line 300
    .line 301
    return-void
.end method

.method public final f(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    :cond_0
    :goto_0
    if-nez v0, :cond_3

    .line 6
    .line 7
    :try_start_0
    invoke-virtual {p1}, Lcom/google/protobuf/i;->F()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x1

    .line 12
    sparse-switch v1, :sswitch_data_0

    .line 13
    .line 14
    .line 15
    invoke-super {p0, p1, p2, v1}, Lcom/google/protobuf/I$b;->parseUnknownField(Lcom/google/protobuf/i;Lcom/google/protobuf/x;I)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_0

    .line 20
    .line 21
    :sswitch_0
    move v0, v2

    .line 22
    goto :goto_0

    .line 23
    :catchall_0
    move-exception p1

    .line 24
    goto/16 :goto_2

    .line 25
    .line 26
    :catch_0
    move-exception p1

    .line 27
    goto/16 :goto_1

    .line 28
    .line 29
    :sswitch_1
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    iput-boolean v1, p0, Lcom/google/protobuf/p$g$b;->y:Z

    .line 34
    .line 35
    iget v1, p0, Lcom/google/protobuf/p$g$b;->a:I

    .line 36
    .line 37
    or-int/lit16 v1, v1, 0x400

    .line 38
    .line 39
    iput v1, p0, Lcom/google/protobuf/p$g$b;->a:I

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :sswitch_2
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    iput-object v1, p0, Lcom/google/protobuf/p$g$b;->k:Ljava/io/Serializable;

    .line 47
    .line 48
    iget v1, p0, Lcom/google/protobuf/p$g$b;->a:I

    .line 49
    .line 50
    or-int/lit16 v1, v1, 0x100

    .line 51
    .line 52
    iput v1, p0, Lcom/google/protobuf/p$g$b;->a:I

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :sswitch_3
    invoke-virtual {p1}, Lcom/google/protobuf/i;->t()I

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    iput v1, p0, Lcom/google/protobuf/p$g$b;->j:I

    .line 60
    .line 61
    iget v1, p0, Lcom/google/protobuf/p$g$b;->a:I

    .line 62
    .line 63
    or-int/lit16 v1, v1, 0x80

    .line 64
    .line 65
    iput v1, p0, Lcom/google/protobuf/p$g$b;->a:I

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :sswitch_4
    invoke-virtual {p0}, Lcom/google/protobuf/p$g$b;->c()Lcom/google/protobuf/C0;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    invoke-virtual {v1}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->w(Lcom/google/protobuf/g0$a;Lcom/google/protobuf/x;)V

    .line 77
    .line 78
    .line 79
    iget v1, p0, Lcom/google/protobuf/p$g$b;->a:I

    .line 80
    .line 81
    or-int/lit16 v1, v1, 0x200

    .line 82
    .line 83
    iput v1, p0, Lcom/google/protobuf/p$g$b;->a:I

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :sswitch_5
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    iput-object v1, p0, Lcom/google/protobuf/p$g$b;->h:Ljava/io/Serializable;

    .line 91
    .line 92
    iget v1, p0, Lcom/google/protobuf/p$g$b;->a:I

    .line 93
    .line 94
    or-int/lit8 v1, v1, 0x40

    .line 95
    .line 96
    iput v1, p0, Lcom/google/protobuf/p$g$b;->a:I

    .line 97
    .line 98
    goto :goto_0

    .line 99
    :sswitch_6
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    iput-object v1, p0, Lcom/google/protobuf/p$g$b;->f:Ljava/io/Serializable;

    .line 104
    .line 105
    iget v1, p0, Lcom/google/protobuf/p$g$b;->a:I

    .line 106
    .line 107
    or-int/lit8 v1, v1, 0x10

    .line 108
    .line 109
    iput v1, p0, Lcom/google/protobuf/p$g$b;->a:I

    .line 110
    .line 111
    goto :goto_0

    .line 112
    :sswitch_7
    invoke-virtual {p1}, Lcom/google/protobuf/i;->o()I

    .line 113
    .line 114
    .line 115
    move-result v1

    .line 116
    invoke-static {v1}, Lcom/google/protobuf/p$g$d;->a(I)Lcom/google/protobuf/p$g$d;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    if-nez v2, :cond_1

    .line 121
    .line 122
    const/4 v2, 0x5

    .line 123
    invoke-virtual {p0, v2, v1}, Lcom/google/protobuf/I$b;->mergeUnknownVarintField(II)V

    .line 124
    .line 125
    .line 126
    goto :goto_0

    .line 127
    :cond_1
    iput v1, p0, Lcom/google/protobuf/p$g$b;->e:I

    .line 128
    .line 129
    iget v1, p0, Lcom/google/protobuf/p$g$b;->a:I

    .line 130
    .line 131
    or-int/lit8 v1, v1, 0x8

    .line 132
    .line 133
    iput v1, p0, Lcom/google/protobuf/p$g$b;->a:I

    .line 134
    .line 135
    goto/16 :goto_0

    .line 136
    .line 137
    :sswitch_8
    invoke-virtual {p1}, Lcom/google/protobuf/i;->o()I

    .line 138
    .line 139
    .line 140
    move-result v1

    .line 141
    invoke-static {v1}, Lcom/google/protobuf/p$g$c;->a(I)Lcom/google/protobuf/p$g$c;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    const/4 v3, 0x4

    .line 146
    if-nez v2, :cond_2

    .line 147
    .line 148
    invoke-virtual {p0, v3, v1}, Lcom/google/protobuf/I$b;->mergeUnknownVarintField(II)V

    .line 149
    .line 150
    .line 151
    goto/16 :goto_0

    .line 152
    .line 153
    :cond_2
    iput v1, p0, Lcom/google/protobuf/p$g$b;->d:I

    .line 154
    .line 155
    iget v1, p0, Lcom/google/protobuf/p$g$b;->a:I

    .line 156
    .line 157
    or-int/2addr v1, v3

    .line 158
    iput v1, p0, Lcom/google/protobuf/p$g$b;->a:I

    .line 159
    .line 160
    goto/16 :goto_0

    .line 161
    .line 162
    :sswitch_9
    invoke-virtual {p1}, Lcom/google/protobuf/i;->t()I

    .line 163
    .line 164
    .line 165
    move-result v1

    .line 166
    iput v1, p0, Lcom/google/protobuf/p$g$b;->c:I

    .line 167
    .line 168
    iget v1, p0, Lcom/google/protobuf/p$g$b;->a:I

    .line 169
    .line 170
    or-int/lit8 v1, v1, 0x2

    .line 171
    .line 172
    iput v1, p0, Lcom/google/protobuf/p$g$b;->a:I

    .line 173
    .line 174
    goto/16 :goto_0

    .line 175
    .line 176
    :sswitch_a
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    .line 177
    .line 178
    .line 179
    move-result-object v1

    .line 180
    iput-object v1, p0, Lcom/google/protobuf/p$g$b;->g:Ljava/io/Serializable;

    .line 181
    .line 182
    iget v1, p0, Lcom/google/protobuf/p$g$b;->a:I

    .line 183
    .line 184
    or-int/lit8 v1, v1, 0x20

    .line 185
    .line 186
    iput v1, p0, Lcom/google/protobuf/p$g$b;->a:I

    .line 187
    .line 188
    goto/16 :goto_0

    .line 189
    .line 190
    :sswitch_b
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    .line 191
    .line 192
    .line 193
    move-result-object v1

    .line 194
    iput-object v1, p0, Lcom/google/protobuf/p$g$b;->b:Ljava/io/Serializable;

    .line 195
    .line 196
    iget v1, p0, Lcom/google/protobuf/p$g$b;->a:I

    .line 197
    .line 198
    or-int/2addr v1, v2

    .line 199
    iput v1, p0, Lcom/google/protobuf/p$g$b;->a:I
    :try_end_0
    .catch Lcom/google/protobuf/L; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 200
    .line 201
    goto/16 :goto_0

    .line 202
    .line 203
    :goto_1
    :try_start_1
    invoke-virtual {p1}, Lcom/google/protobuf/L;->i()Ljava/io/IOException;

    .line 204
    .line 205
    .line 206
    move-result-object p1

    .line 207
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 208
    :goto_2
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 209
    .line 210
    .line 211
    throw p1

    .line 212
    :cond_3
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 213
    .line 214
    .line 215
    return-void

    .line 216
    nop

    .line 217
    :sswitch_data_0
    .sparse-switch
        0x0 -> :sswitch_0
        0xa -> :sswitch_b
        0x12 -> :sswitch_a
        0x18 -> :sswitch_9
        0x20 -> :sswitch_8
        0x28 -> :sswitch_7
        0x32 -> :sswitch_6
        0x3a -> :sswitch_5
        0x42 -> :sswitch_4
        0x48 -> :sswitch_3
        0x52 -> :sswitch_2
        0x88 -> :sswitch_1
    .end sparse-switch
.end method

.method public final getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    sget-object p0, Lcom/google/protobuf/p$g;->H:Lcom/google/protobuf/p$g;

    return-object p0
.end method

.method public final getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    sget-object p0, Lcom/google/protobuf/p$g;->H:Lcom/google/protobuf/p$g;

    return-object p0
.end method

.method public final getDescriptorForType()Lcom/google/protobuf/q$b;
    .locals 0

    .line 1
    sget-object p0, Lcom/google/protobuf/p;->k:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public final internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;
    .locals 2

    .line 1
    sget-object p0, Lcom/google/protobuf/p;->l:Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    const-class v0, Lcom/google/protobuf/p$g;

    .line 4
    .line 5
    const-class v1, Lcom/google/protobuf/p$g$b;

    .line 6
    .line 7
    invoke-virtual {p0, v0, v1}, Lcom/google/protobuf/I$f;->c(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    return-object p0
.end method

.method public final isInitialized()Z
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/protobuf/p$g$b;->a:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, 0x200

    .line 4
    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    iget-object v0, p0, Lcom/google/protobuf/p$g$b;->x:Lcom/google/protobuf/C0;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, Lcom/google/protobuf/p$g$b;->l:Lcom/google/protobuf/p$h;

    .line 12
    .line 13
    if-nez p0, :cond_1

    .line 14
    .line 15
    sget-object p0, Lcom/google/protobuf/p$h;->x:Lcom/google/protobuf/p$h;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-virtual {v0}, Lcom/google/protobuf/C0;->e()Lcom/google/protobuf/a;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    check-cast p0, Lcom/google/protobuf/p$h;

    .line 23
    .line 24
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lcom/google/protobuf/p$h;->isInitialized()Z

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    if-nez p0, :cond_2

    .line 29
    .line 30
    const/4 p0, 0x0

    .line 31
    return p0

    .line 32
    :cond_2
    const/4 p0, 0x1

    .line 33
    return p0
.end method

.method public final mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;
    .locals 1

    .line 5
    instance-of v0, p1, Lcom/google/protobuf/p$g;

    if-eqz v0, :cond_0

    .line 6
    check-cast p1, Lcom/google/protobuf/p$g;

    invoke-virtual {p0, p1}, Lcom/google/protobuf/p$g$b;->e(Lcom/google/protobuf/p$g;)V

    return-object p0

    .line 7
    :cond_0
    invoke-super {p0, p1}, Lcom/google/protobuf/a$a;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;

    return-object p0
.end method

.method public final bridge synthetic mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/google/protobuf/a$a;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/google/protobuf/p$g$b;->f(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V

    return-object p0
.end method

.method public final bridge synthetic mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/google/protobuf/b$a;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/google/protobuf/p$g$b;->f(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V

    return-object p0
.end method

.method public final mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/d0$a;
    .locals 1

    .line 8
    instance-of v0, p1, Lcom/google/protobuf/p$g;

    if-eqz v0, :cond_0

    .line 9
    check-cast p1, Lcom/google/protobuf/p$g;

    invoke-virtual {p0, p1}, Lcom/google/protobuf/p$g$b;->e(Lcom/google/protobuf/p$g;)V

    return-object p0

    .line 10
    :cond_0
    invoke-super {p0, p1}, Lcom/google/protobuf/a$a;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;

    return-object p0
.end method

.method public final bridge synthetic mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0$a;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/google/protobuf/p$g$b;->f(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V

    return-object p0
.end method

.method public final bridge synthetic mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/google/protobuf/g0$a;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 4
    invoke-virtual {p0, p1, p2}, Lcom/google/protobuf/p$g$b;->f(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V

    return-object p0
.end method

.method public final mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$g$b;

    return-object p0
.end method

.method public final mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$g$b;

    return-object p0
.end method

.method public final mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$g$b;

    return-object p0
.end method

.method public final setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$g$b;

    return-object p0
.end method

.method public final setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$g$b;

    return-object p0
.end method

.method public final setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/google/protobuf/I$b;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$g$b;

    return-object p0
.end method

.method public final setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-super {p0, p1, p2, p3}, Lcom/google/protobuf/I$b;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$g$b;

    return-object p0
.end method

.method public final setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$g$b;

    return-object p0
.end method

.method public final setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$g$b;

    return-object p0
.end method
