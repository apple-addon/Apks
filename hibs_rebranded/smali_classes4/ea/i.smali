.class public final Lea/i;
.super Lea/h;
.source "SourceFile"


# annotations
.annotation build LV9/c;
.end annotation


# instance fields
.field public b:[B
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field

.field public volatile c:Z


# direct methods
.method public constructor <init>(Lea/h$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lea/h;-><init>(Lea/h$a;)V

    const/4 p1, 0x0

    .line 2
    iput-object p1, p0, Lea/i;->b:[B

    return-void
.end method

.method public constructor <init>(Lea/h$a;Ljava/lang/String;)V
    .locals 1

    .line 7
    sget-object v0, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-virtual {p2, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object p2

    invoke-direct {p0, p1, p2}, Lea/i;-><init>(Lea/h$a;[B)V

    return-void
.end method

.method public constructor <init>(Lea/h$a;[B)V
    .locals 0

    .line 3
    invoke-direct {p0, p1}, Lea/i;-><init>(Lea/h$a;)V

    if-eqz p2, :cond_0

    .line 4
    array-length p1, p2

    if-eqz p1, :cond_0

    .line 5
    iput-object p2, p0, Lea/i;->b:[B

    return-void

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Token must not be empty"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method


# virtual methods
.method public bridge synthetic a()Lea/h;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lea/i;->s()Lea/i;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public r()V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lea/i;->c:Z

    .line 3
    .line 4
    iget-object v0, p0, Lea/i;->b:[B

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([BB)V

    .line 10
    .line 11
    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    iput-object v0, p0, Lea/i;->b:[B

    .line 14
    .line 15
    return-void
.end method

.method public s()Lea/i;
    .locals 4

    .line 1
    iget-boolean v0, p0, Lea/i;->c:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lea/i;->b:[B

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    new-instance v0, Lea/i;

    .line 10
    .line 11
    invoke-virtual {p0}, Lea/h;->b()Lea/h$a;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-direct {v0, v1}, Lea/i;-><init>(Lea/h$a;)V

    .line 16
    .line 17
    .line 18
    return-object v0

    .line 19
    :cond_0
    new-instance v0, Lea/i;

    .line 20
    .line 21
    invoke-virtual {p0}, Lea/h;->b()Lea/h$a;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    iget-object v2, p0, Lea/i;->b:[B

    .line 26
    .line 27
    array-length v3, v2

    .line 28
    invoke-static {v2, v3}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-direct {v0, v1, v2}, Lea/i;-><init>(Lea/h$a;[B)V

    .line 33
    .line 34
    .line 35
    return-object v0

    .line 36
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 37
    .line 38
    const-string v1, "Cannot clone: credentials already have been cleared"

    .line 39
    .line 40
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    throw v0
.end method

.method public t()[B
    .locals 2
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation

    .line 1
    iget-boolean v0, p0, Lea/i;->c:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lea/i;->b:[B

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 9
    .line 10
    const-string v1, "Credentials already have been cleared"

    .line 11
    .line 12
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw v0
.end method

.method public u()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lea/i;->b:[B

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    return v0
.end method
