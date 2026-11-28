.class public final Lcom/google/protobuf/q$h;
.super Lcom/google/protobuf/q$i;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/protobuf/q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "h"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/protobuf/q$h$a;
    }
.end annotation


# instance fields
.field public final a:Lcom/google/protobuf/p$i;

.field public final b:[Lcom/google/protobuf/q$b;

.field public final c:[Lcom/google/protobuf/q$e;

.field public final d:[Lcom/google/protobuf/q$l;

.field public final e:[Lcom/google/protobuf/q$g;

.field public final f:[Lcom/google/protobuf/q$h;

.field public final g:Lcom/google/protobuf/q$c;


# direct methods
.method public constructor <init>(Lcom/google/protobuf/p$i;[Lcom/google/protobuf/q$h;Lcom/google/protobuf/q$c;)V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/q$d;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/google/protobuf/q$i;-><init>()V

    .line 2
    iput-object p3, p0, Lcom/google/protobuf/q$h;->g:Lcom/google/protobuf/q$c;

    .line 3
    iput-object p1, p0, Lcom/google/protobuf/q$h;->a:Lcom/google/protobuf/p$i;

    .line 4
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 5
    array-length v1, p2

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    if-ge v3, v1, :cond_0

    aget-object v4, p2, v3

    .line 6
    iget-object v5, v4, Lcom/google/protobuf/q$h;->a:Lcom/google/protobuf/p$i;

    .line 7
    invoke-virtual {v5}, Lcom/google/protobuf/p$i;->getName()Ljava/lang/String;

    move-result-object v5

    .line 8
    invoke-virtual {v0, v5, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    .line 9
    :cond_0
    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    move v1, v2

    .line 10
    :goto_1
    iget-object v3, p1, Lcom/google/protobuf/p$i;->e:Lcom/google/protobuf/K$g;

    .line 11
    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    if-ge v1, v3, :cond_3

    .line 12
    iget-object v3, p1, Lcom/google/protobuf/p$i;->e:Lcom/google/protobuf/K$g;

    check-cast v3, Lcom/google/protobuf/J;

    invoke-virtual {v3, v1}, Lcom/google/protobuf/J;->g(I)I

    move-result v3

    if-ltz v3, :cond_2

    .line 13
    iget-object v4, p1, Lcom/google/protobuf/p$i;->d:Lcom/google/protobuf/Q;

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v4

    if-ge v3, v4, :cond_2

    .line 14
    iget-object v4, p1, Lcom/google/protobuf/p$i;->d:Lcom/google/protobuf/Q;

    invoke-interface {v4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    .line 15
    invoke-virtual {v0, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/google/protobuf/q$h;

    if-nez v3, :cond_1

    goto :goto_2

    .line 16
    :cond_1
    invoke-virtual {p2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_2
    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    .line 17
    :cond_2
    new-instance p1, Lcom/google/protobuf/q$d;

    const-string p2, "Invalid public dependency index."

    invoke-direct {p1, p0, p2}, Lcom/google/protobuf/q$d;-><init>(Lcom/google/protobuf/q$h;Ljava/lang/String;)V

    throw p1

    .line 18
    :cond_3
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    move-result v0

    new-array v0, v0, [Lcom/google/protobuf/q$h;

    iput-object v0, p0, Lcom/google/protobuf/q$h;->f:[Lcom/google/protobuf/q$h;

    .line 19
    invoke-virtual {p2, v0}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 20
    iget-object p2, p0, Lcom/google/protobuf/q$h;->a:Lcom/google/protobuf/p$i;

    invoke-virtual {p2}, Lcom/google/protobuf/p$i;->b()Ljava/lang/String;

    move-result-object p2

    .line 21
    invoke-virtual {p3, p0, p2}, Lcom/google/protobuf/q$c;->a(Lcom/google/protobuf/q$h;Ljava/lang/String;)V

    .line 22
    iget-object p2, p1, Lcom/google/protobuf/p$i;->g:Ljava/util/List;

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result p2

    if-lez p2, :cond_4

    .line 23
    iget-object p2, p1, Lcom/google/protobuf/p$i;->g:Ljava/util/List;

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result p2

    .line 24
    new-array p2, p2, [Lcom/google/protobuf/q$b;

    goto :goto_3

    .line 25
    :cond_4
    sget-object p2, Lcom/google/protobuf/q;->c:[Lcom/google/protobuf/q$b;

    .line 26
    :goto_3
    iput-object p2, p0, Lcom/google/protobuf/q$h;->b:[Lcom/google/protobuf/q$b;

    move p2, v2

    .line 27
    :goto_4
    iget-object p3, p1, Lcom/google/protobuf/p$i;->g:Ljava/util/List;

    invoke-interface {p3}, Ljava/util/List;->size()I

    move-result p3

    const/4 v0, 0x0

    if-ge p2, p3, :cond_5

    .line 28
    iget-object p3, p0, Lcom/google/protobuf/q$h;->b:[Lcom/google/protobuf/q$b;

    new-instance v1, Lcom/google/protobuf/q$b;

    .line 29
    iget-object v3, p1, Lcom/google/protobuf/p$i;->g:Ljava/util/List;

    invoke-interface {v3, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/google/protobuf/p$a;

    .line 30
    invoke-direct {v1, v3, p0, v0}, Lcom/google/protobuf/q$b;-><init>(Lcom/google/protobuf/p$a;Lcom/google/protobuf/q$h;Lcom/google/protobuf/q$b;)V

    .line 31
    aput-object v1, p3, p2

    add-int/lit8 p2, p2, 0x1

    goto :goto_4

    .line 32
    :cond_5
    iget-object p2, p1, Lcom/google/protobuf/p$i;->h:Ljava/util/List;

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result p2

    if-lez p2, :cond_6

    .line 33
    iget-object p2, p1, Lcom/google/protobuf/p$i;->h:Ljava/util/List;

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result p2

    .line 34
    new-array p2, p2, [Lcom/google/protobuf/q$e;

    goto :goto_5

    .line 35
    :cond_6
    sget-object p2, Lcom/google/protobuf/q;->e:[Lcom/google/protobuf/q$e;

    .line 36
    :goto_5
    iput-object p2, p0, Lcom/google/protobuf/q$h;->c:[Lcom/google/protobuf/q$e;

    move p2, v2

    .line 37
    :goto_6
    iget-object p3, p1, Lcom/google/protobuf/p$i;->h:Ljava/util/List;

    invoke-interface {p3}, Ljava/util/List;->size()I

    move-result p3

    if-ge p2, p3, :cond_7

    .line 38
    iget-object p3, p0, Lcom/google/protobuf/q$h;->c:[Lcom/google/protobuf/q$e;

    new-instance v1, Lcom/google/protobuf/q$e;

    .line 39
    iget-object v3, p1, Lcom/google/protobuf/p$i;->h:Ljava/util/List;

    invoke-interface {v3, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/google/protobuf/p$b;

    .line 40
    invoke-direct {v1, v3, p0, v0}, Lcom/google/protobuf/q$e;-><init>(Lcom/google/protobuf/p$b;Lcom/google/protobuf/q$h;Lcom/google/protobuf/q$b;)V

    aput-object v1, p3, p2

    add-int/lit8 p2, p2, 0x1

    goto :goto_6

    .line 41
    :cond_7
    iget-object p2, p1, Lcom/google/protobuf/p$i;->j:Ljava/util/List;

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result p2

    if-lez p2, :cond_8

    .line 42
    iget-object p2, p1, Lcom/google/protobuf/p$i;->j:Ljava/util/List;

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result p2

    .line 43
    new-array p2, p2, [Lcom/google/protobuf/q$l;

    goto :goto_7

    .line 44
    :cond_8
    sget-object p2, Lcom/google/protobuf/q;->f:[Lcom/google/protobuf/q$l;

    .line 45
    :goto_7
    iput-object p2, p0, Lcom/google/protobuf/q$h;->d:[Lcom/google/protobuf/q$l;

    move p2, v2

    .line 46
    :goto_8
    iget-object p3, p1, Lcom/google/protobuf/p$i;->j:Ljava/util/List;

    invoke-interface {p3}, Ljava/util/List;->size()I

    move-result p3

    if-ge p2, p3, :cond_9

    .line 47
    iget-object p3, p0, Lcom/google/protobuf/q$h;->d:[Lcom/google/protobuf/q$l;

    new-instance v0, Lcom/google/protobuf/q$l;

    .line 48
    iget-object v1, p1, Lcom/google/protobuf/p$i;->j:Ljava/util/List;

    invoke-interface {v1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/google/protobuf/p$p;

    .line 49
    invoke-direct {v0, v1, p0}, Lcom/google/protobuf/q$l;-><init>(Lcom/google/protobuf/p$p;Lcom/google/protobuf/q$h;)V

    aput-object v0, p3, p2

    add-int/lit8 p2, p2, 0x1

    goto :goto_8

    .line 50
    :cond_9
    iget-object p2, p1, Lcom/google/protobuf/p$i;->k:Ljava/util/List;

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result p2

    if-lez p2, :cond_a

    .line 51
    iget-object p2, p1, Lcom/google/protobuf/p$i;->k:Ljava/util/List;

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result p2

    .line 52
    new-array p2, p2, [Lcom/google/protobuf/q$g;

    goto :goto_9

    .line 53
    :cond_a
    sget-object p2, Lcom/google/protobuf/q;->d:[Lcom/google/protobuf/q$g;

    .line 54
    :goto_9
    iput-object p2, p0, Lcom/google/protobuf/q$h;->e:[Lcom/google/protobuf/q$g;

    move v7, v2

    .line 55
    :goto_a
    iget-object p2, p1, Lcom/google/protobuf/p$i;->k:Ljava/util/List;

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result p2

    if-ge v7, p2, :cond_b

    .line 56
    iget-object p2, p0, Lcom/google/protobuf/q$h;->e:[Lcom/google/protobuf/q$g;

    new-instance v3, Lcom/google/protobuf/q$g;

    .line 57
    iget-object p3, p1, Lcom/google/protobuf/p$i;->k:Ljava/util/List;

    invoke-interface {p3, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p3

    move-object v4, p3

    check-cast v4, Lcom/google/protobuf/p$g;

    const/4 v8, 0x1

    const/4 v6, 0x0

    move-object v5, p0

    .line 58
    invoke-direct/range {v3 .. v8}, Lcom/google/protobuf/q$g;-><init>(Lcom/google/protobuf/p$g;Lcom/google/protobuf/q$h;Lcom/google/protobuf/q$b;IZ)V

    aput-object v3, p2, v7

    add-int/lit8 v7, v7, 0x1

    goto :goto_a

    :cond_b
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lcom/google/protobuf/q$b;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/q$d;
        }
    .end annotation

    .line 59
    invoke-direct {p0}, Lcom/google/protobuf/q$i;-><init>()V

    .line 60
    new-instance v0, Lcom/google/protobuf/q$c;

    const/4 v1, 0x0

    new-array v2, v1, [Lcom/google/protobuf/q$h;

    invoke-direct {v0, v2}, Lcom/google/protobuf/q$c;-><init>([Lcom/google/protobuf/q$h;)V

    iput-object v0, p0, Lcom/google/protobuf/q$h;->g:Lcom/google/protobuf/q$c;

    .line 61
    sget-object v2, Lcom/google/protobuf/p$i;->L:Lcom/google/protobuf/p$i;

    invoke-virtual {v2}, Lcom/google/protobuf/p$i;->h()Lcom/google/protobuf/p$i$b;

    move-result-object v2

    .line 62
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 63
    iget-object v4, p2, Lcom/google/protobuf/q$b;->b:Ljava/lang/String;

    .line 64
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, ".placeholder.proto"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    .line 65
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    iput-object v3, v2, Lcom/google/protobuf/p$i$b;->b:Ljava/io/Serializable;

    .line 67
    iget v3, v2, Lcom/google/protobuf/p$i$b;->a:I

    or-int/lit8 v3, v3, 0x1

    iput v3, v2, Lcom/google/protobuf/p$i$b;->a:I

    .line 68
    invoke-virtual {v2}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 69
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 70
    iput-object p1, v2, Lcom/google/protobuf/p$i$b;->c:Ljava/io/Serializable;

    .line 71
    iget v3, v2, Lcom/google/protobuf/p$i$b;->a:I

    or-int/lit8 v3, v3, 0x2

    iput v3, v2, Lcom/google/protobuf/p$i$b;->a:I

    .line 72
    invoke-virtual {v2}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 73
    iget-object v3, v2, Lcom/google/protobuf/p$i$b;->h:Lcom/google/protobuf/z0;

    iget-object v4, p2, Lcom/google/protobuf/q$b;->a:Lcom/google/protobuf/p$a;

    if-nez v3, :cond_0

    .line 74
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    invoke-virtual {v2}, Lcom/google/protobuf/p$i$b;->c()V

    .line 76
    iget-object v3, v2, Lcom/google/protobuf/p$i$b;->g:Ljava/util/List;

    invoke-interface {v3, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 77
    invoke-virtual {v2}, Lcom/google/protobuf/I$b;->onChanged()V

    goto :goto_0

    .line 78
    :cond_0
    invoke-virtual {v3, v4}, Lcom/google/protobuf/z0;->f(Lcom/google/protobuf/a;)V

    .line 79
    :goto_0
    invoke-virtual {v2}, Lcom/google/protobuf/p$i$b;->a()Lcom/google/protobuf/p$i;

    move-result-object v2

    .line 80
    invoke-virtual {v2}, Lcom/google/protobuf/p$i;->isInitialized()Z

    move-result v3

    if-eqz v3, :cond_1

    .line 81
    iput-object v2, p0, Lcom/google/protobuf/q$h;->a:Lcom/google/protobuf/p$i;

    .line 82
    new-array v1, v1, [Lcom/google/protobuf/q$h;

    iput-object v1, p0, Lcom/google/protobuf/q$h;->f:[Lcom/google/protobuf/q$h;

    .line 83
    filled-new-array {p2}, [Lcom/google/protobuf/q$b;

    move-result-object v1

    iput-object v1, p0, Lcom/google/protobuf/q$h;->b:[Lcom/google/protobuf/q$b;

    .line 84
    sget-object v1, Lcom/google/protobuf/q;->e:[Lcom/google/protobuf/q$e;

    .line 85
    iput-object v1, p0, Lcom/google/protobuf/q$h;->c:[Lcom/google/protobuf/q$e;

    .line 86
    sget-object v1, Lcom/google/protobuf/q;->f:[Lcom/google/protobuf/q$l;

    .line 87
    iput-object v1, p0, Lcom/google/protobuf/q$h;->d:[Lcom/google/protobuf/q$l;

    .line 88
    sget-object v1, Lcom/google/protobuf/q;->d:[Lcom/google/protobuf/q$g;

    .line 89
    iput-object v1, p0, Lcom/google/protobuf/q$h;->e:[Lcom/google/protobuf/q$g;

    .line 90
    invoke-virtual {v0, p0, p1}, Lcom/google/protobuf/q$c;->a(Lcom/google/protobuf/q$h;Ljava/lang/String;)V

    .line 91
    invoke-virtual {v0, p2}, Lcom/google/protobuf/q$c;->b(Lcom/google/protobuf/q$i;)V

    return-void

    .line 92
    :cond_1
    invoke-static {v2}, Lcom/google/protobuf/a$a;->newUninitializedMessageException(Lcom/google/protobuf/d0;)Lcom/google/protobuf/K0;

    move-result-object p0

    throw p0
.end method

.method public static o(Lcom/google/protobuf/p$i;[Lcom/google/protobuf/q$h;)Lcom/google/protobuf/q$h;
    .locals 14
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/q$d;
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/google/protobuf/q$c;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lcom/google/protobuf/q$c;-><init>([Lcom/google/protobuf/q$h;)V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lcom/google/protobuf/q$h;

    .line 7
    .line 8
    invoke-direct {v1, p0, p1, v0}, Lcom/google/protobuf/q$h;-><init>(Lcom/google/protobuf/p$i;[Lcom/google/protobuf/q$h;Lcom/google/protobuf/q$c;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, v1, Lcom/google/protobuf/q$h;->b:[Lcom/google/protobuf/q$b;

    .line 12
    .line 13
    array-length p1, p0

    .line 14
    const/4 v0, 0x0

    .line 15
    move v2, v0

    .line 16
    :goto_0
    if-ge v2, p1, :cond_0

    .line 17
    .line 18
    aget-object v3, p0, v2

    .line 19
    .line 20
    invoke-virtual {v3}, Lcom/google/protobuf/q$b;->o()V

    .line 21
    .line 22
    .line 23
    add-int/lit8 v2, v2, 0x1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iget-object p0, v1, Lcom/google/protobuf/q$h;->d:[Lcom/google/protobuf/q$l;

    .line 27
    .line 28
    array-length p1, p0

    .line 29
    move v2, v0

    .line 30
    :goto_1
    if-ge v2, p1, :cond_4

    .line 31
    .line 32
    aget-object v3, p0, v2

    .line 33
    .line 34
    iget-object v3, v3, Lcom/google/protobuf/q$l;->d:[Lcom/google/protobuf/q$j;

    .line 35
    .line 36
    array-length v4, v3

    .line 37
    move v5, v0

    .line 38
    :goto_2
    if-ge v5, v4, :cond_3

    .line 39
    .line 40
    aget-object v6, v3, v5

    .line 41
    .line 42
    iget-object v7, v6, Lcom/google/protobuf/q$j;->c:Lcom/google/protobuf/q$h;

    .line 43
    .line 44
    iget-object v8, v7, Lcom/google/protobuf/q$h;->g:Lcom/google/protobuf/q$c;

    .line 45
    .line 46
    iget-object v9, v6, Lcom/google/protobuf/q$j;->a:Lcom/google/protobuf/p$l;

    .line 47
    .line 48
    invoke-virtual {v9}, Lcom/google/protobuf/p$l;->a()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v10

    .line 52
    sget-object v11, Lcom/google/protobuf/q$c$b;->TYPES_ONLY:Lcom/google/protobuf/q$c$b;

    .line 53
    .line 54
    invoke-virtual {v8, v10, v6, v11}, Lcom/google/protobuf/q$c;->e(Ljava/lang/String;Lcom/google/protobuf/q$i;Lcom/google/protobuf/q$c$b;)Lcom/google/protobuf/q$i;

    .line 55
    .line 56
    .line 57
    move-result-object v8

    .line 58
    instance-of v10, v8, Lcom/google/protobuf/q$b;

    .line 59
    .line 60
    const-string v12, "\" is not a message type."

    .line 61
    .line 62
    const-string v13, "\""

    .line 63
    .line 64
    if-eqz v10, :cond_2

    .line 65
    .line 66
    check-cast v8, Lcom/google/protobuf/q$b;

    .line 67
    .line 68
    invoke-virtual {v9}, Lcom/google/protobuf/p$l;->c()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v8

    .line 72
    iget-object v7, v7, Lcom/google/protobuf/q$h;->g:Lcom/google/protobuf/q$c;

    .line 73
    .line 74
    invoke-virtual {v7, v8, v6, v11}, Lcom/google/protobuf/q$c;->e(Ljava/lang/String;Lcom/google/protobuf/q$i;Lcom/google/protobuf/q$c$b;)Lcom/google/protobuf/q$i;

    .line 75
    .line 76
    .line 77
    move-result-object v7

    .line 78
    instance-of v8, v7, Lcom/google/protobuf/q$b;

    .line 79
    .line 80
    if-eqz v8, :cond_1

    .line 81
    .line 82
    check-cast v7, Lcom/google/protobuf/q$b;

    .line 83
    .line 84
    add-int/lit8 v5, v5, 0x1

    .line 85
    .line 86
    goto :goto_2

    .line 87
    :cond_1
    new-instance p0, Lcom/google/protobuf/q$d;

    .line 88
    .line 89
    new-instance p1, Ljava/lang/StringBuilder;

    .line 90
    .line 91
    invoke-direct {p1, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v9}, Lcom/google/protobuf/p$l;->c()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {p1, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    invoke-direct {p0, v6, p1}, Lcom/google/protobuf/q$d;-><init>(Lcom/google/protobuf/q$i;Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    throw p0

    .line 112
    :cond_2
    new-instance p0, Lcom/google/protobuf/q$d;

    .line 113
    .line 114
    new-instance p1, Ljava/lang/StringBuilder;

    .line 115
    .line 116
    invoke-direct {p1, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {v9}, Lcom/google/protobuf/p$l;->a()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    invoke-virtual {p1, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    invoke-direct {p0, v6, p1}, Lcom/google/protobuf/q$d;-><init>(Lcom/google/protobuf/q$i;Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    throw p0

    .line 137
    :cond_3
    add-int/lit8 v2, v2, 0x1

    .line 138
    .line 139
    goto :goto_1

    .line 140
    :cond_4
    iget-object p0, v1, Lcom/google/protobuf/q$h;->e:[Lcom/google/protobuf/q$g;

    .line 141
    .line 142
    array-length p1, p0

    .line 143
    :goto_3
    if-ge v0, p1, :cond_5

    .line 144
    .line 145
    aget-object v2, p0, v0

    .line 146
    .line 147
    invoke-static {v2}, Lcom/google/protobuf/q$g;->o(Lcom/google/protobuf/q$g;)V

    .line 148
    .line 149
    .line 150
    add-int/lit8 v0, v0, 0x1

    .line 151
    .line 152
    goto :goto_3

    .line 153
    :cond_5
    return-object v1
.end method

.method public static s([Ljava/lang/String;[Lcom/google/protobuf/q$h;)Lcom/google/protobuf/q$h;
    .locals 4

    .line 1
    array-length v0, p0

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x0

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    aget-object p0, p0, v2

    .line 7
    .line 8
    sget-object v0, Lcom/google/protobuf/K;->b:Ljava/nio/charset/Charset;

    .line 9
    .line 10
    invoke-virtual {p0, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    array-length v1, p0

    .line 21
    :goto_0
    if-ge v2, v1, :cond_1

    .line 22
    .line 23
    aget-object v3, p0, v2

    .line 24
    .line 25
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    add-int/lit8 v2, v2, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    sget-object v0, Lcom/google/protobuf/K;->b:Ljava/nio/charset/Charset;

    .line 36
    .line 37
    invoke-virtual {p0, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    :goto_1
    :try_start_0
    sget-object v0, Lcom/google/protobuf/p$i;->M:Lcom/google/protobuf/p$i$a;

    .line 42
    .line 43
    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom([B)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    check-cast p0, Lcom/google/protobuf/p$i;
    :try_end_0
    .catch Lcom/google/protobuf/L; {:try_start_0 .. :try_end_0} :catch_1

    .line 48
    .line 49
    :try_start_1
    invoke-static {p0, p1}, Lcom/google/protobuf/q$h;->o(Lcom/google/protobuf/p$i;[Lcom/google/protobuf/q$h;)Lcom/google/protobuf/q$h;

    .line 50
    .line 51
    .line 52
    move-result-object p0
    :try_end_1
    .catch Lcom/google/protobuf/q$d; {:try_start_1 .. :try_end_1} :catch_0

    .line 53
    return-object p0

    .line 54
    :catch_0
    move-exception p1

    .line 55
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 56
    .line 57
    new-instance v1, Ljava/lang/StringBuilder;

    .line 58
    .line 59
    const-string v2, "Invalid embedded descriptor for \""

    .line 60
    .line 61
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p0}, Lcom/google/protobuf/p$i;->getName()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    const-string p0, "\"."

    .line 72
    .line 73
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    invoke-direct {v0, p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 81
    .line 82
    .line 83
    throw v0

    .line 84
    :catch_1
    move-exception p0

    .line 85
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 86
    .line 87
    const-string v0, "Failed to parse protocol buffer descriptor for generated code."

    .line 88
    .line 89
    invoke-direct {p1, v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 90
    .line 91
    .line 92
    throw p1
.end method


# virtual methods
.method public final a()Lcom/google/protobuf/q$h;
    .locals 0

    .line 1
    return-object p0
.end method

.method public final e()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/q$h;->a:Lcom/google/protobuf/p$i;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/google/protobuf/p$i;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final g()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/q$h;->a:Lcom/google/protobuf/p$i;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/google/protobuf/p$i;->getName()Ljava/lang/String;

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
    iget-object p0, p0, Lcom/google/protobuf/q$h;->a:Lcom/google/protobuf/p$i;

    .line 2
    .line 3
    return-object p0
.end method

.method public final p()Ljava/util/List;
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
    iget-object p0, p0, Lcom/google/protobuf/q$h;->c:[Lcom/google/protobuf/q$e;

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

.method public final q()Ljava/util/List;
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
    iget-object p0, p0, Lcom/google/protobuf/q$h;->b:[Lcom/google/protobuf/q$b;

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

.method public final r()Lcom/google/protobuf/q$h$a;
    .locals 2

    .line 1
    sget-object v0, Lcom/google/protobuf/q$h$a;->PROTO3:Lcom/google/protobuf/q$h$a;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/google/protobuf/q$h$a;->a(Lcom/google/protobuf/q$h$a;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-object p0, p0, Lcom/google/protobuf/q$h;->a:Lcom/google/protobuf/p$i;

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/p$i;->d()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {v1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    return-object v0

    .line 20
    :cond_0
    sget-object p0, Lcom/google/protobuf/q$h$a;->PROTO2:Lcom/google/protobuf/q$h$a;

    .line 21
    .line 22
    return-object p0
.end method
