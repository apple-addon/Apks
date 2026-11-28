.class public final Lׅ/lg0;
.super Lׅ/mg0;
.source "_"

# interfaces
.implements Ljava/lang/Iterable;
.implements Ljava/util/Iterator;


# instance fields
.field public final H:Lׅ/a4;


# direct methods
.method public constructor <init>(Lׅ/og0;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lׅ/mg0;-><init>(Lׅ/og0;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Lׅ/a4;

    .line 5
    .line 6
    const/4 v0, 0x4

    .line 7
    invoke-direct {p1, v0}, Lׅ/a4;-><init>(I)V

    .line 8
    .line 9
    .line 10
    iput-object p1, p0, Lׅ/lg0;->H:Lׅ/a4;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final hasNext()Z
    .locals 2

    .line 1
    iget-boolean v0, p0, Lׅ/mg0;->y:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v0, p0, Lׅ/mg0;->A:Z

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
    .locals 5

    .line 1
    iget-boolean v0, p0, Lׅ/mg0;->A:Z

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget-boolean v0, p0, Lׅ/mg0;->y:Z

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lׅ/mg0;->K:Ljava/lang/Iterable;

    .line 10
    .line 11
    check-cast v0, Lׅ/og0;

    .line 12
    .line 13
    iget-object v1, v0, Lׅ/og0;->A:[I

    .line 14
    .line 15
    iget v2, p0, Lׅ/mg0;->X:I

    .line 16
    .line 17
    const/4 v3, -0x1

    .line 18
    iget-object v4, p0, Lׅ/lg0;->H:Lׅ/a4;

    .line 19
    .line 20
    if-ne v2, v3, :cond_0

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    iput v1, v4, Lׅ/a4;->A:I

    .line 24
    .line 25
    iget-object v0, v0, Lׅ/og0;->x:Ljava/lang/Object;

    .line 26
    .line 27
    iput-object v0, v4, Lׅ/a4;->X:Ljava/lang/Object;

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    aget v1, v1, v2

    .line 31
    .line 32
    iput v1, v4, Lׅ/a4;->A:I

    .line 33
    .line 34
    iget-object v0, v0, Lׅ/og0;->X:[Ljava/lang/Object;

    .line 35
    .line 36
    aget-object v0, v0, v2

    .line 37
    .line 38
    iput-object v0, v4, Lׅ/a4;->X:Ljava/lang/Object;

    .line 39
    .line 40
    :goto_0
    iput v2, p0, Lׅ/mg0;->x:I

    .line 41
    .line 42
    invoke-virtual {p0}, Lׅ/mg0;->B()V

    .line 43
    .line 44
    .line 45
    return-object v4

    .line 46
    :cond_1
    new-instance v0, Ljava/lang/RuntimeException;

    .line 47
    .line 48
    const-string v1, "#iterator() cannot be used nested."

    .line 49
    .line 50
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw v0

    .line 54
    :cond_2
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 55
    .line 56
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 57
    .line 58
    .line 59
    throw v0
.end method
