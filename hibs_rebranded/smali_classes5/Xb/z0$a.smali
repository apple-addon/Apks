.class public LXb/z0$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LXb/z0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# instance fields
.field public a:I

.field public b:I

.field public c:I

.field public d:I

.field public e:I

.field public f:I

.field public g:I

.field public h:I

.field public i:Ljava/lang/String;

.field public j:I

.field public k:Ljava/lang/String;

.field public l:Ljava/lang/String;

.field public final synthetic m:LXb/z0;


# direct methods
.method public constructor <init>(LXb/z0;)V
    .locals 0

    .line 1
    iput-object p1, p0, LXb/z0$a;->m:LXb/z0;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iput-object p1, p0, LXb/z0$a;->k:Ljava/lang/String;

    .line 8
    .line 9
    iput-object p1, p0, LXb/z0$a;->l:Ljava/lang/String;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public a([BII)I
    .locals 6

    .line 1
    invoke-static {p1, p2}, LXb/y;->g([BI)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iput v0, p0, LXb/z0$a;->a:I

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    const/4 v2, 0x3

    .line 9
    if-eq v0, v2, :cond_1

    .line 10
    .line 11
    if-ne v0, v1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance p1, Ljava/lang/RuntimeException;

    .line 15
    .line 16
    new-instance p2, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    const-string p3, "Version "

    .line 22
    .line 23
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    iget p3, p0, LXb/z0$a;->a:I

    .line 27
    .line 28
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string p3, " referral not supported. Please report this to jcifs at samba dot org."

    .line 32
    .line 33
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    throw p1

    .line 44
    :cond_1
    :goto_0
    add-int/lit8 v0, p2, 0x2

    .line 45
    .line 46
    invoke-static {p1, v0}, LXb/y;->g([BI)I

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    iput v0, p0, LXb/z0$a;->b:I

    .line 51
    .line 52
    add-int/lit8 v0, p2, 0x4

    .line 53
    .line 54
    invoke-static {p1, v0}, LXb/y;->g([BI)I

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    iput v0, p0, LXb/z0$a;->c:I

    .line 59
    .line 60
    add-int/lit8 v0, p2, 0x6

    .line 61
    .line 62
    invoke-static {p1, v0}, LXb/y;->g([BI)I

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    iput v0, p0, LXb/z0$a;->d:I

    .line 67
    .line 68
    add-int/lit8 v0, p2, 0x8

    .line 69
    .line 70
    iget v3, p0, LXb/z0$a;->a:I

    .line 71
    .line 72
    const/4 v4, 0x0

    .line 73
    const v5, 0x8000

    .line 74
    .line 75
    .line 76
    if-ne v3, v2, :cond_4

    .line 77
    .line 78
    invoke-static {p1, v0}, LXb/y;->g([BI)I

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    iput v0, p0, LXb/z0$a;->e:I

    .line 83
    .line 84
    add-int/lit8 v0, p2, 0xa

    .line 85
    .line 86
    invoke-static {p1, v0}, LXb/y;->g([BI)I

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    iput v0, p0, LXb/z0$a;->j:I

    .line 91
    .line 92
    add-int/lit8 v0, p2, 0xc

    .line 93
    .line 94
    invoke-static {p1, v0}, LXb/y;->g([BI)I

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    iput v0, p0, LXb/z0$a;->f:I

    .line 99
    .line 100
    add-int/lit8 v0, p2, 0xe

    .line 101
    .line 102
    invoke-static {p1, v0}, LXb/y;->g([BI)I

    .line 103
    .line 104
    .line 105
    move-result v0

    .line 106
    iput v0, p0, LXb/z0$a;->g:I

    .line 107
    .line 108
    add-int/lit8 v0, p2, 0x10

    .line 109
    .line 110
    invoke-static {p1, v0}, LXb/y;->g([BI)I

    .line 111
    .line 112
    .line 113
    move-result v0

    .line 114
    iput v0, p0, LXb/z0$a;->h:I

    .line 115
    .line 116
    iget-object v0, p0, LXb/z0$a;->m:LXb/z0;

    .line 117
    .line 118
    iget v2, p0, LXb/z0$a;->f:I

    .line 119
    .line 120
    add-int/2addr v2, p2

    .line 121
    iget v3, v0, LXb/y;->i:I

    .line 122
    .line 123
    and-int/2addr v3, v5

    .line 124
    if-eqz v3, :cond_2

    .line 125
    .line 126
    const/4 v3, 0x1

    .line 127
    goto :goto_1

    .line 128
    :cond_2
    const/4 v3, 0x0

    .line 129
    :goto_1
    invoke-virtual {v0, p1, v2, p3, v3}, LXb/y;->n([BIIZ)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    iput-object v0, p0, LXb/z0$a;->k:Ljava/lang/String;

    .line 134
    .line 135
    iget v0, p0, LXb/z0$a;->h:I

    .line 136
    .line 137
    if-lez v0, :cond_6

    .line 138
    .line 139
    iget-object v2, p0, LXb/z0$a;->m:LXb/z0;

    .line 140
    .line 141
    add-int/2addr p2, v0

    .line 142
    iget v0, v2, LXb/y;->i:I

    .line 143
    .line 144
    and-int/2addr v0, v5

    .line 145
    if-eqz v0, :cond_3

    .line 146
    .line 147
    goto :goto_2

    .line 148
    :cond_3
    const/4 v1, 0x0

    .line 149
    :goto_2
    invoke-virtual {v2, p1, p2, p3, v1}, LXb/y;->n([BIIZ)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    iput-object p1, p0, LXb/z0$a;->l:Ljava/lang/String;

    .line 154
    .line 155
    goto :goto_4

    .line 156
    :cond_4
    if-ne v3, v1, :cond_6

    .line 157
    .line 158
    iget-object p2, p0, LXb/z0$a;->m:LXb/z0;

    .line 159
    .line 160
    iget v2, p2, LXb/y;->i:I

    .line 161
    .line 162
    and-int/2addr v2, v5

    .line 163
    if-eqz v2, :cond_5

    .line 164
    .line 165
    goto :goto_3

    .line 166
    :cond_5
    const/4 v1, 0x0

    .line 167
    :goto_3
    invoke-virtual {p2, p1, v0, p3, v1}, LXb/y;->n([BIIZ)Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object p1

    .line 171
    iput-object p1, p0, LXb/z0$a;->l:Ljava/lang/String;

    .line 172
    .line 173
    :cond_6
    :goto_4
    iget p1, p0, LXb/z0$a;->b:I

    .line 174
    .line 175
    return p1
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/String;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "Referral[version="

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    iget v2, p0, LXb/z0$a;->a:I

    .line 14
    .line 15
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string v2, ",size="

    .line 19
    .line 20
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    iget v2, p0, LXb/z0$a;->b:I

    .line 24
    .line 25
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const-string v2, ",serverType="

    .line 29
    .line 30
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    iget v2, p0, LXb/z0$a;->c:I

    .line 34
    .line 35
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string v2, ",flags="

    .line 39
    .line 40
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    iget v2, p0, LXb/z0$a;->d:I

    .line 44
    .line 45
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    const-string v2, ",proximity="

    .line 49
    .line 50
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    iget v2, p0, LXb/z0$a;->e:I

    .line 54
    .line 55
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    const-string v2, ",ttl="

    .line 59
    .line 60
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    iget v2, p0, LXb/z0$a;->j:I

    .line 64
    .line 65
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    const-string v2, ",pathOffset="

    .line 69
    .line 70
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    iget v2, p0, LXb/z0$a;->f:I

    .line 74
    .line 75
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    const-string v2, ",altPathOffset="

    .line 79
    .line 80
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    iget v2, p0, LXb/z0$a;->g:I

    .line 84
    .line 85
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    const-string v2, ",nodeOffset="

    .line 89
    .line 90
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    iget v2, p0, LXb/z0$a;->h:I

    .line 94
    .line 95
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    const-string v2, ",path="

    .line 99
    .line 100
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    iget-object v2, p0, LXb/z0$a;->k:Ljava/lang/String;

    .line 104
    .line 105
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    const-string v2, ",altPath="

    .line 109
    .line 110
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    iget-object v2, p0, LXb/z0$a;->i:Ljava/lang/String;

    .line 114
    .line 115
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    const-string v2, ",node="

    .line 119
    .line 120
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    iget-object v2, p0, LXb/z0$a;->l:Ljava/lang/String;

    .line 124
    .line 125
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    const-string v2, "]"

    .line 129
    .line 130
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    return-object v0
.end method
