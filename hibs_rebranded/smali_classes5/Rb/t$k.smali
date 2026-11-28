.class public LRb/t$k;
.super LSb/e;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LRb/t;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "k"
.end annotation


# instance fields
.field public j:I

.field public k:LQb/l$c;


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
    .locals 5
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
    iput v1, p0, LRb/t$k;->j:I

    .line 10
    .line 11
    invoke-virtual {p1, v0}, LSb/a;->b(I)I

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, LRb/t$k;->k:LQb/l$c;

    .line 15
    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    new-instance v0, LQb/l$c;

    .line 19
    .line 20
    invoke-direct {v0}, LQb/l$c;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, LRb/t$k;->k:LQb/l$c;

    .line 24
    .line 25
    :cond_0
    iget-object v0, p0, LRb/t$k;->k:LQb/l$c;

    .line 26
    .line 27
    invoke-virtual {p1}, LSb/a;->f()I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    int-to-short v1, v1

    .line 32
    iput-short v1, v0, LQb/l$c;->j:S

    .line 33
    .line 34
    iget-object v0, p0, LRb/t$k;->k:LQb/l$c;

    .line 35
    .line 36
    invoke-virtual {p1}, LSb/a;->f()I

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    int-to-short v1, v1

    .line 41
    iput-short v1, v0, LQb/l$c;->k:S

    .line 42
    .line 43
    invoke-virtual {p1}, LSb/a;->e()I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-eqz v0, :cond_3

    .line 48
    .line 49
    iget-object p1, p1, LSb/a;->g:LSb/a;

    .line 50
    .line 51
    invoke-virtual {p1}, LSb/a;->e()I

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    invoke-virtual {p1}, LSb/a;->e()I

    .line 56
    .line 57
    .line 58
    invoke-virtual {p1}, LSb/a;->e()I

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    iget v2, p1, LSb/a;->e:I

    .line 63
    .line 64
    mul-int/lit8 v3, v1, 0x2

    .line 65
    .line 66
    invoke-virtual {p1, v3}, LSb/a;->a(I)V

    .line 67
    .line 68
    .line 69
    iget-object v3, p0, LRb/t$k;->k:LQb/l$c;

    .line 70
    .line 71
    iget-object v4, v3, LQb/l$c;->l:[S

    .line 72
    .line 73
    if-nez v4, :cond_2

    .line 74
    .line 75
    if-ltz v0, :cond_1

    .line 76
    .line 77
    const v4, 0xffff

    .line 78
    .line 79
    .line 80
    if-gt v0, v4, :cond_1

    .line 81
    .line 82
    new-array v0, v0, [S

    .line 83
    .line 84
    iput-object v0, v3, LQb/l$c;->l:[S

    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_1
    new-instance p1, LSb/b;

    .line 88
    .line 89
    const-string v0, "invalid array conformance"

    .line 90
    .line 91
    invoke-direct {p1, v0}, LSb/b;-><init>(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    throw p1

    .line 95
    :cond_2
    :goto_0
    invoke-virtual {p1, v2}, LSb/a;->i(I)LSb/a;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    const/4 v0, 0x0

    .line 100
    :goto_1
    if-ge v0, v1, :cond_3

    .line 101
    .line 102
    iget-object v2, p0, LRb/t$k;->k:LQb/l$c;

    .line 103
    .line 104
    iget-object v2, v2, LQb/l$c;->l:[S

    .line 105
    .line 106
    invoke-virtual {p1}, LSb/a;->f()I

    .line 107
    .line 108
    .line 109
    move-result v3

    .line 110
    int-to-short v3, v3

    .line 111
    aput-short v3, v2, v0

    .line 112
    .line 113
    add-int/lit8 v0, v0, 0x1

    .line 114
    .line 115
    goto :goto_1

    .line 116
    :cond_3
    return-void
.end method

.method public b(LSb/a;)V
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
    iget v0, p0, LRb/t$k;->j:I

    .line 6
    .line 7
    invoke-virtual {p1, v0}, LSb/a;->k(I)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, LRb/t$k;->k:LQb/l$c;

    .line 11
    .line 12
    iget-short v0, v0, LQb/l$c;->j:S

    .line 13
    .line 14
    invoke-virtual {p1, v0}, LSb/a;->m(I)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, LRb/t$k;->k:LQb/l$c;

    .line 18
    .line 19
    iget-short v0, v0, LQb/l$c;->k:S

    .line 20
    .line 21
    invoke-virtual {p1, v0}, LSb/a;->m(I)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, LRb/t$k;->k:LQb/l$c;

    .line 25
    .line 26
    iget-object v0, v0, LQb/l$c;->l:[S

    .line 27
    .line 28
    const/4 v1, 0x1

    .line 29
    invoke-virtual {p1, v0, v1}, LSb/a;->l(Ljava/lang/Object;I)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, LRb/t$k;->k:LQb/l$c;

    .line 33
    .line 34
    iget-object v1, v0, LQb/l$c;->l:[S

    .line 35
    .line 36
    if-eqz v1, :cond_0

    .line 37
    .line 38
    iget-object p1, p1, LSb/a;->g:LSb/a;

    .line 39
    .line 40
    iget-short v1, v0, LQb/l$c;->j:S

    .line 41
    .line 42
    div-int/lit8 v1, v1, 0x2

    .line 43
    .line 44
    iget-short v0, v0, LQb/l$c;->k:S

    .line 45
    .line 46
    div-int/lit8 v0, v0, 0x2

    .line 47
    .line 48
    invoke-virtual {p1, v0}, LSb/a;->k(I)V

    .line 49
    .line 50
    .line 51
    const/4 v0, 0x0

    .line 52
    invoke-virtual {p1, v0}, LSb/a;->k(I)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1, v1}, LSb/a;->k(I)V

    .line 56
    .line 57
    .line 58
    iget v2, p1, LSb/a;->e:I

    .line 59
    .line 60
    mul-int/lit8 v3, v1, 0x2

    .line 61
    .line 62
    invoke-virtual {p1, v3}, LSb/a;->a(I)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p1, v2}, LSb/a;->i(I)LSb/a;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    :goto_0
    if-ge v0, v1, :cond_0

    .line 70
    .line 71
    iget-object v2, p0, LRb/t$k;->k:LQb/l$c;

    .line 72
    .line 73
    iget-object v2, v2, LQb/l$c;->l:[S

    .line 74
    .line 75
    aget-short v2, v2, v0

    .line 76
    .line 77
    invoke-virtual {p1, v2}, LSb/a;->m(I)V

    .line 78
    .line 79
    .line 80
    add-int/lit8 v0, v0, 0x1

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_0
    return-void
.end method
