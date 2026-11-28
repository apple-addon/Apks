.class public Lhb/t$c;
.super Lib/e;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lhb/t;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation


# instance fields
.field public a:Lgb/l$c;

.field public b:Lgb/l$b;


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
    invoke-virtual {p1, v0}, Lib/a;->b(I)I

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lhb/t$c;->a:Lgb/l$c;

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    new-instance v0, Lgb/l$c;

    .line 13
    .line 14
    invoke-direct {v0}, Lgb/l$c;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lhb/t$c;->a:Lgb/l$c;

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lhb/t$c;->a:Lgb/l$c;

    .line 20
    .line 21
    invoke-virtual {p1}, Lib/a;->f()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    int-to-short v1, v1

    .line 26
    iput-short v1, v0, Lgb/l$c;->a:S

    .line 27
    .line 28
    iget-object v0, p0, Lhb/t$c;->a:Lgb/l$c;

    .line 29
    .line 30
    invoke-virtual {p1}, Lib/a;->f()I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    int-to-short v1, v1

    .line 35
    iput-short v1, v0, Lgb/l$c;->b:S

    .line 36
    .line 37
    invoke-virtual {p1}, Lib/a;->e()I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    invoke-virtual {p1}, Lib/a;->e()I

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    if-eqz v0, :cond_3

    .line 46
    .line 47
    iget-object p1, p1, Lib/a;->g:Lib/a;

    .line 48
    .line 49
    invoke-virtual {p1}, Lib/a;->e()I

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    invoke-virtual {p1}, Lib/a;->e()I

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1}, Lib/a;->e()I

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    iget v3, p1, Lib/a;->e:I

    .line 61
    .line 62
    mul-int/lit8 v4, v2, 0x2

    .line 63
    .line 64
    invoke-virtual {p1, v4}, Lib/a;->a(I)V

    .line 65
    .line 66
    .line 67
    iget-object v4, p0, Lhb/t$c;->a:Lgb/l$c;

    .line 68
    .line 69
    iget-object v5, v4, Lgb/l$c;->c:[S

    .line 70
    .line 71
    if-nez v5, :cond_2

    .line 72
    .line 73
    if-ltz v0, :cond_1

    .line 74
    .line 75
    const v5, 0xffff

    .line 76
    .line 77
    .line 78
    if-gt v0, v5, :cond_1

    .line 79
    .line 80
    new-array v0, v0, [S

    .line 81
    .line 82
    iput-object v0, v4, Lgb/l$c;->c:[S

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_1
    new-instance p1, Lib/b;

    .line 86
    .line 87
    const-string v0, "invalid array conformance"

    .line 88
    .line 89
    invoke-direct {p1, v0}, Lib/b;-><init>(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    throw p1

    .line 93
    :cond_2
    :goto_0
    invoke-virtual {p1, v3}, Lib/a;->i(I)Lib/a;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    const/4 v0, 0x0

    .line 98
    :goto_1
    if-ge v0, v2, :cond_3

    .line 99
    .line 100
    iget-object v3, p0, Lhb/t$c;->a:Lgb/l$c;

    .line 101
    .line 102
    iget-object v3, v3, Lgb/l$c;->c:[S

    .line 103
    .line 104
    invoke-virtual {p1}, Lib/a;->f()I

    .line 105
    .line 106
    .line 107
    move-result v4

    .line 108
    int-to-short v4, v4

    .line 109
    aput-short v4, v3, v0

    .line 110
    .line 111
    add-int/lit8 v0, v0, 0x1

    .line 112
    .line 113
    goto :goto_1

    .line 114
    :cond_3
    if-eqz v1, :cond_5

    .line 115
    .line 116
    iget-object v0, p0, Lhb/t$c;->b:Lgb/l$b;

    .line 117
    .line 118
    if-nez v0, :cond_4

    .line 119
    .line 120
    new-instance v0, Lgb/l$b;

    .line 121
    .line 122
    invoke-direct {v0}, Lgb/l$b;-><init>()V

    .line 123
    .line 124
    .line 125
    iput-object v0, p0, Lhb/t$c;->b:Lgb/l$b;

    .line 126
    .line 127
    :cond_4
    iget-object p1, p1, Lib/a;->g:Lib/a;

    .line 128
    .line 129
    iget-object v0, p0, Lhb/t$c;->b:Lgb/l$b;

    .line 130
    .line 131
    invoke-virtual {v0, p1}, Lgb/l$b;->k(Lib/a;)V

    .line 132
    .line 133
    .line 134
    :cond_5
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
    iget-object v0, p0, Lhb/t$c;->a:Lgb/l$c;

    .line 6
    .line 7
    iget-short v0, v0, Lgb/l$c;->a:S

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Lib/a;->m(I)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lhb/t$c;->a:Lgb/l$c;

    .line 13
    .line 14
    iget-short v0, v0, Lgb/l$c;->b:S

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Lib/a;->m(I)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lhb/t$c;->a:Lgb/l$c;

    .line 20
    .line 21
    iget-object v0, v0, Lgb/l$c;->c:[S

    .line 22
    .line 23
    const/4 v1, 0x1

    .line 24
    invoke-virtual {p1, v0, v1}, Lib/a;->l(Ljava/lang/Object;I)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lhb/t$c;->b:Lgb/l$b;

    .line 28
    .line 29
    invoke-virtual {p1, v0, v1}, Lib/a;->l(Ljava/lang/Object;I)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lhb/t$c;->a:Lgb/l$c;

    .line 33
    .line 34
    iget-object v1, v0, Lgb/l$c;->c:[S

    .line 35
    .line 36
    if-eqz v1, :cond_0

    .line 37
    .line 38
    iget-object p1, p1, Lib/a;->g:Lib/a;

    .line 39
    .line 40
    iget-short v1, v0, Lgb/l$c;->a:S

    .line 41
    .line 42
    div-int/lit8 v1, v1, 0x2

    .line 43
    .line 44
    iget-short v0, v0, Lgb/l$c;->b:S

    .line 45
    .line 46
    div-int/lit8 v0, v0, 0x2

    .line 47
    .line 48
    invoke-virtual {p1, v0}, Lib/a;->k(I)V

    .line 49
    .line 50
    .line 51
    const/4 v0, 0x0

    .line 52
    invoke-virtual {p1, v0}, Lib/a;->k(I)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1, v1}, Lib/a;->k(I)V

    .line 56
    .line 57
    .line 58
    iget v2, p1, Lib/a;->e:I

    .line 59
    .line 60
    mul-int/lit8 v3, v1, 0x2

    .line 61
    .line 62
    invoke-virtual {p1, v3}, Lib/a;->a(I)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p1, v2}, Lib/a;->i(I)Lib/a;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    :goto_0
    if-ge v0, v1, :cond_0

    .line 70
    .line 71
    iget-object v2, p0, Lhb/t$c;->a:Lgb/l$c;

    .line 72
    .line 73
    iget-object v2, v2, Lgb/l$c;->c:[S

    .line 74
    .line 75
    aget-short v2, v2, v0

    .line 76
    .line 77
    invoke-virtual {p1, v2}, Lib/a;->m(I)V

    .line 78
    .line 79
    .line 80
    add-int/lit8 v0, v0, 0x1

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_0
    iget-object v0, p0, Lhb/t$c;->b:Lgb/l$b;

    .line 84
    .line 85
    if-eqz v0, :cond_1

    .line 86
    .line 87
    iget-object p1, p1, Lib/a;->g:Lib/a;

    .line 88
    .line 89
    invoke-virtual {v0, p1}, Lgb/l$b;->m(Lib/a;)V

    .line 90
    .line 91
    .line 92
    :cond_1
    return-void
.end method
