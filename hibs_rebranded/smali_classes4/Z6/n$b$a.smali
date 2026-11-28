.class public LZ6/n$b$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ6/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LZ6/n$b;->onSuccess()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:[B

.field public final synthetic c:I

.field public final synthetic d:I

.field public final synthetic e:[B

.field public final synthetic f:I

.field public final synthetic g:LZ6/d;

.field public final synthetic h:LZ6/n$b;


# direct methods
.method public constructor <init>(LZ6/n$b;Z[BII[BILZ6/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LZ6/n$b$a;->h:LZ6/n$b;

    .line 2
    .line 3
    iput-boolean p2, p0, LZ6/n$b$a;->a:Z

    .line 4
    .line 5
    iput-object p3, p0, LZ6/n$b$a;->b:[B

    .line 6
    .line 7
    iput p4, p0, LZ6/n$b$a;->c:I

    .line 8
    .line 9
    iput p5, p0, LZ6/n$b$a;->d:I

    .line 10
    .line 11
    iput-object p6, p0, LZ6/n$b$a;->e:[B

    .line 12
    .line 13
    iput p7, p0, LZ6/n$b$a;->f:I

    .line 14
    .line 15
    iput-object p8, p0, LZ6/n$b$a;->g:LZ6/d;

    .line 16
    .line 17
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 18
    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public onFailed(Ljava/lang/String;)V
    .locals 8

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "sendCommand read failed (attempt "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget v1, p0, LZ6/n$b$a;->c:I

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, "): "

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    const-string v1, "UsbHidDeviceManager"

    .line 29
    .line 30
    invoke-static {v1, v0}, Lcom/hiby/music/sdk/util/LogPlus;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    iget v0, p0, LZ6/n$b$a;->c:I

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    if-ge v0, v2, :cond_0

    .line 37
    .line 38
    const-string p1, "sendCommand retrying after read failure..."

    .line 39
    .line 40
    invoke-static {v1, p1}, Lcom/hiby/music/sdk/util/LogPlus;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    iget-object p1, p0, LZ6/n$b$a;->h:LZ6/n$b;

    .line 44
    .line 45
    iget-object v0, p1, LZ6/n$b;->h:LZ6/n;

    .line 46
    .line 47
    iget v1, p0, LZ6/n$b$a;->d:I

    .line 48
    .line 49
    iget-object v2, p0, LZ6/n$b$a;->b:[B

    .line 50
    .line 51
    iget-object v3, p0, LZ6/n$b$a;->e:[B

    .line 52
    .line 53
    iget-boolean v4, p0, LZ6/n$b$a;->a:Z

    .line 54
    .line 55
    iget p1, p0, LZ6/n$b$a;->c:I

    .line 56
    .line 57
    add-int/lit8 v5, p1, 0x1

    .line 58
    .line 59
    iget v6, p0, LZ6/n$b$a;->f:I

    .line 60
    .line 61
    iget-object v7, p0, LZ6/n$b$a;->g:LZ6/d;

    .line 62
    .line 63
    invoke-static/range {v0 .. v7}, LZ6/n;->k(LZ6/n;I[B[BZIILZ6/d;)V

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_0
    iget-object v0, p0, LZ6/n$b$a;->g:LZ6/d;

    .line 68
    .line 69
    if-eqz v0, :cond_1

    .line 70
    .line 71
    new-instance v1, Ljava/lang/StringBuilder;

    .line 72
    .line 73
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 74
    .line 75
    .line 76
    const-string v2, "Timeout after 3 retries: "

    .line 77
    .line 78
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    invoke-interface {v0, p1}, LZ6/d;->onFailed(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    :cond_1
    :goto_0
    return-void
.end method

.method public onSuccess([B)V
    .locals 8

    .line 1
    iget-boolean v0, p0, LZ6/n$b$a;->a:Z

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    iget-object v0, p0, LZ6/n$b$a;->h:LZ6/n$b;

    .line 6
    .line 7
    iget-object v0, v0, LZ6/n$b;->h:LZ6/n;

    .line 8
    .line 9
    invoke-virtual {v0}, LZ6/n;->P0()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_4

    .line 14
    .line 15
    iget-object v0, p0, LZ6/n$b$a;->h:LZ6/n$b;

    .line 16
    .line 17
    iget-object v0, v0, LZ6/n$b;->h:LZ6/n;

    .line 18
    .line 19
    iget-object v1, p0, LZ6/n$b$a;->b:[B

    .line 20
    .line 21
    invoke-static {v0, p1, v1}, LZ6/n;->l(LZ6/n;[B[B)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-eqz v0, :cond_4

    .line 26
    .line 27
    new-instance p1, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 30
    .line 31
    .line 32
    const-string v1, "sendCommand validation failed (attempt "

    .line 33
    .line 34
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    iget v1, p0, LZ6/n$b$a;->c:I

    .line 38
    .line 39
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    const-string v1, "): "

    .line 43
    .line 44
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    const-string v1, "UsbHidDeviceManager"

    .line 55
    .line 56
    invoke-static {v1, p1}, Lcom/hiby/music/sdk/util/LogPlus;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    const-string p1, "Checksum"

    .line 60
    .line 61
    invoke-virtual {v0, p1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    if-nez p1, :cond_1

    .line 66
    .line 67
    const-string p1, "length"

    .line 68
    .line 69
    invoke-virtual {v0, p1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 70
    .line 71
    .line 72
    move-result p1

    .line 73
    if-nez p1, :cond_1

    .line 74
    .line 75
    const-string p1, "reportId"

    .line 76
    .line 77
    invoke-virtual {v0, p1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 78
    .line 79
    .line 80
    move-result p1

    .line 81
    if-eqz p1, :cond_0

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_0
    iget-object p1, p0, LZ6/n$b$a;->g:LZ6/d;

    .line 85
    .line 86
    if-eqz p1, :cond_3

    .line 87
    .line 88
    new-instance v1, Ljava/lang/StringBuilder;

    .line 89
    .line 90
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 91
    .line 92
    .line 93
    const-string v2, "Response error: "

    .line 94
    .line 95
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    invoke-interface {p1, v0}, LZ6/d;->onFailed(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_1
    :goto_0
    iget p1, p0, LZ6/n$b$a;->c:I

    .line 110
    .line 111
    const/4 v2, 0x3

    .line 112
    if-ge p1, v2, :cond_2

    .line 113
    .line 114
    const-string p1, "sendCommand retrying after validation error..."

    .line 115
    .line 116
    invoke-static {v1, p1}, Lcom/hiby/music/sdk/util/LogPlus;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    iget-object p1, p0, LZ6/n$b$a;->h:LZ6/n$b;

    .line 120
    .line 121
    iget-object v0, p1, LZ6/n$b;->h:LZ6/n;

    .line 122
    .line 123
    iget v1, p0, LZ6/n$b$a;->d:I

    .line 124
    .line 125
    iget-object v2, p0, LZ6/n$b$a;->b:[B

    .line 126
    .line 127
    iget-object v3, p0, LZ6/n$b$a;->e:[B

    .line 128
    .line 129
    iget-boolean v4, p0, LZ6/n$b$a;->a:Z

    .line 130
    .line 131
    iget p1, p0, LZ6/n$b$a;->c:I

    .line 132
    .line 133
    add-int/lit8 v5, p1, 0x1

    .line 134
    .line 135
    iget v6, p0, LZ6/n$b$a;->f:I

    .line 136
    .line 137
    iget-object v7, p0, LZ6/n$b$a;->g:LZ6/d;

    .line 138
    .line 139
    invoke-static/range {v0 .. v7}, LZ6/n;->k(LZ6/n;I[B[BZIILZ6/d;)V

    .line 140
    .line 141
    .line 142
    goto :goto_1

    .line 143
    :cond_2
    iget-object p1, p0, LZ6/n$b$a;->g:LZ6/d;

    .line 144
    .line 145
    if-eqz p1, :cond_3

    .line 146
    .line 147
    new-instance v1, Ljava/lang/StringBuilder;

    .line 148
    .line 149
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 150
    .line 151
    .line 152
    const-string v2, "Response validation failed after 3 retries: "

    .line 153
    .line 154
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    invoke-interface {p1, v0}, LZ6/d;->onFailed(Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    :cond_3
    :goto_1
    return-void

    .line 168
    :cond_4
    iget-object v0, p0, LZ6/n$b$a;->g:LZ6/d;

    .line 169
    .line 170
    if-eqz v0, :cond_5

    .line 171
    .line 172
    invoke-static {p1}, LZ6/n;->m([B)[B

    .line 173
    .line 174
    .line 175
    move-result-object p1

    .line 176
    iget-object v0, p0, LZ6/n$b$a;->g:LZ6/d;

    .line 177
    .line 178
    invoke-interface {v0, p1}, LZ6/d;->onSuccess([B)V

    .line 179
    .line 180
    .line 181
    :cond_5
    return-void
.end method
