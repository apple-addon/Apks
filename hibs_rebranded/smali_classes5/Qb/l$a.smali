.class public LQb/l$a;
.super LSb/e;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LQb/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public j:I

.field public k:LQb/l$d;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LSb/e;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a(LSb/a;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LSb/b;
        }
    .end annotation

    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-virtual {p1, v0}, LSb/a;->b(I)I

    .line 3
    .line 4
    .line 5
    invoke-virtual {p1}, LSb/a;->e()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    iput v1, p0, LQb/l$a;->j:I

    .line 10
    .line 11
    invoke-virtual {p1, v0}, LSb/a;->b(I)I

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, LQb/l$a;->k:LQb/l$d;

    .line 15
    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    new-instance v0, LQb/l$d;

    .line 19
    .line 20
    invoke-direct {v0}, LQb/l$d;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, LQb/l$a;->k:LQb/l$d;

    .line 24
    .line 25
    :cond_0
    iget-object v0, p0, LQb/l$a;->k:LQb/l$d;

    .line 26
    .line 27
    invoke-virtual {p1}, LSb/a;->e()I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    iput v1, v0, LQb/l$d;->j:I

    .line 32
    .line 33
    iget-object v0, p0, LQb/l$a;->k:LQb/l$d;

    .line 34
    .line 35
    invoke-virtual {p1}, LSb/a;->f()I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    int-to-short v1, v1

    .line 40
    iput-short v1, v0, LQb/l$d;->k:S

    .line 41
    .line 42
    iget-object v0, p0, LQb/l$a;->k:LQb/l$d;

    .line 43
    .line 44
    invoke-virtual {p1}, LSb/a;->f()I

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    int-to-short v1, v1

    .line 49
    iput-short v1, v0, LQb/l$d;->l:S

    .line 50
    .line 51
    iget-object v0, p0, LQb/l$a;->k:LQb/l$d;

    .line 52
    .line 53
    invoke-virtual {p1}, LSb/a;->g()I

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    int-to-byte v1, v1

    .line 58
    iput-byte v1, v0, LQb/l$d;->m:B

    .line 59
    .line 60
    iget-object v0, p0, LQb/l$a;->k:LQb/l$d;

    .line 61
    .line 62
    invoke-virtual {p1}, LSb/a;->g()I

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    int-to-byte v1, v1

    .line 67
    iput-byte v1, v0, LQb/l$d;->n:B

    .line 68
    .line 69
    iget v0, p1, LSb/a;->e:I

    .line 70
    .line 71
    const/4 v1, 0x6

    .line 72
    invoke-virtual {p1, v1}, LSb/a;->a(I)V

    .line 73
    .line 74
    .line 75
    iget-object v2, p0, LQb/l$a;->k:LQb/l$d;

    .line 76
    .line 77
    iget-object v3, v2, LQb/l$d;->o:[B

    .line 78
    .line 79
    if-nez v3, :cond_1

    .line 80
    .line 81
    new-array v3, v1, [B

    .line 82
    .line 83
    iput-object v3, v2, LQb/l$d;->o:[B

    .line 84
    .line 85
    :cond_1
    invoke-virtual {p1, v0}, LSb/a;->i(I)LSb/a;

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
    iget-object v2, p0, LQb/l$a;->k:LQb/l$d;

    .line 93
    .line 94
    iget-object v2, v2, LQb/l$d;->o:[B

    .line 95
    .line 96
    invoke-virtual {p1}, LSb/a;->g()I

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

.method public b(LSb/a;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LSb/b;
        }
    .end annotation

    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-virtual {p1, v0}, LSb/a;->b(I)I

    .line 3
    .line 4
    .line 5
    iget v0, p0, LQb/l$a;->j:I

    .line 6
    .line 7
    invoke-virtual {p1, v0}, LSb/a;->k(I)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, LQb/l$a;->k:LQb/l$d;

    .line 11
    .line 12
    iget v0, v0, LQb/l$d;->j:I

    .line 13
    .line 14
    invoke-virtual {p1, v0}, LSb/a;->k(I)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, LQb/l$a;->k:LQb/l$d;

    .line 18
    .line 19
    iget-short v0, v0, LQb/l$d;->k:S

    .line 20
    .line 21
    invoke-virtual {p1, v0}, LSb/a;->m(I)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, LQb/l$a;->k:LQb/l$d;

    .line 25
    .line 26
    iget-short v0, v0, LQb/l$d;->l:S

    .line 27
    .line 28
    invoke-virtual {p1, v0}, LSb/a;->m(I)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, LQb/l$a;->k:LQb/l$d;

    .line 32
    .line 33
    iget-byte v0, v0, LQb/l$d;->m:B

    .line 34
    .line 35
    invoke-virtual {p1, v0}, LSb/a;->n(I)V

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, LQb/l$a;->k:LQb/l$d;

    .line 39
    .line 40
    iget-byte v0, v0, LQb/l$d;->n:B

    .line 41
    .line 42
    invoke-virtual {p1, v0}, LSb/a;->n(I)V

    .line 43
    .line 44
    .line 45
    iget v0, p1, LSb/a;->e:I

    .line 46
    .line 47
    const/4 v1, 0x6

    .line 48
    invoke-virtual {p1, v1}, LSb/a;->a(I)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1, v0}, LSb/a;->i(I)LSb/a;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    const/4 v0, 0x0

    .line 56
    :goto_0
    if-ge v0, v1, :cond_0

    .line 57
    .line 58
    iget-object v2, p0, LQb/l$a;->k:LQb/l$d;

    .line 59
    .line 60
    iget-object v2, v2, LQb/l$d;->o:[B

    .line 61
    .line 62
    aget-byte v2, v2, v0

    .line 63
    .line 64
    invoke-virtual {p1, v2}, LSb/a;->n(I)V

    .line 65
    .line 66
    .line 67
    add-int/lit8 v0, v0, 0x1

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_0
    return-void
.end method
