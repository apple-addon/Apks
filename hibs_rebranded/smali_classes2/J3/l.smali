.class public LJ3/l;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LJ3/l$b;,
        LJ3/l$a;
    }
.end annotation


# static fields
.field public static final e:I = 0x40


# instance fields
.field public final a:[LG3/v;

.field public final b:Lz3/d;

.field public final c:Lz3/d;

.field public final d:I


# direct methods
.method public constructor <init>(Ljava/util/Collection;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "LG3/v;",
            ">;)V"
        }
    .end annotation

    .line 2
    invoke-interface {p1}, Ljava/util/Collection;->size()I

    move-result v0

    new-array v0, v0, [LG3/v;

    invoke-interface {p1, v0}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [LG3/v;

    invoke-direct {p0, p1}, LJ3/l;-><init>([LG3/v;)V

    return-void
.end method

.method public varargs constructor <init>([LG3/v;)V
    .locals 3

    .line 1
    sget-object v0, Lz3/d;->d:Lz3/d;

    sget-object v1, Lz3/d;->c:Lz3/d;

    const/16 v2, 0x40

    invoke-direct {p0, p1, v0, v1, v2}, LJ3/l;-><init>([LG3/v;Lz3/d;Lz3/d;I)V

    return-void
.end method

.method public constructor <init>([LG3/v;Lz3/d;Lz3/d;I)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, LJ3/l;->a:[LG3/v;

    .line 5
    iput-object p2, p0, LJ3/l;->b:Lz3/d;

    .line 6
    iput-object p3, p0, LJ3/l;->c:Lz3/d;

    .line 7
    iput p4, p0, LJ3/l;->d:I

    return-void
.end method


# virtual methods
.method public final a(LJ3/l$a;)LJ3/l$b;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LJ3/l;->a:[LG3/v;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x0

    .line 6
    move-object v3, v2

    .line 7
    const/4 v4, 0x0

    .line 8
    :goto_0
    if-ge v4, v1, :cond_4

    .line 9
    .line 10
    aget-object v5, v0, v4

    .line 11
    .line 12
    invoke-virtual {p1}, Lz3/c$a;->reset()V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v5}, LG3/v;->h()Lcom/fasterxml/jackson/core/f;

    .line 16
    .line 17
    .line 18
    move-result-object v6

    .line 19
    invoke-virtual {v6, p1}, Lcom/fasterxml/jackson/core/f;->F0(Lz3/c;)Lz3/d;

    .line 20
    .line 21
    .line 22
    move-result-object v6

    .line 23
    if-eqz v6, :cond_3

    .line 24
    .line 25
    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    .line 26
    .line 27
    .line 28
    move-result v7

    .line 29
    iget-object v8, p0, LJ3/l;->c:Lz3/d;

    .line 30
    .line 31
    invoke-virtual {v8}, Ljava/lang/Enum;->ordinal()I

    .line 32
    .line 33
    .line 34
    move-result v8

    .line 35
    if-ge v7, v8, :cond_0

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_0
    if-eqz v2, :cond_1

    .line 39
    .line 40
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 41
    .line 42
    .line 43
    move-result v7

    .line 44
    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    .line 45
    .line 46
    .line 47
    move-result v8

    .line 48
    if-lt v7, v8, :cond_1

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_1
    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    iget-object v3, p0, LJ3/l;->b:Lz3/d;

    .line 56
    .line 57
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    if-lt v2, v3, :cond_2

    .line 62
    .line 63
    move-object v2, v5

    .line 64
    move-object v3, v6

    .line 65
    goto :goto_2

    .line 66
    :cond_2
    move-object v2, v5

    .line 67
    move-object v3, v6

    .line 68
    :cond_3
    :goto_1
    add-int/lit8 v4, v4, 0x1

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_4
    :goto_2
    invoke-virtual {p1, v2, v3}, LJ3/l$a;->d(LG3/v;Lz3/d;)LJ3/l$b;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    return-object p1
.end method

.method public b(Ljava/io/InputStream;)LJ3/l$b;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, LJ3/l$a;

    .line 2
    .line 3
    iget v1, p0, LJ3/l;->d:I

    .line 4
    .line 5
    new-array v1, v1, [B

    .line 6
    .line 7
    invoke-direct {v0, p0, p1, v1}, LJ3/l$a;-><init>(LJ3/l;Ljava/io/InputStream;[B)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, LJ3/l;->a(LJ3/l$a;)LJ3/l$b;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public c([B)LJ3/l$b;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, LJ3/l$a;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LJ3/l$a;-><init>(LJ3/l;[B)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, LJ3/l;->a(LJ3/l$a;)LJ3/l$b;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public d([BII)LJ3/l$b;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, LJ3/l$a;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2, p3}, LJ3/l$a;-><init>(LJ3/l;[BII)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, LJ3/l;->a(LJ3/l$a;)LJ3/l$b;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public e(LG3/f;)LJ3/l;
    .locals 4

    .line 1
    iget-object v0, p0, LJ3/l;->a:[LG3/v;

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    new-array v1, v0, [LG3/v;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    :goto_0
    if-ge v2, v0, :cond_0

    .line 8
    .line 9
    iget-object v3, p0, LJ3/l;->a:[LG3/v;

    .line 10
    .line 11
    aget-object v3, v3, v2

    .line 12
    .line 13
    invoke-virtual {v3, p1}, LG3/v;->T0(LG3/f;)LG3/v;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    aput-object v3, v1, v2

    .line 18
    .line 19
    add-int/lit8 v2, v2, 0x1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance p1, LJ3/l;

    .line 23
    .line 24
    iget-object v0, p0, LJ3/l;->b:Lz3/d;

    .line 25
    .line 26
    iget-object v2, p0, LJ3/l;->c:Lz3/d;

    .line 27
    .line 28
    iget v3, p0, LJ3/l;->d:I

    .line 29
    .line 30
    invoke-direct {p1, v1, v0, v2, v3}, LJ3/l;-><init>([LG3/v;Lz3/d;Lz3/d;I)V

    .line 31
    .line 32
    .line 33
    return-object p1
.end method

.method public f([LG3/v;)LJ3/l;
    .locals 4

    .line 1
    new-instance v0, LJ3/l;

    .line 2
    .line 3
    iget-object v1, p0, LJ3/l;->b:Lz3/d;

    .line 4
    .line 5
    iget-object v2, p0, LJ3/l;->c:Lz3/d;

    .line 6
    .line 7
    iget v3, p0, LJ3/l;->d:I

    .line 8
    .line 9
    invoke-direct {v0, p1, v1, v2, v3}, LJ3/l;-><init>([LG3/v;Lz3/d;Lz3/d;I)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public g(I)LJ3/l;
    .locals 4

    .line 1
    iget v0, p0, LJ3/l;->d:I

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v0, LJ3/l;

    .line 7
    .line 8
    iget-object v1, p0, LJ3/l;->a:[LG3/v;

    .line 9
    .line 10
    iget-object v2, p0, LJ3/l;->b:Lz3/d;

    .line 11
    .line 12
    iget-object v3, p0, LJ3/l;->c:Lz3/d;

    .line 13
    .line 14
    invoke-direct {v0, v1, v2, v3, p1}, LJ3/l;-><init>([LG3/v;Lz3/d;Lz3/d;I)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public h(Lz3/d;)LJ3/l;
    .locals 4

    .line 1
    iget-object v0, p0, LJ3/l;->c:Lz3/d;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v0, LJ3/l;

    .line 7
    .line 8
    iget-object v1, p0, LJ3/l;->a:[LG3/v;

    .line 9
    .line 10
    iget-object v2, p0, LJ3/l;->b:Lz3/d;

    .line 11
    .line 12
    iget v3, p0, LJ3/l;->d:I

    .line 13
    .line 14
    invoke-direct {v0, v1, v2, p1, v3}, LJ3/l;-><init>([LG3/v;Lz3/d;Lz3/d;I)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public i(Lz3/d;)LJ3/l;
    .locals 4

    .line 1
    iget-object v0, p0, LJ3/l;->b:Lz3/d;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v0, LJ3/l;

    .line 7
    .line 8
    iget-object v1, p0, LJ3/l;->a:[LG3/v;

    .line 9
    .line 10
    iget-object v2, p0, LJ3/l;->c:Lz3/d;

    .line 11
    .line 12
    iget v3, p0, LJ3/l;->d:I

    .line 13
    .line 14
    invoke-direct {v0, v1, p1, v2, v3}, LJ3/l;-><init>([LG3/v;Lz3/d;Lz3/d;I)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public j(LG3/j;)LJ3/l;
    .locals 4

    .line 1
    iget-object v0, p0, LJ3/l;->a:[LG3/v;

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    new-array v1, v0, [LG3/v;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    :goto_0
    if-ge v2, v0, :cond_0

    .line 8
    .line 9
    iget-object v3, p0, LJ3/l;->a:[LG3/v;

    .line 10
    .line 11
    aget-object v3, v3, v2

    .line 12
    .line 13
    invoke-virtual {v3, p1}, LG3/v;->d0(LG3/j;)LG3/v;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    aput-object v3, v1, v2

    .line 18
    .line 19
    add-int/lit8 v2, v2, 0x1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance p1, LJ3/l;

    .line 23
    .line 24
    iget-object v0, p0, LJ3/l;->b:Lz3/d;

    .line 25
    .line 26
    iget-object v2, p0, LJ3/l;->c:Lz3/d;

    .line 27
    .line 28
    iget v3, p0, LJ3/l;->d:I

    .line 29
    .line 30
    invoke-direct {p1, v1, v0, v2, v3}, LJ3/l;-><init>([LG3/v;Lz3/d;Lz3/d;I)V

    .line 31
    .line 32
    .line 33
    return-object p1
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const/16 v1, 0x5b

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, LJ3/l;->a:[LG3/v;

    .line 12
    .line 13
    array-length v2, v1

    .line 14
    if-lez v2, :cond_0

    .line 15
    .line 16
    const/4 v3, 0x0

    .line 17
    aget-object v1, v1, v3

    .line 18
    .line 19
    invoke-virtual {v1}, LG3/v;->h()Lcom/fasterxml/jackson/core/f;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v1}, Lcom/fasterxml/jackson/core/f;->x()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const/4 v1, 0x1

    .line 31
    :goto_0
    if-ge v1, v2, :cond_0

    .line 32
    .line 33
    const-string v3, ", "

    .line 34
    .line 35
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget-object v3, p0, LJ3/l;->a:[LG3/v;

    .line 39
    .line 40
    aget-object v3, v3, v1

    .line 41
    .line 42
    invoke-virtual {v3}, LG3/v;->h()Lcom/fasterxml/jackson/core/f;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    invoke-virtual {v3}, Lcom/fasterxml/jackson/core/f;->x()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    add-int/lit8 v1, v1, 0x1

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_0
    const/16 v1, 0x5d

    .line 57
    .line 58
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    return-object v0
.end method
