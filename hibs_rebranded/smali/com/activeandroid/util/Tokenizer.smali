.class public Lcom/activeandroid/util/Tokenizer;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private mCurrent:I

.field private mIsNext:Z

.field private final mStream:Ljava/io/InputStream;


# direct methods
.method public constructor <init>(Ljava/io/InputStream;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/activeandroid/util/Tokenizer;->mStream:Ljava/io/InputStream;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public hasNext()Z
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/activeandroid/util/Tokenizer;->mIsNext:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    iput-boolean v1, p0, Lcom/activeandroid/util/Tokenizer;->mIsNext:Z

    .line 7
    .line 8
    iget-object v0, p0, Lcom/activeandroid/util/Tokenizer;->mStream:Ljava/io/InputStream;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/io/InputStream;->read()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iput v0, p0, Lcom/activeandroid/util/Tokenizer;->mCurrent:I

    .line 15
    .line 16
    :cond_0
    iget v0, p0, Lcom/activeandroid/util/Tokenizer;->mCurrent:I

    .line 17
    .line 18
    const/4 v2, -0x1

    .line 19
    if-eq v0, v2, :cond_1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    const/4 v1, 0x0

    .line 23
    :goto_0
    return v1
.end method

.method public next()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/activeandroid/util/Tokenizer;->mIsNext:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/activeandroid/util/Tokenizer;->mStream:Ljava/io/InputStream;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/io/InputStream;->read()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iput v0, p0, Lcom/activeandroid/util/Tokenizer;->mCurrent:I

    .line 12
    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    iput-boolean v0, p0, Lcom/activeandroid/util/Tokenizer;->mIsNext:Z

    .line 15
    .line 16
    iget v0, p0, Lcom/activeandroid/util/Tokenizer;->mCurrent:I

    .line 17
    .line 18
    return v0
.end method

.method public skip(Ljava/lang/String;)Z
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_4

    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    goto :goto_1

    .line 11
    :cond_0
    invoke-virtual {p1, v0}, Ljava/lang/String;->charAt(I)C

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    iget v2, p0, Lcom/activeandroid/util/Tokenizer;->mCurrent:I

    .line 16
    .line 17
    if-eq v1, v2, :cond_1

    .line 18
    .line 19
    return v0

    .line 20
    :cond_1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    iget-object v2, p0, Lcom/activeandroid/util/Tokenizer;->mStream:Ljava/io/InputStream;

    .line 25
    .line 26
    add-int/lit8 v3, v1, -0x1

    .line 27
    .line 28
    invoke-virtual {v2, v3}, Ljava/io/InputStream;->mark(I)V

    .line 29
    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    const/4 v3, 0x1

    .line 33
    :goto_0
    if-ge v3, v1, :cond_3

    .line 34
    .line 35
    iget-object v4, p0, Lcom/activeandroid/util/Tokenizer;->mStream:Ljava/io/InputStream;

    .line 36
    .line 37
    invoke-virtual {v4}, Ljava/io/InputStream;->read()I

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    invoke-virtual {p1, v3}, Ljava/lang/String;->charAt(I)C

    .line 42
    .line 43
    .line 44
    move-result v5

    .line 45
    if-eq v4, v5, :cond_2

    .line 46
    .line 47
    iget-object p1, p0, Lcom/activeandroid/util/Tokenizer;->mStream:Ljava/io/InputStream;

    .line 48
    .line 49
    invoke-virtual {p1}, Ljava/io/InputStream;->reset()V

    .line 50
    .line 51
    .line 52
    return v0

    .line 53
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_3
    return v2

    .line 57
    :cond_4
    :goto_1
    return v0
.end method
