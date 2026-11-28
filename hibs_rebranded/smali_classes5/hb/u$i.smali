.class public Lhb/u$i;
.super Lib/e;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lhb/u;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "i"
.end annotation


# instance fields
.field public a:Ljava/lang/String;

.field public b:Ljava/lang/String;

.field public c:I

.field public d:I

.field public e:[Lhb/u$j;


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
    move-result v0

    .line 9
    invoke-virtual {p1}, Lib/a;->e()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-virtual {p1}, Lib/a;->e()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    iput v2, p0, Lhb/u$i;->c:I

    .line 18
    .line 19
    invoke-virtual {p1}, Lib/a;->e()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    iput v2, p0, Lhb/u$i;->d:I

    .line 24
    .line 25
    invoke-virtual {p1}, Lib/a;->e()I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    iget-object p1, p1, Lib/a;->g:Lib/a;

    .line 32
    .line 33
    invoke-virtual {p1}, Lib/a;->h()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    iput-object v0, p0, Lhb/u$i;->a:Ljava/lang/String;

    .line 38
    .line 39
    :cond_0
    if-eqz v1, :cond_1

    .line 40
    .line 41
    iget-object p1, p1, Lib/a;->g:Lib/a;

    .line 42
    .line 43
    invoke-virtual {p1}, Lib/a;->h()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Lhb/u$i;->b:Ljava/lang/String;

    .line 48
    .line 49
    :cond_1
    if-eqz v2, :cond_5

    .line 50
    .line 51
    iget-object p1, p1, Lib/a;->g:Lib/a;

    .line 52
    .line 53
    invoke-virtual {p1}, Lib/a;->e()I

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    iget v1, p1, Lib/a;->e:I

    .line 58
    .line 59
    mul-int/lit8 v2, v0, 0xc

    .line 60
    .line 61
    invoke-virtual {p1, v2}, Lib/a;->a(I)V

    .line 62
    .line 63
    .line 64
    iget-object v2, p0, Lhb/u$i;->e:[Lhb/u$j;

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
    new-array v2, v0, [Lhb/u$j;

    .line 76
    .line 77
    iput-object v2, p0, Lhb/u$i;->e:[Lhb/u$j;

    .line 78
    .line 79
    goto :goto_0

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
    :goto_0
    invoke-virtual {p1, v1}, Lib/a;->i(I)Lib/a;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    const/4 v1, 0x0

    .line 93
    :goto_1
    if-ge v1, v0, :cond_5

    .line 94
    .line 95
    iget-object v2, p0, Lhb/u$i;->e:[Lhb/u$j;

    .line 96
    .line 97
    aget-object v3, v2, v1

    .line 98
    .line 99
    if-nez v3, :cond_4

    .line 100
    .line 101
    new-instance v3, Lhb/u$j;

    .line 102
    .line 103
    invoke-direct {v3}, Lhb/u$j;-><init>()V

    .line 104
    .line 105
    .line 106
    aput-object v3, v2, v1

    .line 107
    .line 108
    :cond_4
    iget-object v2, p0, Lhb/u$i;->e:[Lhb/u$j;

    .line 109
    .line 110
    aget-object v2, v2, v1

    .line 111
    .line 112
    invoke-virtual {v2, p1}, Lhb/u$j;->k(Lib/a;)V

    .line 113
    .line 114
    .line 115
    add-int/lit8 v1, v1, 0x1

    .line 116
    .line 117
    goto :goto_1

    .line 118
    :cond_5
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
    iget-object v0, p0, Lhb/u$i;->a:Ljava/lang/String;

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-virtual {p1, v0, v1}, Lib/a;->l(Ljava/lang/Object;I)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lhb/u$i;->b:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {p1, v0, v1}, Lib/a;->l(Ljava/lang/Object;I)V

    .line 14
    .line 15
    .line 16
    iget v0, p0, Lhb/u$i;->c:I

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Lib/a;->k(I)V

    .line 19
    .line 20
    .line 21
    iget v0, p0, Lhb/u$i;->d:I

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Lib/a;->k(I)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lhb/u$i;->e:[Lhb/u$j;

    .line 27
    .line 28
    invoke-virtual {p1, v0, v1}, Lib/a;->l(Ljava/lang/Object;I)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lhb/u$i;->a:Ljava/lang/String;

    .line 32
    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    iget-object p1, p1, Lib/a;->g:Lib/a;

    .line 36
    .line 37
    invoke-virtual {p1, v0}, Lib/a;->o(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    :cond_0
    iget-object v0, p0, Lhb/u$i;->b:Ljava/lang/String;

    .line 41
    .line 42
    if-eqz v0, :cond_1

    .line 43
    .line 44
    iget-object p1, p1, Lib/a;->g:Lib/a;

    .line 45
    .line 46
    invoke-virtual {p1, v0}, Lib/a;->o(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    :cond_1
    iget-object v0, p0, Lhb/u$i;->e:[Lhb/u$j;

    .line 50
    .line 51
    if-eqz v0, :cond_2

    .line 52
    .line 53
    iget-object p1, p1, Lib/a;->g:Lib/a;

    .line 54
    .line 55
    iget v0, p0, Lhb/u$i;->d:I

    .line 56
    .line 57
    invoke-virtual {p1, v0}, Lib/a;->k(I)V

    .line 58
    .line 59
    .line 60
    iget v1, p1, Lib/a;->e:I

    .line 61
    .line 62
    mul-int/lit8 v2, v0, 0xc

    .line 63
    .line 64
    invoke-virtual {p1, v2}, Lib/a;->a(I)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p1, v1}, Lib/a;->i(I)Lib/a;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    const/4 v1, 0x0

    .line 72
    :goto_0
    if-ge v1, v0, :cond_2

    .line 73
    .line 74
    iget-object v2, p0, Lhb/u$i;->e:[Lhb/u$j;

    .line 75
    .line 76
    aget-object v2, v2, v1

    .line 77
    .line 78
    invoke-virtual {v2, p1}, Lhb/u$j;->m(Lib/a;)V

    .line 79
    .line 80
    .line 81
    add-int/lit8 v1, v1, 0x1

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_2
    return-void
.end method
