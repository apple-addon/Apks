.class public Lk9/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Cloneable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lk9/n$a;
    }
.end annotation


# instance fields
.field public a:[Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/16 v0, 0x80

    .line 2
    new-array v0, v0, [Z

    iput-object v0, p0, Lk9/n;->a:[Z

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 2

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/16 v0, 0x80

    .line 7
    new-array v0, v0, [Z

    iput-object v0, p0, Lk9/n;->a:[Z

    const/4 v0, 0x0

    .line 8
    :goto_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v1

    if-lt v0, v1, :cond_0

    return-void

    .line 9
    :cond_0
    invoke-virtual {p1, v0}, Ljava/lang/String;->charAt(I)C

    move-result v1

    invoke-static {v1}, Lk9/n$a;->a(C)Lk9/n$a;

    move-result-object v1

    invoke-virtual {p0, v1}, Lk9/n;->a(Lk9/n$a;)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_0
.end method

.method public constructor <init>(Lk9/n$a;)V
    .locals 2

    .line 10
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/16 v0, 0x80

    .line 11
    new-array v0, v0, [Z

    iput-object v0, p0, Lk9/n;->a:[Z

    .line 12
    iget-char p1, p1, Lk9/n$a;->a:C

    const/4 v1, 0x1

    aput-boolean v1, v0, p1

    return-void
.end method

.method public constructor <init>(Lk9/n;)V
    .locals 3

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/16 v0, 0x80

    .line 4
    new-array v0, v0, [Z

    iput-object v0, p0, Lk9/n;->a:[Z

    .line 5
    iget-object p1, p1, Lk9/n;->a:[Z

    const/4 v1, 0x0

    array-length v2, v0

    invoke-static {p1, v1, v0, v1, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    return-void
.end method


# virtual methods
.method public a(Lk9/n$a;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lk9/n;->a:[Z

    .line 2
    .line 3
    iget-char p1, p1, Lk9/n$a;->a:C

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    aput-boolean v1, v0, p1

    .line 7
    .line 8
    return-void
.end method

.method public b(Lk9/n;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p1, Lk9/n;->a:[Z

    .line 3
    .line 4
    array-length v2, v1

    .line 5
    if-lt v0, v2, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    aget-boolean v1, v1, v0

    .line 9
    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    iget-object v1, p0, Lk9/n;->a:[Z

    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    aput-boolean v2, v1, v0

    .line 16
    .line 17
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 18
    .line 19
    goto :goto_0
.end method

.method public c(Lk9/n$a;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lk9/n;->a:[Z

    .line 2
    .line 3
    iget-char p1, p1, Lk9/n$a;->a:C

    .line 4
    .line 5
    aget-boolean p1, v0, p1

    .line 6
    .line 7
    return p1
.end method

.method public clone()Ljava/lang/Object;
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-super {p0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    check-cast v1, Lk9/n;
    :try_end_0
    .catch Ljava/lang/CloneNotSupportedException; {:try_start_0 .. :try_end_0} :catch_1

    .line 7
    .line 8
    const/16 v0, 0x80

    .line 9
    .line 10
    :try_start_1
    new-array v0, v0, [Z

    .line 11
    .line 12
    iput-object v0, v1, Lk9/n;->a:[Z

    .line 13
    .line 14
    iget-object v2, p0, Lk9/n;->a:[Z

    .line 15
    .line 16
    array-length v3, v2

    .line 17
    const/4 v4, 0x0

    .line 18
    invoke-static {v2, v4, v0, v4, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V
    :try_end_1
    .catch Ljava/lang/CloneNotSupportedException; {:try_start_1 .. :try_end_1} :catch_0

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catch_0
    move-object v0, v1

    .line 23
    :catch_1
    move-object v1, v0

    .line 24
    :goto_0
    return-object v1
.end method

.method public d(Lk9/n;)Z
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    iget-object v2, p1, Lk9/n;->a:[Z

    .line 4
    .line 5
    array-length v3, v2

    .line 6
    if-lt v1, v3, :cond_0

    .line 7
    .line 8
    const/4 p1, 0x1

    .line 9
    return p1

    .line 10
    :cond_0
    aget-boolean v2, v2, v1

    .line 11
    .line 12
    if-eqz v2, :cond_1

    .line 13
    .line 14
    iget-object v2, p0, Lk9/n;->a:[Z

    .line 15
    .line 16
    aget-boolean v2, v2, v1

    .line 17
    .line 18
    if-nez v2, :cond_1

    .line 19
    .line 20
    return v0

    .line 21
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 22
    .line 23
    goto :goto_0
.end method

.method public e()[Lk9/n$a;
    .locals 4

    .line 1
    new-instance v0, Ljava/util/Vector;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/Vector;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    :goto_0
    iget-object v2, p0, Lk9/n;->a:[Z

    .line 8
    .line 9
    array-length v3, v2

    .line 10
    if-lt v1, v3, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/util/Vector;->size()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    new-array v1, v1, [Lk9/n$a;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/util/Vector;->copyInto([Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    return-object v1

    .line 22
    :cond_0
    aget-boolean v2, v2, v1

    .line 23
    .line 24
    if-eqz v2, :cond_1

    .line 25
    .line 26
    int-to-char v2, v1

    .line 27
    invoke-static {v2}, Lk9/n$a;->a(C)Lk9/n$a;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v0, v2}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 35
    .line 36
    goto :goto_0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    instance-of v0, p1, Lk9/n;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    check-cast p1, Lk9/n;

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    :goto_0
    iget-object v2, p1, Lk9/n;->a:[Z

    .line 11
    .line 12
    array-length v3, v2

    .line 13
    if-lt v0, v3, :cond_1

    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    return p1

    .line 17
    :cond_1
    aget-boolean v2, v2, v0

    .line 18
    .line 19
    iget-object v3, p0, Lk9/n;->a:[Z

    .line 20
    .line 21
    aget-boolean v3, v3, v0

    .line 22
    .line 23
    if-eq v2, v3, :cond_2

    .line 24
    .line 25
    return v1

    .line 26
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 27
    .line 28
    goto :goto_0
.end method

.method public f(Lk9/n$a;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lk9/n;->a:[Z

    .line 2
    .line 3
    iget-char p1, p1, Lk9/n$a;->a:C

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    aput-boolean v1, v0, p1

    .line 7
    .line 8
    return-void
.end method

.method public g(Lk9/n;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    iget-object v2, p1, Lk9/n;->a:[Z

    .line 4
    .line 5
    array-length v3, v2

    .line 6
    if-lt v1, v3, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    aget-boolean v2, v2, v1

    .line 10
    .line 11
    if-eqz v2, :cond_1

    .line 12
    .line 13
    iget-object v2, p0, Lk9/n;->a:[Z

    .line 14
    .line 15
    aput-boolean v0, v2, v1

    .line 16
    .line 17
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 18
    .line 19
    goto :goto_0
.end method

.method public hashCode()I
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    iget-object v2, p0, Lk9/n;->a:[Z

    .line 4
    .line 5
    array-length v3, v2

    .line 6
    if-lt v0, v3, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    aget-boolean v2, v2, v0

    .line 10
    .line 11
    if-eqz v2, :cond_1

    .line 12
    .line 13
    add-int/lit8 v1, v1, 0x1

    .line 14
    .line 15
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 16
    .line 17
    goto :goto_0
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuffer;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    :goto_0
    iget-object v2, p0, Lk9/n;->a:[Z

    .line 8
    .line 9
    array-length v3, v2

    .line 10
    if-lt v1, v3, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    return-object v0

    .line 17
    :cond_0
    aget-boolean v2, v2, v1

    .line 18
    .line 19
    if-eqz v2, :cond_1

    .line 20
    .line 21
    int-to-char v2, v1

    .line 22
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 23
    .line 24
    .line 25
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 26
    .line 27
    goto :goto_0
.end method
