.class public final Lcom/google/protobuf/q$b;
.super Lcom/google/protobuf/q$i;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/protobuf/q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field public final a:Lcom/google/protobuf/p$a;

.field public final b:Ljava/lang/String;

.field public final c:Lcom/google/protobuf/q$h;

.field public final d:[Lcom/google/protobuf/q$b;

.field public final e:[Lcom/google/protobuf/q$e;

.field public final f:[Lcom/google/protobuf/q$g;

.field public final g:[Lcom/google/protobuf/q$g;

.field public final h:[Lcom/google/protobuf/q$g;

.field public final j:[Lcom/google/protobuf/q$k;

.field public final k:[I

.field public final l:[I


# direct methods
.method public constructor <init>(Lcom/google/protobuf/p$a;Lcom/google/protobuf/q$h;Lcom/google/protobuf/q$b;)V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/q$d;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/google/protobuf/q$i;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/google/protobuf/q$b;->a:Lcom/google/protobuf/p$a;

    .line 3
    invoke-virtual {p1}, Lcom/google/protobuf/p$a;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-static {p2, p3, v0}, Lcom/google/protobuf/q;->a(Lcom/google/protobuf/q$h;Lcom/google/protobuf/q$b;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/google/protobuf/q$b;->b:Ljava/lang/String;

    .line 4
    iput-object p2, p0, Lcom/google/protobuf/q$b;->c:Lcom/google/protobuf/q$h;

    .line 5
    iget-object v0, p1, Lcom/google/protobuf/p$a;->h:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-lez v0, :cond_0

    .line 6
    iget-object v0, p1, Lcom/google/protobuf/p$a;->h:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    .line 7
    new-array v0, v0, [Lcom/google/protobuf/q$k;

    goto :goto_0

    .line 8
    :cond_0
    sget-object v0, Lcom/google/protobuf/q;->g:[Lcom/google/protobuf/q$k;

    .line 9
    :goto_0
    iput-object v0, p0, Lcom/google/protobuf/q$b;->j:[Lcom/google/protobuf/q$k;

    const/4 v6, 0x0

    move v0, v6

    .line 10
    :goto_1
    iget-object v1, p1, Lcom/google/protobuf/p$a;->h:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-ge v0, v1, :cond_1

    .line 11
    iget-object v1, p0, Lcom/google/protobuf/q$b;->j:[Lcom/google/protobuf/q$k;

    new-instance v4, Lcom/google/protobuf/q$k;

    .line 12
    iget-object v5, p1, Lcom/google/protobuf/p$a;->h:Ljava/util/List;

    invoke-interface {v5, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/google/protobuf/p$n;

    .line 13
    invoke-direct {v4, v5, p2, p0, v0}, Lcom/google/protobuf/q$k;-><init>(Lcom/google/protobuf/p$n;Lcom/google/protobuf/q$h;Lcom/google/protobuf/q$b;I)V

    aput-object v4, v1, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    .line 14
    :cond_1
    iget-object v0, p1, Lcom/google/protobuf/p$a;->e:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-lez v0, :cond_2

    .line 15
    iget-object v0, p1, Lcom/google/protobuf/p$a;->e:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    .line 16
    new-array v0, v0, [Lcom/google/protobuf/q$b;

    goto :goto_2

    .line 17
    :cond_2
    sget-object v0, Lcom/google/protobuf/q;->c:[Lcom/google/protobuf/q$b;

    .line 18
    :goto_2
    iput-object v0, p0, Lcom/google/protobuf/q$b;->d:[Lcom/google/protobuf/q$b;

    move v0, v6

    .line 19
    :goto_3
    iget-object v1, p1, Lcom/google/protobuf/p$a;->e:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-ge v0, v1, :cond_3

    .line 20
    iget-object v1, p0, Lcom/google/protobuf/q$b;->d:[Lcom/google/protobuf/q$b;

    new-instance v4, Lcom/google/protobuf/q$b;

    .line 21
    iget-object v5, p1, Lcom/google/protobuf/p$a;->e:Ljava/util/List;

    invoke-interface {v5, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/google/protobuf/p$a;

    .line 22
    invoke-direct {v4, v5, p2, p0}, Lcom/google/protobuf/q$b;-><init>(Lcom/google/protobuf/p$a;Lcom/google/protobuf/q$h;Lcom/google/protobuf/q$b;)V

    aput-object v4, v1, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_3

    .line 23
    :cond_3
    iget-object v0, p1, Lcom/google/protobuf/p$a;->f:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-lez v0, :cond_4

    .line 24
    iget-object v0, p1, Lcom/google/protobuf/p$a;->f:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    .line 25
    new-array v0, v0, [Lcom/google/protobuf/q$e;

    goto :goto_4

    .line 26
    :cond_4
    sget-object v0, Lcom/google/protobuf/q;->e:[Lcom/google/protobuf/q$e;

    .line 27
    :goto_4
    iput-object v0, p0, Lcom/google/protobuf/q$b;->e:[Lcom/google/protobuf/q$e;

    move v0, v6

    .line 28
    :goto_5
    iget-object v1, p1, Lcom/google/protobuf/p$a;->f:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-ge v0, v1, :cond_5

    .line 29
    iget-object v1, p0, Lcom/google/protobuf/q$b;->e:[Lcom/google/protobuf/q$e;

    new-instance v4, Lcom/google/protobuf/q$e;

    .line 30
    iget-object v5, p1, Lcom/google/protobuf/p$a;->f:Ljava/util/List;

    invoke-interface {v5, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/google/protobuf/p$b;

    .line 31
    invoke-direct {v4, v5, p2, p0}, Lcom/google/protobuf/q$e;-><init>(Lcom/google/protobuf/p$b;Lcom/google/protobuf/q$h;Lcom/google/protobuf/q$b;)V

    aput-object v4, v1, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_5

    .line 32
    :cond_5
    iget-object v0, p1, Lcom/google/protobuf/p$a;->c:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-lez v0, :cond_6

    .line 33
    iget-object v0, p1, Lcom/google/protobuf/p$a;->c:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    .line 34
    new-array v0, v0, [Lcom/google/protobuf/q$g;

    goto :goto_6

    .line 35
    :cond_6
    sget-object v0, Lcom/google/protobuf/q;->d:[Lcom/google/protobuf/q$g;

    .line 36
    :goto_6
    iput-object v0, p0, Lcom/google/protobuf/q$b;->f:[Lcom/google/protobuf/q$g;

    move v4, v6

    .line 37
    :goto_7
    iget-object v0, p1, Lcom/google/protobuf/p$a;->c:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-ge v4, v0, :cond_7

    .line 38
    iget-object v7, p0, Lcom/google/protobuf/q$b;->f:[Lcom/google/protobuf/q$g;

    new-instance v0, Lcom/google/protobuf/q$g;

    .line 39
    iget-object v1, p1, Lcom/google/protobuf/p$a;->c:Ljava/util/List;

    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/google/protobuf/p$g;

    const/4 v5, 0x0

    move-object v3, p0

    move-object v2, p2

    .line 40
    invoke-direct/range {v0 .. v5}, Lcom/google/protobuf/q$g;-><init>(Lcom/google/protobuf/p$g;Lcom/google/protobuf/q$h;Lcom/google/protobuf/q$b;IZ)V

    aput-object v0, v7, v4

    add-int/lit8 v4, v4, 0x1

    goto :goto_7

    .line 41
    :cond_7
    iget-object v0, p1, Lcom/google/protobuf/p$a;->c:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-lez v0, :cond_8

    .line 42
    iget-object v0, p0, Lcom/google/protobuf/q$b;->f:[Lcom/google/protobuf/q$g;

    invoke-virtual {v0}, [Lcom/google/protobuf/q$g;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/google/protobuf/q$g;

    goto :goto_8

    .line 43
    :cond_8
    sget-object v0, Lcom/google/protobuf/q;->d:[Lcom/google/protobuf/q$g;

    .line 44
    :goto_8
    iput-object v0, p0, Lcom/google/protobuf/q$b;->g:[Lcom/google/protobuf/q$g;

    .line 45
    iget-object v0, p1, Lcom/google/protobuf/p$a;->d:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-lez v0, :cond_9

    .line 46
    iget-object v0, p1, Lcom/google/protobuf/p$a;->d:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    .line 47
    new-array v0, v0, [Lcom/google/protobuf/q$g;

    goto :goto_9

    .line 48
    :cond_9
    sget-object v0, Lcom/google/protobuf/q;->d:[Lcom/google/protobuf/q$g;

    .line 49
    :goto_9
    iput-object v0, p0, Lcom/google/protobuf/q$b;->h:[Lcom/google/protobuf/q$g;

    move v4, v6

    .line 50
    :goto_a
    iget-object v0, p1, Lcom/google/protobuf/p$a;->d:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-ge v4, v0, :cond_a

    .line 51
    iget-object v7, p0, Lcom/google/protobuf/q$b;->h:[Lcom/google/protobuf/q$g;

    new-instance v0, Lcom/google/protobuf/q$g;

    .line 52
    iget-object v1, p1, Lcom/google/protobuf/p$a;->d:Ljava/util/List;

    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/google/protobuf/p$g;

    const/4 v5, 0x1

    move-object v3, p0

    move-object v2, p2

    .line 53
    invoke-direct/range {v0 .. v5}, Lcom/google/protobuf/q$g;-><init>(Lcom/google/protobuf/p$g;Lcom/google/protobuf/q$h;Lcom/google/protobuf/q$b;IZ)V

    aput-object v0, v7, v4

    add-int/lit8 v4, v4, 0x1

    goto :goto_a

    :cond_a
    move v0, v6

    .line 54
    :goto_b
    iget-object v1, p1, Lcom/google/protobuf/p$a;->h:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-ge v0, v1, :cond_b

    .line 55
    iget-object v1, p0, Lcom/google/protobuf/q$b;->j:[Lcom/google/protobuf/q$k;

    aget-object v1, v1, v0

    .line 56
    iget v4, v1, Lcom/google/protobuf/q$k;->f:I

    .line 57
    new-array v4, v4, [Lcom/google/protobuf/q$g;

    .line 58
    iput-object v4, v1, Lcom/google/protobuf/q$k;->g:[Lcom/google/protobuf/q$g;

    .line 59
    iput v6, v1, Lcom/google/protobuf/q$k;->f:I

    add-int/lit8 v0, v0, 0x1

    goto :goto_b

    :cond_b
    move v0, v6

    .line 60
    :goto_c
    iget-object v1, p1, Lcom/google/protobuf/p$a;->c:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-ge v0, v1, :cond_d

    .line 61
    iget-object v1, p0, Lcom/google/protobuf/q$b;->f:[Lcom/google/protobuf/q$g;

    aget-object v1, v1, v0

    .line 62
    iget-object v4, v1, Lcom/google/protobuf/q$g;->k:Lcom/google/protobuf/q$k;

    if-eqz v4, :cond_c

    .line 63
    iget-object v5, v4, Lcom/google/protobuf/q$k;->g:[Lcom/google/protobuf/q$g;

    .line 64
    iget v7, v4, Lcom/google/protobuf/q$k;->f:I

    add-int/lit8 v8, v7, 0x1

    iput v8, v4, Lcom/google/protobuf/q$k;->f:I

    .line 65
    aput-object v1, v5, v7

    :cond_c
    add-int/lit8 v0, v0, 0x1

    goto :goto_c

    .line 66
    :cond_d
    iget-object v0, p0, Lcom/google/protobuf/q$b;->j:[Lcom/google/protobuf/q$k;

    array-length v1, v0

    move v4, v6

    move v5, v4

    :goto_d
    if-ge v4, v1, :cond_10

    aget-object v7, v0, v4

    .line 67
    invoke-virtual {v7}, Lcom/google/protobuf/q$k;->o()Z

    move-result v7

    if-eqz v7, :cond_e

    add-int/lit8 v5, v5, 0x1

    goto :goto_e

    :cond_e
    if-gtz v5, :cond_f

    :goto_e
    add-int/lit8 v4, v4, 0x1

    goto :goto_d

    .line 68
    :cond_f
    new-instance v0, Lcom/google/protobuf/q$d;

    .line 69
    const-string v1, "Synthetic oneofs must come last."

    invoke-direct {v0, p0, v1}, Lcom/google/protobuf/q$d;-><init>(Lcom/google/protobuf/q$i;Ljava/lang/String;)V

    .line 70
    throw v0

    .line 71
    :cond_10
    iget-object v0, p0, Lcom/google/protobuf/q$b;->j:[Lcom/google/protobuf/q$k;

    array-length v0, v0

    .line 72
    iget-object v0, p2, Lcom/google/protobuf/q$h;->g:Lcom/google/protobuf/q$c;

    .line 73
    invoke-virtual {v0, p0}, Lcom/google/protobuf/q$c;->b(Lcom/google/protobuf/q$i;)V

    .line 74
    iget-object v0, p1, Lcom/google/protobuf/p$a;->g:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-lez v0, :cond_12

    .line 75
    iget-object v0, p1, Lcom/google/protobuf/p$a;->g:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    .line 76
    new-array v0, v0, [I

    iput-object v0, p0, Lcom/google/protobuf/q$b;->k:[I

    .line 77
    iget-object v0, p1, Lcom/google/protobuf/p$a;->g:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    .line 78
    new-array v0, v0, [I

    iput-object v0, p0, Lcom/google/protobuf/q$b;->l:[I

    .line 79
    iget-object v0, p1, Lcom/google/protobuf/p$a;->g:Ljava/util/List;

    .line 80
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_f
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_11

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/google/protobuf/p$a$c;

    .line 81
    iget-object v2, p0, Lcom/google/protobuf/q$b;->k:[I

    .line 82
    iget v4, v1, Lcom/google/protobuf/p$a$c;->b:I

    .line 83
    aput v4, v2, v6

    .line 84
    iget-object v2, p0, Lcom/google/protobuf/q$b;->l:[I

    .line 85
    iget v1, v1, Lcom/google/protobuf/p$a$c;->c:I

    .line 86
    aput v1, v2, v6

    add-int/lit8 v6, v6, 0x1

    goto :goto_f

    .line 87
    :cond_11
    iget-object v0, p0, Lcom/google/protobuf/q$b;->k:[I

    invoke-static {v0}, Ljava/util/Arrays;->sort([I)V

    .line 88
    iget-object v0, p0, Lcom/google/protobuf/q$b;->l:[I

    invoke-static {v0}, Ljava/util/Arrays;->sort([I)V

    return-void

    .line 89
    :cond_12
    sget-object v0, Lcom/google/protobuf/q;->b:[I

    .line 90
    iput-object v0, p0, Lcom/google/protobuf/q$b;->k:[I

    .line 91
    iput-object v0, p0, Lcom/google/protobuf/q$b;->l:[I

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/q$d;
        }
    .end annotation

    .line 92
    invoke-direct {p0}, Lcom/google/protobuf/q$i;-><init>()V

    const/16 v0, 0x2e

    .line 93
    invoke-virtual {p1, v0}, Ljava/lang/String;->lastIndexOf(I)I

    move-result v0

    const/4 v1, -0x1

    if-eq v0, v1, :cond_0

    add-int/lit8 v1, v0, 0x1

    .line 94
    invoke-virtual {p1, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    .line 95
    invoke-virtual {p1, v2, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    .line 96
    :cond_0
    const-string v0, ""

    move-object v1, p1

    .line 97
    :goto_0
    sget-object v2, Lcom/google/protobuf/p$a;->y:Lcom/google/protobuf/p$a;

    invoke-virtual {v2}, Lcom/google/protobuf/p$a;->b()Lcom/google/protobuf/p$a$b;

    move-result-object v2

    .line 98
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 99
    iput-object v1, v2, Lcom/google/protobuf/p$a$b;->b:Ljava/io/Serializable;

    .line 100
    iget v1, v2, Lcom/google/protobuf/p$a$b;->a:I

    const/4 v3, 0x1

    or-int/2addr v1, v3

    iput v1, v2, Lcom/google/protobuf/p$a$b;->a:I

    .line 101
    invoke-virtual {v2}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 102
    sget-object v1, Lcom/google/protobuf/p$a$c;->f:Lcom/google/protobuf/p$a$c;

    invoke-virtual {v1}, Lcom/google/protobuf/p$a$c;->c()Lcom/google/protobuf/p$a$c$b;

    move-result-object v1

    .line 103
    iput v3, v1, Lcom/google/protobuf/p$a$c$b;->b:I

    .line 104
    iget v4, v1, Lcom/google/protobuf/p$a$c$b;->a:I

    or-int/2addr v4, v3

    iput v4, v1, Lcom/google/protobuf/p$a$c$b;->a:I

    .line 105
    invoke-virtual {v1}, Lcom/google/protobuf/I$b;->onChanged()V

    const/high16 v4, 0x20000000

    .line 106
    iput v4, v1, Lcom/google/protobuf/p$a$c$b;->c:I

    .line 107
    iget v5, v1, Lcom/google/protobuf/p$a$c$b;->a:I

    or-int/lit8 v5, v5, 0x2

    iput v5, v1, Lcom/google/protobuf/p$a$c$b;->a:I

    .line 108
    invoke-virtual {v1}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 109
    invoke-virtual {v1}, Lcom/google/protobuf/p$a$c$b;->a()Lcom/google/protobuf/p$a$c;

    move-result-object v1

    .line 110
    invoke-virtual {v1}, Lcom/google/protobuf/p$a$c;->isInitialized()Z

    move-result v5

    if-eqz v5, :cond_3

    .line 111
    iget-object v5, v2, Lcom/google/protobuf/p$a$b;->x:Lcom/google/protobuf/z0;

    if-nez v5, :cond_1

    .line 112
    invoke-virtual {v2}, Lcom/google/protobuf/p$a$b;->c()V

    .line 113
    iget-object v5, v2, Lcom/google/protobuf/p$a$b;->l:Ljava/util/List;

    invoke-interface {v5, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 114
    invoke-virtual {v2}, Lcom/google/protobuf/I$b;->onChanged()V

    goto :goto_1

    .line 115
    :cond_1
    invoke-virtual {v5, v1}, Lcom/google/protobuf/z0;->f(Lcom/google/protobuf/a;)V

    .line 116
    :goto_1
    invoke-virtual {v2}, Lcom/google/protobuf/p$a$b;->a()Lcom/google/protobuf/p$a;

    move-result-object v1

    .line 117
    invoke-virtual {v1}, Lcom/google/protobuf/p$a;->isInitialized()Z

    move-result v2

    if-eqz v2, :cond_2

    .line 118
    iput-object v1, p0, Lcom/google/protobuf/q$b;->a:Lcom/google/protobuf/p$a;

    .line 119
    iput-object p1, p0, Lcom/google/protobuf/q$b;->b:Ljava/lang/String;

    .line 120
    sget-object p1, Lcom/google/protobuf/q;->c:[Lcom/google/protobuf/q$b;

    .line 121
    iput-object p1, p0, Lcom/google/protobuf/q$b;->d:[Lcom/google/protobuf/q$b;

    .line 122
    sget-object p1, Lcom/google/protobuf/q;->e:[Lcom/google/protobuf/q$e;

    .line 123
    iput-object p1, p0, Lcom/google/protobuf/q$b;->e:[Lcom/google/protobuf/q$e;

    .line 124
    sget-object p1, Lcom/google/protobuf/q;->d:[Lcom/google/protobuf/q$g;

    .line 125
    iput-object p1, p0, Lcom/google/protobuf/q$b;->f:[Lcom/google/protobuf/q$g;

    .line 126
    iput-object p1, p0, Lcom/google/protobuf/q$b;->g:[Lcom/google/protobuf/q$g;

    .line 127
    iput-object p1, p0, Lcom/google/protobuf/q$b;->h:[Lcom/google/protobuf/q$g;

    .line 128
    sget-object p1, Lcom/google/protobuf/q;->g:[Lcom/google/protobuf/q$k;

    .line 129
    iput-object p1, p0, Lcom/google/protobuf/q$b;->j:[Lcom/google/protobuf/q$k;

    .line 130
    new-instance p1, Lcom/google/protobuf/q$h;

    invoke-direct {p1, v0, p0}, Lcom/google/protobuf/q$h;-><init>(Ljava/lang/String;Lcom/google/protobuf/q$b;)V

    iput-object p1, p0, Lcom/google/protobuf/q$b;->c:Lcom/google/protobuf/q$h;

    .line 131
    filled-new-array {v3}, [I

    move-result-object p1

    iput-object p1, p0, Lcom/google/protobuf/q$b;->k:[I

    .line 132
    filled-new-array {v4}, [I

    move-result-object p1

    iput-object p1, p0, Lcom/google/protobuf/q$b;->l:[I

    return-void

    .line 133
    :cond_2
    invoke-static {v1}, Lcom/google/protobuf/a$a;->newUninitializedMessageException(Lcom/google/protobuf/d0;)Lcom/google/protobuf/K0;

    move-result-object p0

    throw p0

    .line 134
    :cond_3
    invoke-static {v1}, Lcom/google/protobuf/a$a;->newUninitializedMessageException(Lcom/google/protobuf/d0;)Lcom/google/protobuf/K0;

    move-result-object p0

    throw p0
.end method


# virtual methods
.method public final a()Lcom/google/protobuf/q$h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/q$b;->c:Lcom/google/protobuf/q$h;

    .line 2
    .line 3
    return-object p0
.end method

.method public final e()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/q$b;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final g()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/q$b;->a:Lcom/google/protobuf/p$a;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/google/protobuf/p$a;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final n()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/q$b;->a:Lcom/google/protobuf/p$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final o()V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/q$d;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/q$b;->d:[Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    move v3, v2

    .line 6
    :goto_0
    if-ge v3, v1, :cond_0

    .line 7
    .line 8
    aget-object v4, v0, v3

    .line 9
    .line 10
    invoke-virtual {v4}, Lcom/google/protobuf/q$b;->o()V

    .line 11
    .line 12
    .line 13
    add-int/lit8 v3, v3, 0x1

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/google/protobuf/q$b;->f:[Lcom/google/protobuf/q$g;

    .line 17
    .line 18
    array-length v1, v0

    .line 19
    move v3, v2

    .line 20
    :goto_1
    if-ge v3, v1, :cond_1

    .line 21
    .line 22
    aget-object v4, v0, v3

    .line 23
    .line 24
    invoke-static {v4}, Lcom/google/protobuf/q$g;->o(Lcom/google/protobuf/q$g;)V

    .line 25
    .line 26
    .line 27
    add-int/lit8 v3, v3, 0x1

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    iget-object v0, p0, Lcom/google/protobuf/q$b;->g:[Lcom/google/protobuf/q$g;

    .line 31
    .line 32
    invoke-static {v0}, Ljava/util/Arrays;->sort([Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    move v1, v2

    .line 36
    :goto_2
    add-int/lit8 v3, v1, 0x1

    .line 37
    .line 38
    array-length v4, v0

    .line 39
    if-ge v3, v4, :cond_3

    .line 40
    .line 41
    aget-object v1, v0, v1

    .line 42
    .line 43
    aget-object v4, v0, v3

    .line 44
    .line 45
    iget-object v5, v1, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 46
    .line 47
    iget v5, v5, Lcom/google/protobuf/p$g;->c:I

    .line 48
    .line 49
    iget-object v6, v4, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 50
    .line 51
    iget v6, v6, Lcom/google/protobuf/p$g;->c:I

    .line 52
    .line 53
    if-eq v5, v6, :cond_2

    .line 54
    .line 55
    move v1, v3

    .line 56
    goto :goto_2

    .line 57
    :cond_2
    new-instance p0, Lcom/google/protobuf/q$d;

    .line 58
    .line 59
    new-instance v0, Ljava/lang/StringBuilder;

    .line 60
    .line 61
    const-string v2, "Field number "

    .line 62
    .line 63
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    iget-object v2, v4, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 67
    .line 68
    iget v2, v2, Lcom/google/protobuf/p$g;->c:I

    .line 69
    .line 70
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    const-string v2, " has already been used in \""

    .line 74
    .line 75
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    iget-object v2, v4, Lcom/google/protobuf/q$g;->h:Lcom/google/protobuf/q$b;

    .line 79
    .line 80
    iget-object v2, v2, Lcom/google/protobuf/q$b;->b:Ljava/lang/String;

    .line 81
    .line 82
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    const-string v2, "\" by field \""

    .line 86
    .line 87
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    iget-object v1, v1, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 91
    .line 92
    invoke-virtual {v1}, Lcom/google/protobuf/p$g;->getName()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    const-string v1, "\"."

    .line 100
    .line 101
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    invoke-direct {p0, v4, v0}, Lcom/google/protobuf/q$d;-><init>(Lcom/google/protobuf/q$i;Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    throw p0

    .line 112
    :cond_3
    iget-object p0, p0, Lcom/google/protobuf/q$b;->h:[Lcom/google/protobuf/q$g;

    .line 113
    .line 114
    array-length v0, p0

    .line 115
    :goto_3
    if-ge v2, v0, :cond_4

    .line 116
    .line 117
    aget-object v1, p0, v2

    .line 118
    .line 119
    invoke-static {v1}, Lcom/google/protobuf/q$g;->o(Lcom/google/protobuf/q$g;)V

    .line 120
    .line 121
    .line 122
    add-int/lit8 v2, v2, 0x1

    .line 123
    .line 124
    goto :goto_3

    .line 125
    :cond_4
    return-void
.end method

.method public final p(Ljava/lang/String;)Lcom/google/protobuf/q$g;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/q$b;->c:Lcom/google/protobuf/q$h;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/google/protobuf/q$h;->g:Lcom/google/protobuf/q$c;

    .line 4
    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, Lcom/google/protobuf/q$b;->b:Ljava/lang/String;

    .line 11
    .line 12
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const/16 p0, 0x2e

    .line 16
    .line 17
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    sget-object p1, Lcom/google/protobuf/q$c$b;->ALL_SYMBOLS:Lcom/google/protobuf/q$c$b;

    .line 28
    .line 29
    invoke-virtual {v0, p0, p1}, Lcom/google/protobuf/q$c;->c(Ljava/lang/String;Lcom/google/protobuf/q$c$b;)Lcom/google/protobuf/q$i;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    instance-of p1, p0, Lcom/google/protobuf/q$g;

    .line 34
    .line 35
    if-eqz p1, :cond_0

    .line 36
    .line 37
    check-cast p0, Lcom/google/protobuf/q$g;

    .line 38
    .line 39
    return-object p0

    .line 40
    :cond_0
    const/4 p0, 0x0

    .line 41
    return-object p0
.end method

.method public final q(I)Lcom/google/protobuf/q$g;
    .locals 5

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/q$b;->g:[Lcom/google/protobuf/q$g;

    .line 2
    .line 3
    array-length v0, p0

    .line 4
    sget-object v1, Lcom/google/protobuf/q$g;->y:[Lcom/google/protobuf/T0$b;

    .line 5
    .line 6
    sget-object v1, Lcom/google/protobuf/q;->a:Ljava/util/logging/Logger;

    .line 7
    .line 8
    add-int/lit8 v0, v0, -0x1

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    :goto_0
    if-gt v1, v0, :cond_2

    .line 12
    .line 13
    add-int v2, v1, v0

    .line 14
    .line 15
    div-int/lit8 v2, v2, 0x2

    .line 16
    .line 17
    aget-object v3, p0, v2

    .line 18
    .line 19
    iget-object v4, v3, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 20
    .line 21
    iget v4, v4, Lcom/google/protobuf/p$g;->c:I

    .line 22
    .line 23
    if-ge p1, v4, :cond_0

    .line 24
    .line 25
    add-int/lit8 v2, v2, -0x1

    .line 26
    .line 27
    move v0, v2

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    if-le p1, v4, :cond_1

    .line 30
    .line 31
    add-int/lit8 v2, v2, 0x1

    .line 32
    .line 33
    move v1, v2

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    return-object v3

    .line 36
    :cond_2
    const/4 p0, 0x0

    .line 37
    return-object p0
.end method

.method public final r()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/google/protobuf/q$e;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/q$b;->e:[Lcom/google/protobuf/q$e;

    .line 2
    .line 3
    invoke-static {p0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public final s()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/google/protobuf/q$g;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/q$b;->f:[Lcom/google/protobuf/q$g;

    .line 2
    .line 3
    invoke-static {p0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public final t()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/google/protobuf/q$b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/q$b;->d:[Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    invoke-static {p0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public final u()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/google/protobuf/q$k;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/q$b;->j:[Lcom/google/protobuf/q$k;

    .line 2
    .line 3
    invoke-static {p0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method
