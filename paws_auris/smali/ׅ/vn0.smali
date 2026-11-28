.class public final Lׅ/vn0;
.super Lׅ/mg0;
.source "_"

# interfaces
.implements Ljava/lang/Iterable;
.implements Ljava/util/Iterator;


# instance fields
.field public final H:Lׅ/m51;


# direct methods
.method public constructor <init>(Lׅ/xn0;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lׅ/mg0;-><init>(Lׅ/xn0;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Lׅ/m51;

    .line 5
    .line 6
    const/4 v0, 0x3

    .line 7
    invoke-direct {p1, v0}, Lׅ/m51;-><init>(I)V

    .line 8
    .line 9
    .line 10
    iput-object p1, p0, Lׅ/vn0;->H:Lׅ/m51;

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
    .locals 7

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
    check-cast v0, Lׅ/xn0;

    .line 12
    .line 13
    iget-object v1, v0, Lׅ/xn0;->A:[J

    .line 14
    .line 15
    iget v2, p0, Lׅ/mg0;->X:I

    .line 16
    .line 17
    const/4 v3, -0x1

    .line 18
    iget-object v4, p0, Lׅ/vn0;->H:Lׅ/m51;

    .line 19
    .line 20
    if-ne v2, v3, :cond_0

    .line 21
    .line 22
    const-wide/16 v5, 0x0

    .line 23
    .line 24
    iput-wide v5, v4, Lׅ/m51;->B:J

    .line 25
    .line 26
    iget-object v0, v0, Lׅ/xn0;->x:Ljava/lang/Object;

    .line 27
    .line 28
    iput-object v0, v4, Lׅ/m51;->А:Ljava/lang/Object;

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    aget-wide v5, v1, v2

    .line 32
    .line 33
    iput-wide v5, v4, Lׅ/m51;->B:J

    .line 34
    .line 35
    iget-object v0, v0, Lׅ/xn0;->X:[Ljava/lang/Object;

    .line 36
    .line 37
    aget-object v0, v0, v2

    .line 38
    .line 39
    iput-object v0, v4, Lׅ/m51;->А:Ljava/lang/Object;

    .line 40
    .line 41
    :goto_0
    iput v2, p0, Lׅ/mg0;->x:I

    .line 42
    .line 43
    invoke-virtual {p0}, Lׅ/mg0;->B()V

    .line 44
    .line 45
    .line 46
    return-object v4

    .line 47
    :cond_1
    new-instance v0, Ljava/lang/RuntimeException;

    .line 48
    .line 49
    const-string v1, "#iterator() cannot be used nested."

    .line 50
    .line 51
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw v0

    .line 55
    :cond_2
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 56
    .line 57
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 58
    .line 59
    .line 60
    throw v0
.end method
