.class public final Lׅ/fz0;
.super Lׅ/gz0;
.source "_"


# instance fields
.field public final K:Lׅ/i7;


# direct methods
.method public constructor <init>(Lׅ/iz0;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lׅ/gz0;-><init>(Lׅ/iz0;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Lׅ/i7;

    .line 5
    .line 6
    const/16 v0, 0x19

    .line 7
    .line 8
    invoke-direct {p1, v0}, Lׅ/i7;-><init>(I)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lׅ/fz0;->K:Lׅ/i7;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final hasNext()Z
    .locals 2

    .line 1
    iget-boolean v0, p0, Lׅ/gz0;->y:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v0, p0, Lׅ/gz0;->B:Z

    .line 6
    .line 7
    return v0

    .line 8
    :cond_0
    new-instance v0, Ljava/lang/RuntimeException;

    .line 9
    .line 10
    const-string v1, "#iterator() cannot be used nested."

    .line 11
    .line 12
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw v0
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 0

    .line 1
    return-object p0
.end method

.method public final next()Ljava/lang/Object;
    .locals 4

    .line 1
    iget-boolean v0, p0, Lׅ/gz0;->B:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-boolean v0, p0, Lׅ/gz0;->y:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lׅ/gz0;->A:Lׅ/iz0;

    .line 10
    .line 11
    iget-object v1, v0, Lׅ/iz0;->A:[Ljava/lang/Object;

    .line 12
    .line 13
    iget v2, p0, Lׅ/gz0;->X:I

    .line 14
    .line 15
    aget-object v1, v1, v2

    .line 16
    .line 17
    iget-object v3, p0, Lׅ/fz0;->K:Lׅ/i7;

    .line 18
    .line 19
    iput-object v1, v3, Lׅ/i7;->A:Ljava/lang/Object;

    .line 20
    .line 21
    iget-object v0, v0, Lׅ/iz0;->X:[Ljava/lang/Object;

    .line 22
    .line 23
    aget-object v0, v0, v2

    .line 24
    .line 25
    iput-object v0, v3, Lׅ/i7;->X:Ljava/lang/Object;

    .line 26
    .line 27
    iput v2, p0, Lׅ/gz0;->x:I

    .line 28
    .line 29
    invoke-virtual {p0}, Lׅ/gz0;->B()V

    .line 30
    .line 31
    .line 32
    return-object v3

    .line 33
    :cond_0
    new-instance v0, Ljava/lang/RuntimeException;

    .line 34
    .line 35
    const-string v1, "#iterator() cannot be used nested."

    .line 36
    .line 37
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    throw v0

    .line 41
    :cond_1
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 42
    .line 43
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 44
    .line 45
    .line 46
    throw v0
.end method
