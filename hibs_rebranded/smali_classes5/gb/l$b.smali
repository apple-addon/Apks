.class public Lgb/l$b;
.super Lib/e;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lgb/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field public a:B

.field public b:B

.field public c:[B

.field public d:[I


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lib/e;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public k(Lib/a;)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lib/b;
        }
    .end annotation

    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-virtual {p1, v0}, Lib/a;->b(I)I

    .line 3
    .line 4
    .line 5
    invoke-virtual {p1}, Lib/a;->e()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-virtual {p1}, Lib/a;->g()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    int-to-byte v1, v1

    .line 14
    iput-byte v1, p0, Lgb/l$b;->a:B

    .line 15
    .line 16
    invoke-virtual {p1}, Lib/a;->g()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    int-to-byte v1, v1

    .line 21
    iput-byte v1, p0, Lgb/l$b;->b:B

    .line 22
    .line 23
    iget v1, p1, Lib/a;->e:I

    .line 24
    .line 25
    const/4 v2, 0x6

    .line 26
    invoke-virtual {p1, v2}, Lib/a;->a(I)V

    .line 27
    .line 28
    .line 29
    iget v3, p1, Lib/a;->e:I

    .line 30
    .line 31
    mul-int/lit8 v4, v0, 0x4

    .line 32
    .line 33
    invoke-virtual {p1, v4}, Lib/a;->a(I)V

    .line 34
    .line 35
    .line 36
    iget-object v4, p0, Lgb/l$b;->c:[B

    .line 37
    .line 38
    if-nez v4, :cond_0

    .line 39
    .line 40
    new-array v4, v2, [B

    .line 41
    .line 42
    iput-object v4, p0, Lgb/l$b;->c:[B

    .line 43
    .line 44
    :cond_0
    invoke-virtual {p1, v1}, Lib/a;->i(I)Lib/a;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    const/4 v1, 0x0

    .line 49
    const/4 v4, 0x0

    .line 50
    :goto_0
    if-ge v4, v2, :cond_1

    .line 51
    .line 52
    iget-object v5, p0, Lgb/l$b;->c:[B

    .line 53
    .line 54
    invoke-virtual {p1}, Lib/a;->g()I

    .line 55
    .line 56
    .line 57
    move-result v6

    .line 58
    int-to-byte v6, v6

    .line 59
    aput-byte v6, v5, v4

    .line 60
    .line 61
    add-int/lit8 v4, v4, 0x1

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_1
    iget-object v2, p0, Lgb/l$b;->d:[I

    .line 65
    .line 66
    if-nez v2, :cond_3

    .line 67
    .line 68
    if-ltz v0, :cond_2

    .line 69
    .line 70
    const v2, 0xffff

    .line 71
    .line 72
    .line 73
    if-gt v0, v2, :cond_2

    .line 74
    .line 75
    new-array v2, v0, [I

    .line 76
    .line 77
    iput-object v2, p0, Lgb/l$b;->d:[I

    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_2
    new-instance p1, Lib/b;

    .line 81
    .line 82
    const-string v0, "invalid array conformance"

    .line 83
    .line 84
    invoke-direct {p1, v0}, Lib/b;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    throw p1

    .line 88
    :cond_3
    :goto_1
    invoke-virtual {p1, v3}, Lib/a;->i(I)Lib/a;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    :goto_2
    if-ge v1, v0, :cond_4

    .line 93
    .line 94
    iget-object v2, p0, Lgb/l$b;->d:[I

    .line 95
    .line 96
    invoke-virtual {p1}, Lib/a;->e()I

    .line 97
    .line 98
    .line 99
    move-result v3

    .line 100
    aput v3, v2, v1

    .line 101
    .line 102
    add-int/lit8 v1, v1, 0x1

    .line 103
    .line 104
    goto :goto_2

    .line 105
    :cond_4
    return-void
.end method

.method public m(Lib/a;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lib/b;
        }
    .end annotation

    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-virtual {p1, v0}, Lib/a;->b(I)I

    .line 3
    .line 4
    .line 5
    iget-byte v0, p0, Lgb/l$b;->b:B

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Lib/a;->k(I)V

    .line 8
    .line 9
    .line 10
    iget-byte v1, p0, Lgb/l$b;->a:B

    .line 11
    .line 12
    invoke-virtual {p1, v1}, Lib/a;->n(I)V

    .line 13
    .line 14
    .line 15
    iget-byte v1, p0, Lgb/l$b;->b:B

    .line 16
    .line 17
    invoke-virtual {p1, v1}, Lib/a;->n(I)V

    .line 18
    .line 19
    .line 20
    iget v1, p1, Lib/a;->e:I

    .line 21
    .line 22
    const/4 v2, 0x6

    .line 23
    invoke-virtual {p1, v2}, Lib/a;->a(I)V

    .line 24
    .line 25
    .line 26
    iget v3, p1, Lib/a;->e:I

    .line 27
    .line 28
    mul-int/lit8 v4, v0, 0x4

    .line 29
    .line 30
    invoke-virtual {p1, v4}, Lib/a;->a(I)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1, v1}, Lib/a;->i(I)Lib/a;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    const/4 v1, 0x0

    .line 38
    const/4 v4, 0x0

    .line 39
    :goto_0
    if-ge v4, v2, :cond_0

    .line 40
    .line 41
    iget-object v5, p0, Lgb/l$b;->c:[B

    .line 42
    .line 43
    aget-byte v5, v5, v4

    .line 44
    .line 45
    invoke-virtual {p1, v5}, Lib/a;->n(I)V

    .line 46
    .line 47
    .line 48
    add-int/lit8 v4, v4, 0x1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    invoke-virtual {p1, v3}, Lib/a;->i(I)Lib/a;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    :goto_1
    if-ge v1, v0, :cond_1

    .line 56
    .line 57
    iget-object v2, p0, Lgb/l$b;->d:[I

    .line 58
    .line 59
    aget v2, v2, v1

    .line 60
    .line 61
    invoke-virtual {p1, v2}, Lib/a;->k(I)V

    .line 62
    .line 63
    .line 64
    add-int/lit8 v1, v1, 0x1

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_1
    return-void
.end method
