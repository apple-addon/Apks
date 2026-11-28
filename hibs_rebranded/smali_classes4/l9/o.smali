.class public Ll9/o;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Ljavax/mail/Flags;

.field public b:Ljavax/mail/Flags;

.field public c:I

.field public d:I

.field public e:I

.field public f:J

.field public g:J

.field public h:I


# direct methods
.method public constructor <init>([Lj9/m;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/j;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Ll9/o;->a:Ljavax/mail/Flags;

    .line 6
    .line 7
    iput-object v0, p0, Ll9/o;->b:Ljavax/mail/Flags;

    .line 8
    .line 9
    const/4 v1, -0x1

    .line 10
    iput v1, p0, Ll9/o;->c:I

    .line 11
    .line 12
    iput v1, p0, Ll9/o;->d:I

    .line 13
    .line 14
    iput v1, p0, Ll9/o;->e:I

    .line 15
    .line 16
    const-wide/16 v1, -0x1

    .line 17
    .line 18
    iput-wide v1, p0, Ll9/o;->f:J

    .line 19
    .line 20
    iput-wide v1, p0, Ll9/o;->g:J

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    :goto_0
    array-length v2, p1

    .line 24
    if-lt v1, v2, :cond_2

    .line 25
    .line 26
    iget-object p1, p0, Ll9/o;->b:Ljavax/mail/Flags;

    .line 27
    .line 28
    if-nez p1, :cond_1

    .line 29
    .line 30
    iget-object p1, p0, Ll9/o;->a:Ljavax/mail/Flags;

    .line 31
    .line 32
    if-eqz p1, :cond_0

    .line 33
    .line 34
    new-instance v0, Ljavax/mail/Flags;

    .line 35
    .line 36
    invoke-direct {v0, p1}, Ljavax/mail/Flags;-><init>(Ljavax/mail/Flags;)V

    .line 37
    .line 38
    .line 39
    iput-object v0, p0, Ll9/o;->b:Ljavax/mail/Flags;

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_0
    new-instance p1, Ljavax/mail/Flags;

    .line 43
    .line 44
    invoke-direct {p1}, Ljavax/mail/Flags;-><init>()V

    .line 45
    .line 46
    .line 47
    iput-object p1, p0, Ll9/o;->b:Ljavax/mail/Flags;

    .line 48
    .line 49
    :cond_1
    :goto_1
    return-void

    .line 50
    :cond_2
    aget-object v2, p1, v1

    .line 51
    .line 52
    if-eqz v2, :cond_c

    .line 53
    .line 54
    instance-of v3, v2, Ll9/j;

    .line 55
    .line 56
    if-nez v3, :cond_3

    .line 57
    .line 58
    goto/16 :goto_3

    .line 59
    .line 60
    :cond_3
    check-cast v2, Ll9/j;

    .line 61
    .line 62
    const-string v3, "EXISTS"

    .line 63
    .line 64
    invoke-virtual {v2, v3}, Ll9/j;->G(Ljava/lang/String;)Z

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    if-eqz v3, :cond_4

    .line 69
    .line 70
    invoke-virtual {v2}, Ll9/j;->F()I

    .line 71
    .line 72
    .line 73
    move-result v2

    .line 74
    iput v2, p0, Ll9/o;->c:I

    .line 75
    .line 76
    aput-object v0, p1, v1

    .line 77
    .line 78
    goto/16 :goto_3

    .line 79
    .line 80
    :cond_4
    const-string v3, "RECENT"

    .line 81
    .line 82
    invoke-virtual {v2, v3}, Ll9/j;->G(Ljava/lang/String;)Z

    .line 83
    .line 84
    .line 85
    move-result v3

    .line 86
    if-eqz v3, :cond_5

    .line 87
    .line 88
    invoke-virtual {v2}, Ll9/j;->F()I

    .line 89
    .line 90
    .line 91
    move-result v2

    .line 92
    iput v2, p0, Ll9/o;->d:I

    .line 93
    .line 94
    aput-object v0, p1, v1

    .line 95
    .line 96
    goto/16 :goto_3

    .line 97
    .line 98
    :cond_5
    const-string v3, "FLAGS"

    .line 99
    .line 100
    invoke-virtual {v2, v3}, Ll9/j;->G(Ljava/lang/String;)Z

    .line 101
    .line 102
    .line 103
    move-result v3

    .line 104
    if-eqz v3, :cond_6

    .line 105
    .line 106
    new-instance v3, Ll9/f;

    .line 107
    .line 108
    invoke-direct {v3, v2}, Ll9/f;-><init>(Ll9/j;)V

    .line 109
    .line 110
    .line 111
    iput-object v3, p0, Ll9/o;->a:Ljavax/mail/Flags;

    .line 112
    .line 113
    aput-object v0, p1, v1

    .line 114
    .line 115
    goto :goto_3

    .line 116
    :cond_6
    invoke-virtual {v2}, Lj9/m;->l()Z

    .line 117
    .line 118
    .line 119
    move-result v3

    .line 120
    if-eqz v3, :cond_c

    .line 121
    .line 122
    invoke-virtual {v2}, Lj9/m;->i()Z

    .line 123
    .line 124
    .line 125
    move-result v3

    .line 126
    if-eqz v3, :cond_c

    .line 127
    .line 128
    invoke-virtual {v2}, Lj9/m;->C()V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v2}, Lj9/m;->s()B

    .line 132
    .line 133
    .line 134
    move-result v3

    .line 135
    const/16 v4, 0x5b

    .line 136
    .line 137
    if-eq v3, v4, :cond_7

    .line 138
    .line 139
    invoke-virtual {v2}, Lj9/m;->A()V

    .line 140
    .line 141
    .line 142
    goto :goto_3

    .line 143
    :cond_7
    invoke-virtual {v2}, Lj9/m;->p()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v3

    .line 147
    const-string v4, "UNSEEN"

    .line 148
    .line 149
    invoke-virtual {v3, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 150
    .line 151
    .line 152
    move-result v4

    .line 153
    if-eqz v4, :cond_8

    .line 154
    .line 155
    invoke-virtual {v2}, Lj9/m;->w()I

    .line 156
    .line 157
    .line 158
    move-result v2

    .line 159
    iput v2, p0, Ll9/o;->e:I

    .line 160
    .line 161
    goto :goto_2

    .line 162
    :cond_8
    const-string v4, "UIDVALIDITY"

    .line 163
    .line 164
    invoke-virtual {v3, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 165
    .line 166
    .line 167
    move-result v4

    .line 168
    if-eqz v4, :cond_9

    .line 169
    .line 170
    invoke-virtual {v2}, Lj9/m;->v()J

    .line 171
    .line 172
    .line 173
    move-result-wide v2

    .line 174
    iput-wide v2, p0, Ll9/o;->f:J

    .line 175
    .line 176
    goto :goto_2

    .line 177
    :cond_9
    const-string v4, "PERMANENTFLAGS"

    .line 178
    .line 179
    invoke-virtual {v3, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 180
    .line 181
    .line 182
    move-result v4

    .line 183
    if-eqz v4, :cond_a

    .line 184
    .line 185
    new-instance v3, Ll9/f;

    .line 186
    .line 187
    invoke-direct {v3, v2}, Ll9/f;-><init>(Ll9/j;)V

    .line 188
    .line 189
    .line 190
    iput-object v3, p0, Ll9/o;->b:Ljavax/mail/Flags;

    .line 191
    .line 192
    goto :goto_2

    .line 193
    :cond_a
    const-string v4, "UIDNEXT"

    .line 194
    .line 195
    invoke-virtual {v3, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 196
    .line 197
    .line 198
    move-result v3

    .line 199
    if-eqz v3, :cond_b

    .line 200
    .line 201
    invoke-virtual {v2}, Lj9/m;->v()J

    .line 202
    .line 203
    .line 204
    move-result-wide v2

    .line 205
    iput-wide v2, p0, Ll9/o;->g:J

    .line 206
    .line 207
    :goto_2
    aput-object v0, p1, v1

    .line 208
    .line 209
    goto :goto_3

    .line 210
    :cond_b
    invoke-virtual {v2}, Lj9/m;->A()V

    .line 211
    .line 212
    .line 213
    :cond_c
    :goto_3
    add-int/lit8 v1, v1, 0x1

    .line 214
    .line 215
    goto/16 :goto_0
.end method
