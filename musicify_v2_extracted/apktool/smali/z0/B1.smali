.class public final Lz0/B1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/Iterator;
.implements Lpi/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Iterator<",
        "Ljava/lang/Object;",
        ">;",
        "Lpi/a;"
    }
.end annotation


# instance fields
.field public final a:Lz0/l1;

.field public final b:I

.field public final c:Lz0/a0;

.field public final d:Luj/g;

.field public final e:I

.field public f:I


# direct methods
.method public constructor <init>(Lz0/l1;ILz0/a0;Luj/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lz0/B1;->a:Lz0/l1;

    .line 5
    .line 6
    iput p2, p0, Lz0/B1;->b:I

    .line 7
    .line 8
    iput-object p3, p0, Lz0/B1;->c:Lz0/a0;

    .line 9
    .line 10
    iput-object p4, p0, Lz0/B1;->d:Luj/g;

    .line 11
    .line 12
    iget p1, p1, Lz0/l1;->h:I

    .line 13
    .line 14
    iput p1, p0, Lz0/B1;->e:I

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final hasNext()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lz0/B1;->c:Lz0/a0;

    .line 2
    .line 3
    iget-object v0, v0, Lz0/a0;->a:Ljava/util/ArrayList;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget p0, p0, Lz0/B1;->f:I

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-ge p0, v0, :cond_0

    .line 15
    .line 16
    const/4 p0, 0x1

    .line 17
    return p0

    .line 18
    :cond_0
    return v1
.end method

.method public final next()Ljava/lang/Object;
    .locals 6

    .line 1
    iget-object v0, p0, Lz0/B1;->c:Lz0/a0;

    .line 2
    .line 3
    iget-object v0, v0, Lz0/a0;->a:Ljava/util/ArrayList;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget v1, p0, Lz0/B1;->f:I

    .line 8
    .line 9
    add-int/lit8 v2, v1, 0x1

    .line 10
    .line 11
    iput v2, p0, Lz0/B1;->f:I

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    :goto_0
    instance-of v1, v0, Lz0/a;

    .line 20
    .line 21
    iget-object v2, p0, Lz0/B1;->a:Lz0/l1;

    .line 22
    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    new-instance v1, Lz0/m1;

    .line 26
    .line 27
    check-cast v0, Lz0/a;

    .line 28
    .line 29
    iget v0, v0, Lz0/a;->a:I

    .line 30
    .line 31
    iget p0, p0, Lz0/B1;->e:I

    .line 32
    .line 33
    invoke-direct {v1, v2, v0, p0}, Lz0/m1;-><init>(Lz0/l1;II)V

    .line 34
    .line 35
    .line 36
    return-object v1

    .line 37
    :cond_1
    instance-of v1, v0, Lz0/a0;

    .line 38
    .line 39
    if-eqz v1, :cond_2

    .line 40
    .line 41
    new-instance v1, Lz0/C1;

    .line 42
    .line 43
    check-cast v0, Lz0/a0;

    .line 44
    .line 45
    new-instance v3, Lz0/b1;

    .line 46
    .line 47
    iget v4, p0, Lz0/B1;->f:I

    .line 48
    .line 49
    add-int/lit8 v4, v4, -0x1

    .line 50
    .line 51
    iget-object v5, p0, Lz0/B1;->d:Luj/g;

    .line 52
    .line 53
    invoke-direct {v3, v5, v4}, Lz0/b1;-><init>(Luj/g;I)V

    .line 54
    .line 55
    .line 56
    iget p0, p0, Lz0/B1;->b:I

    .line 57
    .line 58
    invoke-direct {v1, v2, p0, v0, v3}, Lz0/C1;-><init>(Lz0/l1;ILz0/a0;Lz0/b1;)V

    .line 59
    .line 60
    .line 61
    return-object v1

    .line 62
    :cond_2
    const-string p0, "Unexpected group information structure"

    .line 63
    .line 64
    invoke-static {p0}, Lz0/v;->b(Ljava/lang/String;)Ljava/lang/Void;

    .line 65
    .line 66
    .line 67
    new-instance p0, Lai/h;

    .line 68
    .line 69
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 70
    .line 71
    .line 72
    throw p0
.end method

.method public final remove()V
    .locals 1

    .line 1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v0, "Operation is not supported for read-only collection"

    .line 4
    .line 5
    invoke-direct {p0, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method
