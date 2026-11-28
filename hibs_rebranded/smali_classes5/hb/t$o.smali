.class public Lhb/t$o;
.super Lib/e;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lhb/t;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "o"
.end annotation


# instance fields
.field public a:S

.field public b:Lgb/l$c;

.field public c:I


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
    .locals 5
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
    invoke-virtual {p1}, Lib/a;->f()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    int-to-short v1, v1

    .line 10
    iput-short v1, p0, Lhb/t$o;->a:S

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Lib/a;->b(I)I

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lhb/t$o;->b:Lgb/l$c;

    .line 16
    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    new-instance v0, Lgb/l$c;

    .line 20
    .line 21
    invoke-direct {v0}, Lgb/l$c;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, Lhb/t$o;->b:Lgb/l$c;

    .line 25
    .line 26
    :cond_0
    iget-object v0, p0, Lhb/t$o;->b:Lgb/l$c;

    .line 27
    .line 28
    invoke-virtual {p1}, Lib/a;->f()I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    int-to-short v1, v1

    .line 33
    iput-short v1, v0, Lgb/l$c;->a:S

    .line 34
    .line 35
    iget-object v0, p0, Lhb/t$o;->b:Lgb/l$c;

    .line 36
    .line 37
    invoke-virtual {p1}, Lib/a;->f()I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    int-to-short v1, v1

    .line 42
    iput-short v1, v0, Lgb/l$c;->b:S

    .line 43
    .line 44
    invoke-virtual {p1}, Lib/a;->e()I

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    invoke-virtual {p1}, Lib/a;->e()I

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    iput v1, p0, Lhb/t$o;->c:I

    .line 53
    .line 54
    if-eqz v0, :cond_3

    .line 55
    .line 56
    iget-object p1, p1, Lib/a;->g:Lib/a;

    .line 57
    .line 58
    invoke-virtual {p1}, Lib/a;->e()I

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    invoke-virtual {p1}, Lib/a;->e()I

    .line 63
    .line 64
    .line 65
    invoke-virtual {p1}, Lib/a;->e()I

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    iget v2, p1, Lib/a;->e:I

    .line 70
    .line 71
    mul-int/lit8 v3, v1, 0x2

    .line 72
    .line 73
    invoke-virtual {p1, v3}, Lib/a;->a(I)V

    .line 74
    .line 75
    .line 76
    iget-object v3, p0, Lhb/t$o;->b:Lgb/l$c;

    .line 77
    .line 78
    iget-object v4, v3, Lgb/l$c;->c:[S

    .line 79
    .line 80
    if-nez v4, :cond_2

    .line 81
    .line 82
    if-ltz v0, :cond_1

    .line 83
    .line 84
    const v4, 0xffff

    .line 85
    .line 86
    .line 87
    if-gt v0, v4, :cond_1

    .line 88
    .line 89
    new-array v0, v0, [S

    .line 90
    .line 91
    iput-object v0, v3, Lgb/l$c;->c:[S

    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_1
    new-instance p1, Lib/b;

    .line 95
    .line 96
    const-string v0, "invalid array conformance"

    .line 97
    .line 98
    invoke-direct {p1, v0}, Lib/b;-><init>(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    throw p1

    .line 102
    :cond_2
    :goto_0
    invoke-virtual {p1, v2}, Lib/a;->i(I)Lib/a;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    const/4 v0, 0x0

    .line 107
    :goto_1
    if-ge v0, v1, :cond_3

    .line 108
    .line 109
    iget-object v2, p0, Lhb/t$o;->b:Lgb/l$c;

    .line 110
    .line 111
    iget-object v2, v2, Lgb/l$c;->c:[S

    .line 112
    .line 113
    invoke-virtual {p1}, Lib/a;->f()I

    .line 114
    .line 115
    .line 116
    move-result v3

    .line 117
    int-to-short v3, v3

    .line 118
    aput-short v3, v2, v0

    .line 119
    .line 120
    add-int/lit8 v0, v0, 0x1

    .line 121
    .line 122
    goto :goto_1

    .line 123
    :cond_3
    return-void
.end method

.method public m(Lib/a;)V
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
    iget-short v0, p0, Lhb/t$o;->a:S

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Lib/a;->m(I)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lhb/t$o;->b:Lgb/l$c;

    .line 11
    .line 12
    iget-short v0, v0, Lgb/l$c;->a:S

    .line 13
    .line 14
    invoke-virtual {p1, v0}, Lib/a;->m(I)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lhb/t$o;->b:Lgb/l$c;

    .line 18
    .line 19
    iget-short v0, v0, Lgb/l$c;->b:S

    .line 20
    .line 21
    invoke-virtual {p1, v0}, Lib/a;->m(I)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lhb/t$o;->b:Lgb/l$c;

    .line 25
    .line 26
    iget-object v0, v0, Lgb/l$c;->c:[S

    .line 27
    .line 28
    const/4 v1, 0x1

    .line 29
    invoke-virtual {p1, v0, v1}, Lib/a;->l(Ljava/lang/Object;I)V

    .line 30
    .line 31
    .line 32
    iget v0, p0, Lhb/t$o;->c:I

    .line 33
    .line 34
    invoke-virtual {p1, v0}, Lib/a;->k(I)V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Lhb/t$o;->b:Lgb/l$c;

    .line 38
    .line 39
    iget-object v1, v0, Lgb/l$c;->c:[S

    .line 40
    .line 41
    if-eqz v1, :cond_0

    .line 42
    .line 43
    iget-object p1, p1, Lib/a;->g:Lib/a;

    .line 44
    .line 45
    iget-short v1, v0, Lgb/l$c;->a:S

    .line 46
    .line 47
    div-int/lit8 v1, v1, 0x2

    .line 48
    .line 49
    iget-short v0, v0, Lgb/l$c;->b:S

    .line 50
    .line 51
    div-int/lit8 v0, v0, 0x2

    .line 52
    .line 53
    invoke-virtual {p1, v0}, Lib/a;->k(I)V

    .line 54
    .line 55
    .line 56
    const/4 v0, 0x0

    .line 57
    invoke-virtual {p1, v0}, Lib/a;->k(I)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1, v1}, Lib/a;->k(I)V

    .line 61
    .line 62
    .line 63
    iget v2, p1, Lib/a;->e:I

    .line 64
    .line 65
    mul-int/lit8 v3, v1, 0x2

    .line 66
    .line 67
    invoke-virtual {p1, v3}, Lib/a;->a(I)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1, v2}, Lib/a;->i(I)Lib/a;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    :goto_0
    if-ge v0, v1, :cond_0

    .line 75
    .line 76
    iget-object v2, p0, Lhb/t$o;->b:Lgb/l$c;

    .line 77
    .line 78
    iget-object v2, v2, Lgb/l$c;->c:[S

    .line 79
    .line 80
    aget-short v2, v2, v0

    .line 81
    .line 82
    invoke-virtual {p1, v2}, Lib/a;->m(I)V

    .line 83
    .line 84
    .line 85
    add-int/lit8 v0, v0, 0x1

    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_0
    return-void
.end method
