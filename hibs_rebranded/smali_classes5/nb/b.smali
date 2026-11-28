.class public Lnb/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lnb/c;


# instance fields
.field public a:I

.field public b:[Lnb/a;

.field public c:LLb/C;

.field public d:LLb/C;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>([BII)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lnb/b;->g([BII)I

    return-void
.end method


# virtual methods
.method public final d()[Lnb/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lnb/b;->b:[Lnb/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public final f()LLb/C;
    .locals 1

    .line 1
    iget-object v0, p0, Lnb/b;->d:LLb/C;

    .line 2
    .line 3
    return-object v0
.end method

.method public g([BII)I
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Llb/h;
        }
    .end annotation

    .line 1
    add-int/lit8 v0, p2, 0x2

    .line 2
    .line 3
    invoke-static {p1, v0}, LFb/a;->a([BI)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iput v0, p0, Lnb/b;->a:I

    .line 8
    .line 9
    add-int/lit8 v0, p2, 0x4

    .line 10
    .line 11
    invoke-static {p1, v0}, LFb/a;->b([BI)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    add-int/lit8 v1, p2, 0x8

    .line 16
    .line 17
    invoke-static {p1, v1}, LFb/a;->b([BI)I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    add-int/lit8 v2, p2, 0xc

    .line 22
    .line 23
    invoke-static {p1, v2}, LFb/a;->b([BI)I

    .line 24
    .line 25
    .line 26
    add-int/lit8 v2, p2, 0x10

    .line 27
    .line 28
    invoke-static {p1, v2}, LFb/a;->b([BI)I

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-lez v0, :cond_0

    .line 33
    .line 34
    add-int/2addr v0, p2

    .line 35
    new-instance v3, LLb/C;

    .line 36
    .line 37
    invoke-direct {v3, p1, v0}, LLb/C;-><init>([BI)V

    .line 38
    .line 39
    .line 40
    iput-object v3, p0, Lnb/b;->c:LLb/C;

    .line 41
    .line 42
    :cond_0
    if-lez v1, :cond_1

    .line 43
    .line 44
    add-int/2addr v1, p2

    .line 45
    new-instance v0, LLb/C;

    .line 46
    .line 47
    invoke-direct {v0, p1, v1}, LLb/C;-><init>([BI)V

    .line 48
    .line 49
    .line 50
    iput-object v0, p0, Lnb/b;->d:LLb/C;

    .line 51
    .line 52
    :cond_1
    add-int v0, p2, v2

    .line 53
    .line 54
    if-lez v2, :cond_3

    .line 55
    .line 56
    add-int/lit8 v1, v0, 0x2

    .line 57
    .line 58
    invoke-static {p1, v1}, LFb/a;->a([BI)I

    .line 59
    .line 60
    .line 61
    add-int/lit8 v1, v0, 0x4

    .line 62
    .line 63
    invoke-static {p1, v1}, LFb/a;->b([BI)I

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    add-int/lit8 v0, v0, 0x8

    .line 68
    .line 69
    const/16 v2, 0x1000

    .line 70
    .line 71
    if-gt v1, v2, :cond_2

    .line 72
    .line 73
    new-array v2, v1, [Lnb/a;

    .line 74
    .line 75
    iput-object v2, p0, Lnb/b;->b:[Lnb/a;

    .line 76
    .line 77
    const/4 v2, 0x0

    .line 78
    :goto_0
    if-ge v2, v1, :cond_4

    .line 79
    .line 80
    iget-object v3, p0, Lnb/b;->b:[Lnb/a;

    .line 81
    .line 82
    new-instance v4, Lnb/a;

    .line 83
    .line 84
    invoke-direct {v4}, Lnb/a;-><init>()V

    .line 85
    .line 86
    .line 87
    aput-object v4, v3, v2

    .line 88
    .line 89
    iget-object v3, p0, Lnb/b;->b:[Lnb/a;

    .line 90
    .line 91
    aget-object v3, v3, v2

    .line 92
    .line 93
    sub-int v4, p3, v0

    .line 94
    .line 95
    invoke-virtual {v3, p1, v0, v4}, Lnb/a;->g([BII)I

    .line 96
    .line 97
    .line 98
    move-result v3

    .line 99
    add-int/2addr v0, v3

    .line 100
    add-int/lit8 v2, v2, 0x1

    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_2
    new-instance p1, Llb/h;

    .line 104
    .line 105
    const-string p2, "Invalid SecurityDescriptor"

    .line 106
    .line 107
    invoke-direct {p1, p2}, Llb/h;-><init>(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    throw p1

    .line 111
    :cond_3
    const/4 p1, 0x0

    .line 112
    iput-object p1, p0, Lnb/b;->b:[Lnb/a;

    .line 113
    .line 114
    :cond_4
    sub-int/2addr v0, p2

    .line 115
    return v0
.end method

.method public final h()LLb/C;
    .locals 1

    .line 1
    iget-object v0, p0, Lnb/b;->c:LLb/C;

    .line 2
    .line 3
    return-object v0
.end method

.method public final i()I
    .locals 1

    .line 1
    iget v0, p0, Lnb/b;->a:I

    .line 2
    .line 3
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lnb/b;->b:[Lnb/a;

    .line 2
    .line 3
    const-string v1, "SecurityDescriptor:\n"

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    :goto_0
    iget-object v2, p0, Lnb/b;->b:[Lnb/a;

    .line 9
    .line 10
    array-length v2, v2

    .line 11
    if-ge v0, v2, :cond_1

    .line 12
    .line 13
    new-instance v2, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, Lnb/b;->b:[Lnb/a;

    .line 22
    .line 23
    aget-object v1, v1, v0

    .line 24
    .line 25
    invoke-virtual {v1}, Lnb/a;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string v1, "\n"

    .line 33
    .line 34
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    add-int/lit8 v0, v0, 0x1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 45
    .line 46
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    const-string v1, "NULL"

    .line 53
    .line 54
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    :cond_1
    return-object v1
.end method
