.class Lantlr/TokenQueue;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private buffer:[Lantlr/Token;

.field protected nbrEntries:I

.field private offset:I

.field private sizeLessOne:I


# direct methods
.method public constructor <init>(I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    if-gez p1, :cond_0

    .line 5
    .line 6
    const/16 p1, 0x10

    .line 7
    .line 8
    invoke-direct {p0, p1}, Lantlr/TokenQueue;->init(I)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    const v0, 0x3fffffff    # 1.9999999f

    .line 13
    .line 14
    .line 15
    if-lt p1, v0, :cond_1

    .line 16
    .line 17
    const p1, 0x7fffffff

    .line 18
    .line 19
    .line 20
    invoke-direct {p0, p1}, Lantlr/TokenQueue;->init(I)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_1
    const/4 v0, 0x2

    .line 25
    :goto_0
    if-lt v0, p1, :cond_2

    .line 26
    .line 27
    invoke-direct {p0, v0}, Lantlr/TokenQueue;->init(I)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_2
    mul-int/lit8 v0, v0, 0x2

    .line 32
    .line 33
    goto :goto_0
.end method

.method private final expand()V
    .locals 4

    .line 1
    iget-object v0, p0, Lantlr/TokenQueue;->buffer:[Lantlr/Token;

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    mul-int/lit8 v0, v0, 0x2

    .line 5
    .line 6
    new-array v0, v0, [Lantlr/Token;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    const/4 v2, 0x0

    .line 10
    :goto_0
    iget-object v3, p0, Lantlr/TokenQueue;->buffer:[Lantlr/Token;

    .line 11
    .line 12
    array-length v3, v3

    .line 13
    if-lt v2, v3, :cond_0

    .line 14
    .line 15
    iput-object v0, p0, Lantlr/TokenQueue;->buffer:[Lantlr/Token;

    .line 16
    .line 17
    array-length v0, v0

    .line 18
    add-int/lit8 v0, v0, -0x1

    .line 19
    .line 20
    iput v0, p0, Lantlr/TokenQueue;->sizeLessOne:I

    .line 21
    .line 22
    iput v1, p0, Lantlr/TokenQueue;->offset:I

    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    invoke-virtual {p0, v2}, Lantlr/TokenQueue;->elementAt(I)Lantlr/Token;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    aput-object v3, v0, v2

    .line 30
    .line 31
    add-int/lit8 v2, v2, 0x1

    .line 32
    .line 33
    goto :goto_0
.end method

.method private final init(I)V
    .locals 1

    .line 1
    new-array v0, p1, [Lantlr/Token;

    .line 2
    .line 3
    iput-object v0, p0, Lantlr/TokenQueue;->buffer:[Lantlr/Token;

    .line 4
    .line 5
    add-int/lit8 p1, p1, -0x1

    .line 6
    .line 7
    iput p1, p0, Lantlr/TokenQueue;->sizeLessOne:I

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    iput p1, p0, Lantlr/TokenQueue;->offset:I

    .line 11
    .line 12
    iput p1, p0, Lantlr/TokenQueue;->nbrEntries:I

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final append(Lantlr/Token;)V
    .locals 4

    .line 1
    iget v0, p0, Lantlr/TokenQueue;->nbrEntries:I

    .line 2
    .line 3
    iget-object v1, p0, Lantlr/TokenQueue;->buffer:[Lantlr/Token;

    .line 4
    .line 5
    array-length v1, v1

    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    invoke-direct {p0}, Lantlr/TokenQueue;->expand()V

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lantlr/TokenQueue;->buffer:[Lantlr/Token;

    .line 12
    .line 13
    iget v1, p0, Lantlr/TokenQueue;->offset:I

    .line 14
    .line 15
    iget v2, p0, Lantlr/TokenQueue;->nbrEntries:I

    .line 16
    .line 17
    add-int/2addr v1, v2

    .line 18
    iget v3, p0, Lantlr/TokenQueue;->sizeLessOne:I

    .line 19
    .line 20
    and-int/2addr v1, v3

    .line 21
    aput-object p1, v0, v1

    .line 22
    .line 23
    add-int/lit8 v2, v2, 0x1

    .line 24
    .line 25
    iput v2, p0, Lantlr/TokenQueue;->nbrEntries:I

    .line 26
    .line 27
    return-void
.end method

.method public final elementAt(I)Lantlr/Token;
    .locals 2

    .line 1
    iget-object v0, p0, Lantlr/TokenQueue;->buffer:[Lantlr/Token;

    .line 2
    .line 3
    iget v1, p0, Lantlr/TokenQueue;->offset:I

    .line 4
    .line 5
    add-int/2addr v1, p1

    .line 6
    iget p1, p0, Lantlr/TokenQueue;->sizeLessOne:I

    .line 7
    .line 8
    and-int/2addr p1, v1

    .line 9
    aget-object p1, v0, p1

    .line 10
    .line 11
    return-object p1
.end method

.method public final removeFirst()V
    .locals 2

    .line 1
    iget v0, p0, Lantlr/TokenQueue;->offset:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iget v1, p0, Lantlr/TokenQueue;->sizeLessOne:I

    .line 6
    .line 7
    and-int/2addr v0, v1

    .line 8
    iput v0, p0, Lantlr/TokenQueue;->offset:I

    .line 9
    .line 10
    iget v0, p0, Lantlr/TokenQueue;->nbrEntries:I

    .line 11
    .line 12
    add-int/lit8 v0, v0, -0x1

    .line 13
    .line 14
    iput v0, p0, Lantlr/TokenQueue;->nbrEntries:I

    .line 15
    .line 16
    return-void
.end method

.method public final reset()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lantlr/TokenQueue;->offset:I

    .line 3
    .line 4
    iput v0, p0, Lantlr/TokenQueue;->nbrEntries:I

    .line 5
    .line 6
    return-void
.end method
