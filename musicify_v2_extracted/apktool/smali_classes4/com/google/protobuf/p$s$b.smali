.class public final Lcom/google/protobuf/p$s$b;
.super Lcom/google/protobuf/I$b;
.source "MusicApp"

# interfaces
.implements Lcom/google/protobuf/j0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/protobuf/p$s;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/protobuf/I$b<",
        "Lcom/google/protobuf/p$s$b;",
        ">;",
        "Lcom/google/protobuf/j0;"
    }
.end annotation


# instance fields
.field public a:I

.field public b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/google/protobuf/p$s$c;",
            ">;"
        }
    .end annotation
.end field

.field public c:Lcom/google/protobuf/z0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/z0<",
            "Lcom/google/protobuf/p$s$c;",
            "Lcom/google/protobuf/p$s$c$b;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public d:Ljava/io/Serializable;

.field public e:J

.field public f:J

.field public g:D

.field public h:Lcom/google/protobuf/h;

.field public j:Ljava/io/Serializable;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/google/protobuf/I$b;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/google/protobuf/p$s$b;->b:Ljava/util/List;

    .line 7
    .line 8
    const-string v0, ""

    .line 9
    .line 10
    iput-object v0, p0, Lcom/google/protobuf/p$s$b;->d:Ljava/io/Serializable;

    .line 11
    .line 12
    sget-object v1, Lcom/google/protobuf/h;->b:Lcom/google/protobuf/h$h;

    .line 13
    .line 14
    iput-object v1, p0, Lcom/google/protobuf/p$s$b;->h:Lcom/google/protobuf/h;

    .line 15
    .line 16
    iput-object v0, p0, Lcom/google/protobuf/p$s$b;->j:Ljava/io/Serializable;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final a()Lcom/google/protobuf/p$s;
    .locals 5

    .line 1
    new-instance v0, Lcom/google/protobuf/p$s;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/google/protobuf/I;-><init>(Lcom/google/protobuf/I$b;)V

    .line 4
    .line 5
    .line 6
    const-string v1, ""

    .line 7
    .line 8
    iput-object v1, v0, Lcom/google/protobuf/p$s;->c:Ljava/io/Serializable;

    .line 9
    .line 10
    const-wide/16 v2, 0x0

    .line 11
    .line 12
    iput-wide v2, v0, Lcom/google/protobuf/p$s;->d:J

    .line 13
    .line 14
    iput-wide v2, v0, Lcom/google/protobuf/p$s;->e:J

    .line 15
    .line 16
    const-wide/16 v2, 0x0

    .line 17
    .line 18
    iput-wide v2, v0, Lcom/google/protobuf/p$s;->f:D

    .line 19
    .line 20
    sget-object v2, Lcom/google/protobuf/h;->b:Lcom/google/protobuf/h$h;

    .line 21
    .line 22
    iput-object v2, v0, Lcom/google/protobuf/p$s;->g:Lcom/google/protobuf/h;

    .line 23
    .line 24
    iput-object v1, v0, Lcom/google/protobuf/p$s;->h:Ljava/io/Serializable;

    .line 25
    .line 26
    const/4 v1, -0x1

    .line 27
    iput-byte v1, v0, Lcom/google/protobuf/p$s;->j:B

    .line 28
    .line 29
    iget-object v1, p0, Lcom/google/protobuf/p$s$b;->c:Lcom/google/protobuf/z0;

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    if-nez v1, :cond_1

    .line 33
    .line 34
    iget v1, p0, Lcom/google/protobuf/p$s$b;->a:I

    .line 35
    .line 36
    and-int/2addr v1, v2

    .line 37
    if-eqz v1, :cond_0

    .line 38
    .line 39
    iget-object v1, p0, Lcom/google/protobuf/p$s$b;->b:Ljava/util/List;

    .line 40
    .line 41
    invoke-static {v1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    iput-object v1, p0, Lcom/google/protobuf/p$s$b;->b:Ljava/util/List;

    .line 46
    .line 47
    iget v1, p0, Lcom/google/protobuf/p$s$b;->a:I

    .line 48
    .line 49
    and-int/lit8 v1, v1, -0x2

    .line 50
    .line 51
    iput v1, p0, Lcom/google/protobuf/p$s$b;->a:I

    .line 52
    .line 53
    :cond_0
    iget-object v1, p0, Lcom/google/protobuf/p$s$b;->b:Ljava/util/List;

    .line 54
    .line 55
    iput-object v1, v0, Lcom/google/protobuf/p$s;->b:Ljava/util/List;

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    invoke-virtual {v1}, Lcom/google/protobuf/z0;->g()Ljava/util/List;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    iput-object v1, v0, Lcom/google/protobuf/p$s;->b:Ljava/util/List;

    .line 63
    .line 64
    :goto_0
    iget v1, p0, Lcom/google/protobuf/p$s$b;->a:I

    .line 65
    .line 66
    if-eqz v1, :cond_8

    .line 67
    .line 68
    and-int/lit8 v3, v1, 0x2

    .line 69
    .line 70
    if-eqz v3, :cond_2

    .line 71
    .line 72
    iget-object v3, p0, Lcom/google/protobuf/p$s$b;->d:Ljava/io/Serializable;

    .line 73
    .line 74
    iput-object v3, v0, Lcom/google/protobuf/p$s;->c:Ljava/io/Serializable;

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_2
    const/4 v2, 0x0

    .line 78
    :goto_1
    and-int/lit8 v3, v1, 0x4

    .line 79
    .line 80
    if-eqz v3, :cond_3

    .line 81
    .line 82
    iget-wide v3, p0, Lcom/google/protobuf/p$s$b;->e:J

    .line 83
    .line 84
    iput-wide v3, v0, Lcom/google/protobuf/p$s;->d:J

    .line 85
    .line 86
    or-int/lit8 v2, v2, 0x2

    .line 87
    .line 88
    :cond_3
    and-int/lit8 v3, v1, 0x8

    .line 89
    .line 90
    if-eqz v3, :cond_4

    .line 91
    .line 92
    iget-wide v3, p0, Lcom/google/protobuf/p$s$b;->f:J

    .line 93
    .line 94
    iput-wide v3, v0, Lcom/google/protobuf/p$s;->e:J

    .line 95
    .line 96
    or-int/lit8 v2, v2, 0x4

    .line 97
    .line 98
    :cond_4
    and-int/lit8 v3, v1, 0x10

    .line 99
    .line 100
    if-eqz v3, :cond_5

    .line 101
    .line 102
    iget-wide v3, p0, Lcom/google/protobuf/p$s$b;->g:D

    .line 103
    .line 104
    iput-wide v3, v0, Lcom/google/protobuf/p$s;->f:D

    .line 105
    .line 106
    or-int/lit8 v2, v2, 0x8

    .line 107
    .line 108
    :cond_5
    and-int/lit8 v3, v1, 0x20

    .line 109
    .line 110
    if-eqz v3, :cond_6

    .line 111
    .line 112
    iget-object v3, p0, Lcom/google/protobuf/p$s$b;->h:Lcom/google/protobuf/h;

    .line 113
    .line 114
    iput-object v3, v0, Lcom/google/protobuf/p$s;->g:Lcom/google/protobuf/h;

    .line 115
    .line 116
    or-int/lit8 v2, v2, 0x10

    .line 117
    .line 118
    :cond_6
    and-int/lit8 v1, v1, 0x40

    .line 119
    .line 120
    if-eqz v1, :cond_7

    .line 121
    .line 122
    iget-object v1, p0, Lcom/google/protobuf/p$s$b;->j:Ljava/io/Serializable;

    .line 123
    .line 124
    iput-object v1, v0, Lcom/google/protobuf/p$s;->h:Ljava/io/Serializable;

    .line 125
    .line 126
    or-int/lit8 v2, v2, 0x20

    .line 127
    .line 128
    :cond_7
    iget v1, v0, Lcom/google/protobuf/p$s;->a:I

    .line 129
    .line 130
    or-int/2addr v1, v2

    .line 131
    iput v1, v0, Lcom/google/protobuf/p$s;->a:I

    .line 132
    .line 133
    :cond_8
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onBuilt()V

    .line 134
    .line 135
    .line 136
    return-object v0
.end method

.method public final addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$s$b;

    return-object p0
.end method

.method public final addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$s$b;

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
    iput v0, p0, Lcom/google/protobuf/p$s$b;->a:I

    .line 6
    .line 7
    iget-object v0, p0, Lcom/google/protobuf/p$s$b;->c:Lcom/google/protobuf/z0;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 12
    .line 13
    iput-object v0, p0, Lcom/google/protobuf/p$s$b;->b:Ljava/util/List;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v1, 0x0

    .line 17
    iput-object v1, p0, Lcom/google/protobuf/p$s$b;->b:Ljava/util/List;

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->h()V

    .line 20
    .line 21
    .line 22
    :goto_0
    iget v0, p0, Lcom/google/protobuf/p$s$b;->a:I

    .line 23
    .line 24
    and-int/lit8 v0, v0, -0x2

    .line 25
    .line 26
    iput v0, p0, Lcom/google/protobuf/p$s$b;->a:I

    .line 27
    .line 28
    const-string v0, ""

    .line 29
    .line 30
    iput-object v0, p0, Lcom/google/protobuf/p$s$b;->d:Ljava/io/Serializable;

    .line 31
    .line 32
    const-wide/16 v1, 0x0

    .line 33
    .line 34
    iput-wide v1, p0, Lcom/google/protobuf/p$s$b;->e:J

    .line 35
    .line 36
    iput-wide v1, p0, Lcom/google/protobuf/p$s$b;->f:J

    .line 37
    .line 38
    const-wide/16 v1, 0x0

    .line 39
    .line 40
    iput-wide v1, p0, Lcom/google/protobuf/p$s$b;->g:D

    .line 41
    .line 42
    sget-object v1, Lcom/google/protobuf/h;->b:Lcom/google/protobuf/h$h;

    .line 43
    .line 44
    iput-object v1, p0, Lcom/google/protobuf/p$s$b;->h:Lcom/google/protobuf/h;

    .line 45
    .line 46
    iput-object v0, p0, Lcom/google/protobuf/p$s$b;->j:Ljava/io/Serializable;

    .line 47
    .line 48
    return-void
.end method

.method public final build()Lcom/google/protobuf/d0;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/p$s$b;->a()Lcom/google/protobuf/p$s;

    move-result-object p0

    .line 2
    invoke-virtual {p0}, Lcom/google/protobuf/p$s;->isInitialized()Z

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
    invoke-virtual {p0}, Lcom/google/protobuf/p$s$b;->a()Lcom/google/protobuf/p$s;

    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/p$s;->isInitialized()Z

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
    invoke-virtual {p0}, Lcom/google/protobuf/p$s$b;->a()Lcom/google/protobuf/p$s;

    move-result-object p0

    return-object p0
.end method

.method public final bridge synthetic buildPartial()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/google/protobuf/p$s$b;->a()Lcom/google/protobuf/p$s;

    move-result-object p0

    return-object p0
.end method

.method public final c(Lcom/google/protobuf/p$s;)V
    .locals 6

    .line 1
    sget-object v0, Lcom/google/protobuf/p$s;->k:Lcom/google/protobuf/p$s;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/google/protobuf/p$s$b;->c:Lcom/google/protobuf/z0;

    .line 7
    .line 8
    if-nez v0, :cond_3

    .line 9
    .line 10
    iget-object v0, p1, Lcom/google/protobuf/p$s;->b:Ljava/util/List;

    .line 11
    .line 12
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_6

    .line 17
    .line 18
    iget-object v0, p0, Lcom/google/protobuf/p$s$b;->b:Ljava/util/List;

    .line 19
    .line 20
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    iget-object v0, p1, Lcom/google/protobuf/p$s;->b:Ljava/util/List;

    .line 27
    .line 28
    iput-object v0, p0, Lcom/google/protobuf/p$s$b;->b:Ljava/util/List;

    .line 29
    .line 30
    iget v0, p0, Lcom/google/protobuf/p$s$b;->a:I

    .line 31
    .line 32
    and-int/lit8 v0, v0, -0x2

    .line 33
    .line 34
    iput v0, p0, Lcom/google/protobuf/p$s$b;->a:I

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    iget v0, p0, Lcom/google/protobuf/p$s$b;->a:I

    .line 38
    .line 39
    and-int/lit8 v0, v0, 0x1

    .line 40
    .line 41
    if-nez v0, :cond_2

    .line 42
    .line 43
    new-instance v0, Ljava/util/ArrayList;

    .line 44
    .line 45
    iget-object v1, p0, Lcom/google/protobuf/p$s$b;->b:Ljava/util/List;

    .line 46
    .line 47
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 48
    .line 49
    .line 50
    iput-object v0, p0, Lcom/google/protobuf/p$s$b;->b:Ljava/util/List;

    .line 51
    .line 52
    iget v0, p0, Lcom/google/protobuf/p$s$b;->a:I

    .line 53
    .line 54
    or-int/lit8 v0, v0, 0x1

    .line 55
    .line 56
    iput v0, p0, Lcom/google/protobuf/p$s$b;->a:I

    .line 57
    .line 58
    :cond_2
    iget-object v0, p0, Lcom/google/protobuf/p$s$b;->b:Ljava/util/List;

    .line 59
    .line 60
    iget-object v1, p1, Lcom/google/protobuf/p$s;->b:Ljava/util/List;

    .line 61
    .line 62
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 63
    .line 64
    .line 65
    :goto_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 66
    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_3
    iget-object v0, p1, Lcom/google/protobuf/p$s;->b:Ljava/util/List;

    .line 70
    .line 71
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    if-nez v0, :cond_6

    .line 76
    .line 77
    iget-object v0, p0, Lcom/google/protobuf/p$s$b;->c:Lcom/google/protobuf/z0;

    .line 78
    .line 79
    iget-object v0, v0, Lcom/google/protobuf/z0;->b:Ljava/util/List;

    .line 80
    .line 81
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    if-eqz v0, :cond_5

    .line 86
    .line 87
    iget-object v0, p0, Lcom/google/protobuf/p$s$b;->c:Lcom/google/protobuf/z0;

    .line 88
    .line 89
    const/4 v1, 0x0

    .line 90
    iput-object v1, v0, Lcom/google/protobuf/z0;->a:Lcom/google/protobuf/I$c;

    .line 91
    .line 92
    iput-object v1, p0, Lcom/google/protobuf/p$s$b;->c:Lcom/google/protobuf/z0;

    .line 93
    .line 94
    iget-object v0, p1, Lcom/google/protobuf/p$s;->b:Ljava/util/List;

    .line 95
    .line 96
    iput-object v0, p0, Lcom/google/protobuf/p$s$b;->b:Ljava/util/List;

    .line 97
    .line 98
    iget v2, p0, Lcom/google/protobuf/p$s$b;->a:I

    .line 99
    .line 100
    and-int/lit8 v2, v2, -0x2

    .line 101
    .line 102
    iput v2, p0, Lcom/google/protobuf/p$s$b;->a:I

    .line 103
    .line 104
    sget-boolean v2, Lcom/google/protobuf/I;->alwaysUseFieldBuilders:Z

    .line 105
    .line 106
    if-eqz v2, :cond_4

    .line 107
    .line 108
    new-instance v2, Lcom/google/protobuf/z0;

    .line 109
    .line 110
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->getParentForChildren()Lcom/google/protobuf/I$c;

    .line 111
    .line 112
    .line 113
    move-result-object v3

    .line 114
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->isClean()Z

    .line 115
    .line 116
    .line 117
    move-result v4

    .line 118
    const/4 v5, 0x0

    .line 119
    invoke-direct {v2, v0, v5, v3, v4}, Lcom/google/protobuf/z0;-><init>(Ljava/util/List;ZLcom/google/protobuf/I$c;Z)V

    .line 120
    .line 121
    .line 122
    iput-object v2, p0, Lcom/google/protobuf/p$s$b;->c:Lcom/google/protobuf/z0;

    .line 123
    .line 124
    iput-object v1, p0, Lcom/google/protobuf/p$s$b;->b:Ljava/util/List;

    .line 125
    .line 126
    move-object v1, v2

    .line 127
    :cond_4
    iput-object v1, p0, Lcom/google/protobuf/p$s$b;->c:Lcom/google/protobuf/z0;

    .line 128
    .line 129
    goto :goto_1

    .line 130
    :cond_5
    iget-object v0, p0, Lcom/google/protobuf/p$s$b;->c:Lcom/google/protobuf/z0;

    .line 131
    .line 132
    iget-object v1, p1, Lcom/google/protobuf/p$s;->b:Ljava/util/List;

    .line 133
    .line 134
    invoke-virtual {v0, v1}, Lcom/google/protobuf/z0;->b(Ljava/lang/Iterable;)V

    .line 135
    .line 136
    .line 137
    :cond_6
    :goto_1
    iget v0, p1, Lcom/google/protobuf/p$s;->a:I

    .line 138
    .line 139
    and-int/lit8 v0, v0, 0x1

    .line 140
    .line 141
    if-eqz v0, :cond_7

    .line 142
    .line 143
    iget-object v0, p1, Lcom/google/protobuf/p$s;->c:Ljava/io/Serializable;

    .line 144
    .line 145
    iput-object v0, p0, Lcom/google/protobuf/p$s$b;->d:Ljava/io/Serializable;

    .line 146
    .line 147
    iget v0, p0, Lcom/google/protobuf/p$s$b;->a:I

    .line 148
    .line 149
    or-int/lit8 v0, v0, 0x2

    .line 150
    .line 151
    iput v0, p0, Lcom/google/protobuf/p$s$b;->a:I

    .line 152
    .line 153
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 154
    .line 155
    .line 156
    :cond_7
    invoke-virtual {p1}, Lcom/google/protobuf/p$s;->f()Z

    .line 157
    .line 158
    .line 159
    move-result v0

    .line 160
    if-eqz v0, :cond_8

    .line 161
    .line 162
    iget-wide v0, p1, Lcom/google/protobuf/p$s;->d:J

    .line 163
    .line 164
    iput-wide v0, p0, Lcom/google/protobuf/p$s$b;->e:J

    .line 165
    .line 166
    iget v0, p0, Lcom/google/protobuf/p$s$b;->a:I

    .line 167
    .line 168
    or-int/lit8 v0, v0, 0x4

    .line 169
    .line 170
    iput v0, p0, Lcom/google/protobuf/p$s$b;->a:I

    .line 171
    .line 172
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 173
    .line 174
    .line 175
    :cond_8
    invoke-virtual {p1}, Lcom/google/protobuf/p$s;->e()Z

    .line 176
    .line 177
    .line 178
    move-result v0

    .line 179
    if-eqz v0, :cond_9

    .line 180
    .line 181
    iget-wide v0, p1, Lcom/google/protobuf/p$s;->e:J

    .line 182
    .line 183
    iput-wide v0, p0, Lcom/google/protobuf/p$s$b;->f:J

    .line 184
    .line 185
    iget v0, p0, Lcom/google/protobuf/p$s$b;->a:I

    .line 186
    .line 187
    or-int/lit8 v0, v0, 0x8

    .line 188
    .line 189
    iput v0, p0, Lcom/google/protobuf/p$s$b;->a:I

    .line 190
    .line 191
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 192
    .line 193
    .line 194
    :cond_9
    invoke-virtual {p1}, Lcom/google/protobuf/p$s;->d()Z

    .line 195
    .line 196
    .line 197
    move-result v0

    .line 198
    if-eqz v0, :cond_a

    .line 199
    .line 200
    iget-wide v0, p1, Lcom/google/protobuf/p$s;->f:D

    .line 201
    .line 202
    iput-wide v0, p0, Lcom/google/protobuf/p$s$b;->g:D

    .line 203
    .line 204
    iget v0, p0, Lcom/google/protobuf/p$s$b;->a:I

    .line 205
    .line 206
    or-int/lit8 v0, v0, 0x10

    .line 207
    .line 208
    iput v0, p0, Lcom/google/protobuf/p$s$b;->a:I

    .line 209
    .line 210
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 211
    .line 212
    .line 213
    :cond_a
    invoke-virtual {p1}, Lcom/google/protobuf/p$s;->g()Z

    .line 214
    .line 215
    .line 216
    move-result v0

    .line 217
    if-eqz v0, :cond_b

    .line 218
    .line 219
    iget-object v0, p1, Lcom/google/protobuf/p$s;->g:Lcom/google/protobuf/h;

    .line 220
    .line 221
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 222
    .line 223
    .line 224
    iput-object v0, p0, Lcom/google/protobuf/p$s$b;->h:Lcom/google/protobuf/h;

    .line 225
    .line 226
    iget v0, p0, Lcom/google/protobuf/p$s$b;->a:I

    .line 227
    .line 228
    or-int/lit8 v0, v0, 0x20

    .line 229
    .line 230
    iput v0, p0, Lcom/google/protobuf/p$s$b;->a:I

    .line 231
    .line 232
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 233
    .line 234
    .line 235
    :cond_b
    invoke-virtual {p1}, Lcom/google/protobuf/p$s;->c()Z

    .line 236
    .line 237
    .line 238
    move-result v0

    .line 239
    if-eqz v0, :cond_c

    .line 240
    .line 241
    iget-object v0, p1, Lcom/google/protobuf/p$s;->h:Ljava/io/Serializable;

    .line 242
    .line 243
    iput-object v0, p0, Lcom/google/protobuf/p$s$b;->j:Ljava/io/Serializable;

    .line 244
    .line 245
    iget v0, p0, Lcom/google/protobuf/p$s$b;->a:I

    .line 246
    .line 247
    or-int/lit8 v0, v0, 0x40

    .line 248
    .line 249
    iput v0, p0, Lcom/google/protobuf/p$s$b;->a:I

    .line 250
    .line 251
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 252
    .line 253
    .line 254
    :cond_c
    iget-object p1, p1, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 255
    .line 256
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    .line 257
    .line 258
    .line 259
    move-result-object p1

    .line 260
    check-cast p1, Lcom/google/protobuf/p$s$b;

    .line 261
    .line 262
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 263
    .line 264
    .line 265
    return-void
.end method

.method public final bridge synthetic clear()Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/google/protobuf/p$s$b;->b()V

    return-object p0
.end method

.method public final bridge synthetic clear()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/p$s$b;->b()V

    return-object p0
.end method

.method public final bridge synthetic clear()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/google/protobuf/p$s$b;->b()V

    return-object p0
.end method

.method public final bridge synthetic clear()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/google/protobuf/p$s$b;->b()V

    return-object p0
.end method

.method public final clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$s$b;

    return-object p0
.end method

.method public final clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$s$b;

    return-object p0
.end method

.method public final clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$s$b;

    return-object p0
.end method

.method public final clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$s$b;

    return-object p0
.end method

.method public final clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$s$b;

    return-object p0
.end method

.method public final clone()Lcom/google/protobuf/I$b;
    .locals 0

    .line 3
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$s$b;

    return-object p0
.end method

.method public final clone()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$s$b;

    return-object p0
.end method

.method public final clone()Lcom/google/protobuf/b$a;
    .locals 0

    .line 2
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$s$b;

    return-object p0
.end method

.method public final clone()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 4
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$s$b;

    return-object p0
.end method

.method public final clone()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 5
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$s$b;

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

    check-cast p0, Lcom/google/protobuf/p$s$b;

    return-object p0
.end method

.method public final e(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V
    .locals 5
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
    if-nez v0, :cond_b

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
    if-eqz v1, :cond_1

    .line 13
    .line 14
    const/16 v3, 0x12

    .line 15
    .line 16
    if-eq v1, v3, :cond_8

    .line 17
    .line 18
    const/16 v3, 0x1a

    .line 19
    .line 20
    if-eq v1, v3, :cond_7

    .line 21
    .line 22
    const/16 v3, 0x20

    .line 23
    .line 24
    if-eq v1, v3, :cond_6

    .line 25
    .line 26
    const/16 v4, 0x28

    .line 27
    .line 28
    if-eq v1, v4, :cond_5

    .line 29
    .line 30
    const/16 v4, 0x31

    .line 31
    .line 32
    if-eq v1, v4, :cond_4

    .line 33
    .line 34
    const/16 v4, 0x3a

    .line 35
    .line 36
    if-eq v1, v4, :cond_3

    .line 37
    .line 38
    const/16 v3, 0x42

    .line 39
    .line 40
    if-eq v1, v3, :cond_2

    .line 41
    .line 42
    invoke-super {p0, p1, p2, v1}, Lcom/google/protobuf/I$b;->parseUnknownField(Lcom/google/protobuf/i;Lcom/google/protobuf/x;I)Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-nez v1, :cond_0

    .line 47
    .line 48
    :cond_1
    move v0, v2

    .line 49
    goto :goto_0

    .line 50
    :catchall_0
    move-exception p1

    .line 51
    goto/16 :goto_2

    .line 52
    .line 53
    :catch_0
    move-exception p1

    .line 54
    goto/16 :goto_1

    .line 55
    .line 56
    :cond_2
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    iput-object v1, p0, Lcom/google/protobuf/p$s$b;->j:Ljava/io/Serializable;

    .line 61
    .line 62
    iget v1, p0, Lcom/google/protobuf/p$s$b;->a:I

    .line 63
    .line 64
    or-int/lit8 v1, v1, 0x40

    .line 65
    .line 66
    iput v1, p0, Lcom/google/protobuf/p$s$b;->a:I

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_3
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    iput-object v1, p0, Lcom/google/protobuf/p$s$b;->h:Lcom/google/protobuf/h;

    .line 74
    .line 75
    iget v1, p0, Lcom/google/protobuf/p$s$b;->a:I

    .line 76
    .line 77
    or-int/2addr v1, v3

    .line 78
    iput v1, p0, Lcom/google/protobuf/p$s$b;->a:I

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_4
    invoke-virtual {p1}, Lcom/google/protobuf/i;->n()D

    .line 82
    .line 83
    .line 84
    move-result-wide v1

    .line 85
    iput-wide v1, p0, Lcom/google/protobuf/p$s$b;->g:D

    .line 86
    .line 87
    iget v1, p0, Lcom/google/protobuf/p$s$b;->a:I

    .line 88
    .line 89
    or-int/lit8 v1, v1, 0x10

    .line 90
    .line 91
    iput v1, p0, Lcom/google/protobuf/p$s$b;->a:I

    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_5
    invoke-virtual {p1}, Lcom/google/protobuf/i;->u()J

    .line 95
    .line 96
    .line 97
    move-result-wide v1

    .line 98
    iput-wide v1, p0, Lcom/google/protobuf/p$s$b;->f:J

    .line 99
    .line 100
    iget v1, p0, Lcom/google/protobuf/p$s$b;->a:I

    .line 101
    .line 102
    or-int/lit8 v1, v1, 0x8

    .line 103
    .line 104
    iput v1, p0, Lcom/google/protobuf/p$s$b;->a:I

    .line 105
    .line 106
    goto :goto_0

    .line 107
    :cond_6
    invoke-virtual {p1}, Lcom/google/protobuf/i;->H()J

    .line 108
    .line 109
    .line 110
    move-result-wide v1

    .line 111
    iput-wide v1, p0, Lcom/google/protobuf/p$s$b;->e:J

    .line 112
    .line 113
    iget v1, p0, Lcom/google/protobuf/p$s$b;->a:I

    .line 114
    .line 115
    or-int/lit8 v1, v1, 0x4

    .line 116
    .line 117
    iput v1, p0, Lcom/google/protobuf/p$s$b;->a:I

    .line 118
    .line 119
    goto :goto_0

    .line 120
    :cond_7
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    iput-object v1, p0, Lcom/google/protobuf/p$s$b;->d:Ljava/io/Serializable;

    .line 125
    .line 126
    iget v1, p0, Lcom/google/protobuf/p$s$b;->a:I

    .line 127
    .line 128
    or-int/lit8 v1, v1, 0x2

    .line 129
    .line 130
    iput v1, p0, Lcom/google/protobuf/p$s$b;->a:I

    .line 131
    .line 132
    goto :goto_0

    .line 133
    :cond_8
    sget-object v1, Lcom/google/protobuf/p$s$c;->f:Lcom/google/protobuf/p$s$c$a;

    .line 134
    .line 135
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->v(Lcom/google/protobuf/s0;Lcom/google/protobuf/x;)Lcom/google/protobuf/g0;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    check-cast v1, Lcom/google/protobuf/p$s$c;

    .line 140
    .line 141
    iget-object v3, p0, Lcom/google/protobuf/p$s$b;->c:Lcom/google/protobuf/z0;

    .line 142
    .line 143
    if-nez v3, :cond_a

    .line 144
    .line 145
    iget v3, p0, Lcom/google/protobuf/p$s$b;->a:I

    .line 146
    .line 147
    and-int/2addr v3, v2

    .line 148
    if-nez v3, :cond_9

    .line 149
    .line 150
    new-instance v3, Ljava/util/ArrayList;

    .line 151
    .line 152
    iget-object v4, p0, Lcom/google/protobuf/p$s$b;->b:Ljava/util/List;

    .line 153
    .line 154
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 155
    .line 156
    .line 157
    iput-object v3, p0, Lcom/google/protobuf/p$s$b;->b:Ljava/util/List;

    .line 158
    .line 159
    iget v3, p0, Lcom/google/protobuf/p$s$b;->a:I

    .line 160
    .line 161
    or-int/2addr v2, v3

    .line 162
    iput v2, p0, Lcom/google/protobuf/p$s$b;->a:I

    .line 163
    .line 164
    :cond_9
    iget-object v2, p0, Lcom/google/protobuf/p$s$b;->b:Ljava/util/List;

    .line 165
    .line 166
    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    goto/16 :goto_0

    .line 170
    .line 171
    :cond_a
    invoke-virtual {v3, v1}, Lcom/google/protobuf/z0;->f(Lcom/google/protobuf/a;)V
    :try_end_0
    .catch Lcom/google/protobuf/L; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 172
    .line 173
    .line 174
    goto/16 :goto_0

    .line 175
    .line 176
    :goto_1
    :try_start_1
    invoke-virtual {p1}, Lcom/google/protobuf/L;->i()Ljava/io/IOException;

    .line 177
    .line 178
    .line 179
    move-result-object p1

    .line 180
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 181
    :goto_2
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 182
    .line 183
    .line 184
    throw p1

    .line 185
    :cond_b
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 186
    .line 187
    .line 188
    return-void
.end method

.method public final getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    sget-object p0, Lcom/google/protobuf/p$s;->k:Lcom/google/protobuf/p$s;

    return-object p0
.end method

.method public final getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    sget-object p0, Lcom/google/protobuf/p$s;->k:Lcom/google/protobuf/p$s;

    return-object p0
.end method

.method public final getDescriptorForType()Lcom/google/protobuf/q$b;
    .locals 0

    .line 1
    sget-object p0, Lcom/google/protobuf/p;->O:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public final internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;
    .locals 2

    .line 1
    sget-object p0, Lcom/google/protobuf/p;->P:Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    const-class v0, Lcom/google/protobuf/p$s;

    .line 4
    .line 5
    const-class v1, Lcom/google/protobuf/p$s$b;

    .line 6
    .line 7
    invoke-virtual {p0, v0, v1}, Lcom/google/protobuf/I$f;->c(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    return-object p0
.end method

.method public final isInitialized()Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    iget-object v2, p0, Lcom/google/protobuf/p$s$b;->c:Lcom/google/protobuf/z0;

    .line 4
    .line 5
    if-nez v2, :cond_0

    .line 6
    .line 7
    iget-object v2, p0, Lcom/google/protobuf/p$s$b;->b:Ljava/util/List;

    .line 8
    .line 9
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    goto :goto_1

    .line 14
    :cond_0
    iget-object v2, v2, Lcom/google/protobuf/z0;->b:Ljava/util/List;

    .line 15
    .line 16
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    :goto_1
    if-ge v1, v2, :cond_3

    .line 21
    .line 22
    iget-object v2, p0, Lcom/google/protobuf/p$s$b;->c:Lcom/google/protobuf/z0;

    .line 23
    .line 24
    if-nez v2, :cond_1

    .line 25
    .line 26
    iget-object v2, p0, Lcom/google/protobuf/p$s$b;->b:Ljava/util/List;

    .line 27
    .line 28
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    check-cast v2, Lcom/google/protobuf/p$s$c;

    .line 33
    .line 34
    goto :goto_2

    .line 35
    :cond_1
    invoke-virtual {v2, v1, v0}, Lcom/google/protobuf/z0;->m(IZ)Lcom/google/protobuf/a;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    check-cast v2, Lcom/google/protobuf/p$s$c;

    .line 40
    .line 41
    :goto_2
    invoke-virtual {v2}, Lcom/google/protobuf/p$s$c;->isInitialized()Z

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-nez v2, :cond_2

    .line 46
    .line 47
    return v0

    .line 48
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_3
    const/4 p0, 0x1

    .line 52
    return p0
.end method

.method public final mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;
    .locals 1

    .line 5
    instance-of v0, p1, Lcom/google/protobuf/p$s;

    if-eqz v0, :cond_0

    .line 6
    check-cast p1, Lcom/google/protobuf/p$s;

    invoke-virtual {p0, p1}, Lcom/google/protobuf/p$s$b;->c(Lcom/google/protobuf/p$s;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/google/protobuf/p$s$b;->e(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/google/protobuf/p$s$b;->e(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V

    return-object p0
.end method

.method public final mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/d0$a;
    .locals 1

    .line 8
    instance-of v0, p1, Lcom/google/protobuf/p$s;

    if-eqz v0, :cond_0

    .line 9
    check-cast p1, Lcom/google/protobuf/p$s;

    invoke-virtual {p0, p1}, Lcom/google/protobuf/p$s$b;->c(Lcom/google/protobuf/p$s;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/google/protobuf/p$s$b;->e(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/google/protobuf/p$s$b;->e(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V

    return-object p0
.end method

.method public final mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$s$b;

    return-object p0
.end method

.method public final mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$s$b;

    return-object p0
.end method

.method public final mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$s$b;

    return-object p0
.end method

.method public final setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$s$b;

    return-object p0
.end method

.method public final setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$s$b;

    return-object p0
.end method

.method public final setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/google/protobuf/I$b;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$s$b;

    return-object p0
.end method

.method public final setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-super {p0, p1, p2, p3}, Lcom/google/protobuf/I$b;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$s$b;

    return-object p0
.end method

.method public final setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$s$b;

    return-object p0
.end method

.method public final setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$s$b;

    return-object p0
.end method
