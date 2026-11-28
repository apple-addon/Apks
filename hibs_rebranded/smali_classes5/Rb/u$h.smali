.class public LRb/u$h;
.super LSb/e;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LRb/u;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "h"
.end annotation


# instance fields
.field public j:Ljava/lang/String;

.field public k:I

.field public l:Ljava/lang/String;

.field public m:I

.field public n:I

.field public o:I

.field public p:Ljava/lang/String;

.field public q:Ljava/lang/String;

.field public r:I

.field public s:[B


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
    move-result v0

    .line 9
    invoke-virtual {p1}, LSb/a;->e()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    iput v1, p0, LRb/u$h;->k:I

    .line 14
    .line 15
    invoke-virtual {p1}, LSb/a;->e()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    invoke-virtual {p1}, LSb/a;->e()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    iput v2, p0, LRb/u$h;->m:I

    .line 24
    .line 25
    invoke-virtual {p1}, LSb/a;->e()I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    iput v2, p0, LRb/u$h;->n:I

    .line 30
    .line 31
    invoke-virtual {p1}, LSb/a;->e()I

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    iput v2, p0, LRb/u$h;->o:I

    .line 36
    .line 37
    invoke-virtual {p1}, LSb/a;->e()I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    invoke-virtual {p1}, LSb/a;->e()I

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    invoke-virtual {p1}, LSb/a;->e()I

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    iput v4, p0, LRb/u$h;->r:I

    .line 50
    .line 51
    invoke-virtual {p1}, LSb/a;->e()I

    .line 52
    .line 53
    .line 54
    move-result v4

    .line 55
    if-eqz v0, :cond_0

    .line 56
    .line 57
    iget-object p1, p1, LSb/a;->g:LSb/a;

    .line 58
    .line 59
    invoke-virtual {p1}, LSb/a;->h()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    iput-object v0, p0, LRb/u$h;->j:Ljava/lang/String;

    .line 64
    .line 65
    :cond_0
    if-eqz v1, :cond_1

    .line 66
    .line 67
    iget-object p1, p1, LSb/a;->g:LSb/a;

    .line 68
    .line 69
    invoke-virtual {p1}, LSb/a;->h()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    iput-object v0, p0, LRb/u$h;->l:Ljava/lang/String;

    .line 74
    .line 75
    :cond_1
    if-eqz v2, :cond_2

    .line 76
    .line 77
    iget-object p1, p1, LSb/a;->g:LSb/a;

    .line 78
    .line 79
    invoke-virtual {p1}, LSb/a;->h()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    iput-object v0, p0, LRb/u$h;->p:Ljava/lang/String;

    .line 84
    .line 85
    :cond_2
    if-eqz v3, :cond_3

    .line 86
    .line 87
    iget-object p1, p1, LSb/a;->g:LSb/a;

    .line 88
    .line 89
    invoke-virtual {p1}, LSb/a;->h()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    iput-object v0, p0, LRb/u$h;->q:Ljava/lang/String;

    .line 94
    .line 95
    :cond_3
    if-eqz v4, :cond_6

    .line 96
    .line 97
    iget-object p1, p1, LSb/a;->g:LSb/a;

    .line 98
    .line 99
    invoke-virtual {p1}, LSb/a;->e()I

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    iget v1, p1, LSb/a;->e:I

    .line 104
    .line 105
    invoke-virtual {p1, v0}, LSb/a;->a(I)V

    .line 106
    .line 107
    .line 108
    iget-object v2, p0, LRb/u$h;->s:[B

    .line 109
    .line 110
    if-nez v2, :cond_5

    .line 111
    .line 112
    if-ltz v0, :cond_4

    .line 113
    .line 114
    const v2, 0xffff

    .line 115
    .line 116
    .line 117
    if-gt v0, v2, :cond_4

    .line 118
    .line 119
    new-array v2, v0, [B

    .line 120
    .line 121
    iput-object v2, p0, LRb/u$h;->s:[B

    .line 122
    .line 123
    goto :goto_0

    .line 124
    :cond_4
    new-instance p1, LSb/b;

    .line 125
    .line 126
    const-string v0, "invalid array conformance"

    .line 127
    .line 128
    invoke-direct {p1, v0}, LSb/b;-><init>(Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    throw p1

    .line 132
    :cond_5
    :goto_0
    invoke-virtual {p1, v1}, LSb/a;->i(I)LSb/a;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    const/4 v1, 0x0

    .line 137
    :goto_1
    if-ge v1, v0, :cond_6

    .line 138
    .line 139
    iget-object v2, p0, LRb/u$h;->s:[B

    .line 140
    .line 141
    invoke-virtual {p1}, LSb/a;->g()I

    .line 142
    .line 143
    .line 144
    move-result v3

    .line 145
    int-to-byte v3, v3

    .line 146
    aput-byte v3, v2, v1

    .line 147
    .line 148
    add-int/lit8 v1, v1, 0x1

    .line 149
    .line 150
    goto :goto_1

    .line 151
    :cond_6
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
    iget-object v0, p0, LRb/u$h;->j:Ljava/lang/String;

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-virtual {p1, v0, v1}, LSb/a;->l(Ljava/lang/Object;I)V

    .line 9
    .line 10
    .line 11
    iget v0, p0, LRb/u$h;->k:I

    .line 12
    .line 13
    invoke-virtual {p1, v0}, LSb/a;->k(I)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, LRb/u$h;->l:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {p1, v0, v1}, LSb/a;->l(Ljava/lang/Object;I)V

    .line 19
    .line 20
    .line 21
    iget v0, p0, LRb/u$h;->m:I

    .line 22
    .line 23
    invoke-virtual {p1, v0}, LSb/a;->k(I)V

    .line 24
    .line 25
    .line 26
    iget v0, p0, LRb/u$h;->n:I

    .line 27
    .line 28
    invoke-virtual {p1, v0}, LSb/a;->k(I)V

    .line 29
    .line 30
    .line 31
    iget v0, p0, LRb/u$h;->o:I

    .line 32
    .line 33
    invoke-virtual {p1, v0}, LSb/a;->k(I)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, LRb/u$h;->p:Ljava/lang/String;

    .line 37
    .line 38
    invoke-virtual {p1, v0, v1}, LSb/a;->l(Ljava/lang/Object;I)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, LRb/u$h;->q:Ljava/lang/String;

    .line 42
    .line 43
    invoke-virtual {p1, v0, v1}, LSb/a;->l(Ljava/lang/Object;I)V

    .line 44
    .line 45
    .line 46
    iget v0, p0, LRb/u$h;->r:I

    .line 47
    .line 48
    invoke-virtual {p1, v0}, LSb/a;->k(I)V

    .line 49
    .line 50
    .line 51
    iget-object v0, p0, LRb/u$h;->s:[B

    .line 52
    .line 53
    invoke-virtual {p1, v0, v1}, LSb/a;->l(Ljava/lang/Object;I)V

    .line 54
    .line 55
    .line 56
    iget-object v0, p0, LRb/u$h;->j:Ljava/lang/String;

    .line 57
    .line 58
    if-eqz v0, :cond_0

    .line 59
    .line 60
    iget-object p1, p1, LSb/a;->g:LSb/a;

    .line 61
    .line 62
    invoke-virtual {p1, v0}, LSb/a;->o(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    :cond_0
    iget-object v0, p0, LRb/u$h;->l:Ljava/lang/String;

    .line 66
    .line 67
    if-eqz v0, :cond_1

    .line 68
    .line 69
    iget-object p1, p1, LSb/a;->g:LSb/a;

    .line 70
    .line 71
    invoke-virtual {p1, v0}, LSb/a;->o(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    :cond_1
    iget-object v0, p0, LRb/u$h;->p:Ljava/lang/String;

    .line 75
    .line 76
    if-eqz v0, :cond_2

    .line 77
    .line 78
    iget-object p1, p1, LSb/a;->g:LSb/a;

    .line 79
    .line 80
    invoke-virtual {p1, v0}, LSb/a;->o(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    :cond_2
    iget-object v0, p0, LRb/u$h;->q:Ljava/lang/String;

    .line 84
    .line 85
    if-eqz v0, :cond_3

    .line 86
    .line 87
    iget-object p1, p1, LSb/a;->g:LSb/a;

    .line 88
    .line 89
    invoke-virtual {p1, v0}, LSb/a;->o(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    :cond_3
    iget-object v0, p0, LRb/u$h;->s:[B

    .line 93
    .line 94
    if-eqz v0, :cond_4

    .line 95
    .line 96
    iget-object p1, p1, LSb/a;->g:LSb/a;

    .line 97
    .line 98
    iget v0, p0, LRb/u$h;->r:I

    .line 99
    .line 100
    invoke-virtual {p1, v0}, LSb/a;->k(I)V

    .line 101
    .line 102
    .line 103
    iget v1, p1, LSb/a;->e:I

    .line 104
    .line 105
    invoke-virtual {p1, v0}, LSb/a;->a(I)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {p1, v1}, LSb/a;->i(I)LSb/a;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    const/4 v1, 0x0

    .line 113
    :goto_0
    if-ge v1, v0, :cond_4

    .line 114
    .line 115
    iget-object v2, p0, LRb/u$h;->s:[B

    .line 116
    .line 117
    aget-byte v2, v2, v1

    .line 118
    .line 119
    invoke-virtual {p1, v2}, LSb/a;->n(I)V

    .line 120
    .line 121
    .line 122
    add-int/lit8 v1, v1, 0x1

    .line 123
    .line 124
    goto :goto_0

    .line 125
    :cond_4
    return-void
.end method
