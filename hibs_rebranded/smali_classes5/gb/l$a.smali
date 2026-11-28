.class public Lgb/l$a;
.super Lib/e;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lgb/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public a:I

.field public b:Lgb/l$d;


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
    .locals 4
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
    move-result v1

    .line 9
    iput v1, p0, Lgb/l$a;->a:I

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Lib/a;->b(I)I

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lgb/l$a;->b:Lgb/l$d;

    .line 15
    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    new-instance v0, Lgb/l$d;

    .line 19
    .line 20
    invoke-direct {v0}, Lgb/l$d;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lgb/l$a;->b:Lgb/l$d;

    .line 24
    .line 25
    :cond_0
    iget-object v0, p0, Lgb/l$a;->b:Lgb/l$d;

    .line 26
    .line 27
    invoke-virtual {p1}, Lib/a;->e()I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    iput v1, v0, Lgb/l$d;->a:I

    .line 32
    .line 33
    iget-object v0, p0, Lgb/l$a;->b:Lgb/l$d;

    .line 34
    .line 35
    invoke-virtual {p1}, Lib/a;->f()I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    int-to-short v1, v1

    .line 40
    iput-short v1, v0, Lgb/l$d;->b:S

    .line 41
    .line 42
    iget-object v0, p0, Lgb/l$a;->b:Lgb/l$d;

    .line 43
    .line 44
    invoke-virtual {p1}, Lib/a;->f()I

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    int-to-short v1, v1

    .line 49
    iput-short v1, v0, Lgb/l$d;->c:S

    .line 50
    .line 51
    iget-object v0, p0, Lgb/l$a;->b:Lgb/l$d;

    .line 52
    .line 53
    invoke-virtual {p1}, Lib/a;->g()I

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    int-to-byte v1, v1

    .line 58
    iput-byte v1, v0, Lgb/l$d;->d:B

    .line 59
    .line 60
    iget-object v0, p0, Lgb/l$a;->b:Lgb/l$d;

    .line 61
    .line 62
    invoke-virtual {p1}, Lib/a;->g()I

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    int-to-byte v1, v1

    .line 67
    iput-byte v1, v0, Lgb/l$d;->e:B

    .line 68
    .line 69
    iget v0, p1, Lib/a;->e:I

    .line 70
    .line 71
    const/4 v1, 0x6

    .line 72
    invoke-virtual {p1, v1}, Lib/a;->a(I)V

    .line 73
    .line 74
    .line 75
    iget-object v2, p0, Lgb/l$a;->b:Lgb/l$d;

    .line 76
    .line 77
    iget-object v3, v2, Lgb/l$d;->f:[B

    .line 78
    .line 79
    if-nez v3, :cond_1

    .line 80
    .line 81
    new-array v3, v1, [B

    .line 82
    .line 83
    iput-object v3, v2, Lgb/l$d;->f:[B

    .line 84
    .line 85
    :cond_1
    invoke-virtual {p1, v0}, Lib/a;->i(I)Lib/a;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    const/4 v0, 0x0

    .line 90
    :goto_0
    if-ge v0, v1, :cond_2

    .line 91
    .line 92
    iget-object v2, p0, Lgb/l$a;->b:Lgb/l$d;

    .line 93
    .line 94
    iget-object v2, v2, Lgb/l$d;->f:[B

    .line 95
    .line 96
    invoke-virtual {p1}, Lib/a;->g()I

    .line 97
    .line 98
    .line 99
    move-result v3

    .line 100
    int-to-byte v3, v3

    .line 101
    aput-byte v3, v2, v0

    .line 102
    .line 103
    add-int/lit8 v0, v0, 0x1

    .line 104
    .line 105
    goto :goto_0

    .line 106
    :cond_2
    return-void
.end method

.method public m(Lib/a;)V
    .locals 3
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
    iget v0, p0, Lgb/l$a;->a:I

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Lib/a;->k(I)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lgb/l$a;->b:Lgb/l$d;

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    iget v0, v0, Lgb/l$d;->a:I

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Lib/a;->k(I)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lgb/l$a;->b:Lgb/l$d;

    .line 20
    .line 21
    iget-short v0, v0, Lgb/l$d;->b:S

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Lib/a;->m(I)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lgb/l$a;->b:Lgb/l$d;

    .line 27
    .line 28
    iget-short v0, v0, Lgb/l$d;->c:S

    .line 29
    .line 30
    invoke-virtual {p1, v0}, Lib/a;->m(I)V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, Lgb/l$a;->b:Lgb/l$d;

    .line 34
    .line 35
    iget-byte v0, v0, Lgb/l$d;->d:B

    .line 36
    .line 37
    invoke-virtual {p1, v0}, Lib/a;->n(I)V

    .line 38
    .line 39
    .line 40
    iget-object v0, p0, Lgb/l$a;->b:Lgb/l$d;

    .line 41
    .line 42
    iget-byte v0, v0, Lgb/l$d;->e:B

    .line 43
    .line 44
    invoke-virtual {p1, v0}, Lib/a;->n(I)V

    .line 45
    .line 46
    .line 47
    iget v0, p1, Lib/a;->e:I

    .line 48
    .line 49
    const/4 v1, 0x6

    .line 50
    invoke-virtual {p1, v1}, Lib/a;->a(I)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1, v0}, Lib/a;->i(I)Lib/a;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    const/4 v0, 0x0

    .line 58
    :goto_0
    if-ge v0, v1, :cond_0

    .line 59
    .line 60
    iget-object v2, p0, Lgb/l$a;->b:Lgb/l$d;

    .line 61
    .line 62
    iget-object v2, v2, Lgb/l$d;->f:[B

    .line 63
    .line 64
    aget-byte v2, v2, v0

    .line 65
    .line 66
    invoke-virtual {p1, v2}, Lib/a;->n(I)V

    .line 67
    .line 68
    .line 69
    add-int/lit8 v0, v0, 0x1

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_0
    return-void

    .line 73
    :cond_1
    new-instance p1, Lib/b;

    .line 74
    .line 75
    const-string v0, "ref pointer cannot be null"

    .line 76
    .line 77
    invoke-direct {p1, v0}, Lib/b;-><init>(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    throw p1
.end method
