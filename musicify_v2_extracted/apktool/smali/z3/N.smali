.class public final Lz3/N;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final f:Ljava/lang/String;

.field public static final g:Ljava/lang/String;


# instance fields
.field public final a:I

.field public final b:Ljava/lang/String;

.field public final c:I

.field public final d:[Lz3/r;

.field public e:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget v0, LC3/d0;->a:I

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/16 v1, 0x24

    .line 5
    .line 6
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sput-object v0, Lz3/N;->f:Ljava/lang/String;

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sput-object v0, Lz3/N;->g:Ljava/lang/String;

    .line 18
    .line 19
    return-void
.end method

.method public varargs constructor <init>(Ljava/lang/String;[Lz3/r;)V
    .locals 6

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    array-length v0, p2

    .line 5
    const/4 v1, 0x1

    .line 6
    const/4 v2, 0x0

    .line 7
    if-lez v0, :cond_0

    .line 8
    .line 9
    move v0, v1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v0, v2

    .line 12
    :goto_0
    invoke-static {v0}, LF3/m;->n(Z)V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, Lz3/N;->b:Ljava/lang/String;

    .line 16
    .line 17
    iput-object p2, p0, Lz3/N;->d:[Lz3/r;

    .line 18
    .line 19
    array-length p1, p2

    .line 20
    iput p1, p0, Lz3/N;->a:I

    .line 21
    .line 22
    aget-object p1, p2, v2

    .line 23
    .line 24
    iget-object p1, p1, Lz3/r;->o:Ljava/lang/String;

    .line 25
    .line 26
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    aget-object p1, p2, v2

    .line 33
    .line 34
    iget-object p1, p1, Lz3/r;->n:Ljava/lang/String;

    .line 35
    .line 36
    invoke-static {p1}, Lz3/A;->h(Ljava/lang/String;)I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    invoke-static {p1}, Lz3/A;->h(Ljava/lang/String;)I

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    :goto_1
    iput p1, p0, Lz3/N;->c:I

    .line 46
    .line 47
    aget-object p0, p2, v2

    .line 48
    .line 49
    iget-object p0, p0, Lz3/r;->d:Ljava/lang/String;

    .line 50
    .line 51
    const-string p1, ""

    .line 52
    .line 53
    const-string v0, "und"

    .line 54
    .line 55
    if-eqz p0, :cond_2

    .line 56
    .line 57
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    if-eqz v3, :cond_3

    .line 62
    .line 63
    :cond_2
    move-object p0, p1

    .line 64
    :cond_3
    aget-object v3, p2, v2

    .line 65
    .line 66
    iget v3, v3, Lz3/r;->f:I

    .line 67
    .line 68
    or-int/lit16 v3, v3, 0x4000

    .line 69
    .line 70
    :goto_2
    array-length v4, p2

    .line 71
    if-ge v1, v4, :cond_8

    .line 72
    .line 73
    aget-object v4, p2, v1

    .line 74
    .line 75
    iget-object v4, v4, Lz3/r;->d:Ljava/lang/String;

    .line 76
    .line 77
    if-eqz v4, :cond_4

    .line 78
    .line 79
    invoke-virtual {v4, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v5

    .line 83
    if-eqz v5, :cond_5

    .line 84
    .line 85
    :cond_4
    move-object v4, p1

    .line 86
    :cond_5
    invoke-virtual {p0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v4

    .line 90
    if-nez v4, :cond_6

    .line 91
    .line 92
    aget-object p0, p2, v2

    .line 93
    .line 94
    iget-object p0, p0, Lz3/r;->d:Ljava/lang/String;

    .line 95
    .line 96
    aget-object p1, p2, v1

    .line 97
    .line 98
    iget-object p1, p1, Lz3/r;->d:Ljava/lang/String;

    .line 99
    .line 100
    const-string p2, "languages"

    .line 101
    .line 102
    invoke-static {p2, v1, p0, p1}, Lz3/N;->c(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    return-void

    .line 106
    :cond_6
    aget-object v4, p2, v1

    .line 107
    .line 108
    iget v4, v4, Lz3/r;->f:I

    .line 109
    .line 110
    or-int/lit16 v4, v4, 0x4000

    .line 111
    .line 112
    if-eq v3, v4, :cond_7

    .line 113
    .line 114
    aget-object p0, p2, v2

    .line 115
    .line 116
    iget p0, p0, Lz3/r;->f:I

    .line 117
    .line 118
    invoke-static {p0}, Ljava/lang/Integer;->toBinaryString(I)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    aget-object p1, p2, v1

    .line 123
    .line 124
    iget p1, p1, Lz3/r;->f:I

    .line 125
    .line 126
    invoke-static {p1}, Ljava/lang/Integer;->toBinaryString(I)Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    const-string p2, "role flags"

    .line 131
    .line 132
    invoke-static {p2, v1, p0, p1}, Lz3/N;->c(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    return-void

    .line 136
    :cond_7
    add-int/lit8 v1, v1, 0x1

    .line 137
    .line 138
    goto :goto_2

    .line 139
    :cond_8
    return-void
.end method

.method public static a(Landroid/os/Bundle;)Lz3/N;
    .locals 3

    .line 1
    sget-object v0, Lz3/N;->f:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/os/Bundle;->getParcelableArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, LUf/E;->b:LUf/E$b;

    .line 10
    .line 11
    sget-object v0, LUf/l0;->e:LUf/l0;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance v1, LT1/a;

    .line 15
    .line 16
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-static {v1, v0}, LC3/h;->a(LTf/e;Ljava/util/List;)LUf/l0;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    :goto_0
    sget-object v1, Lz3/N;->g:Ljava/lang/String;

    .line 24
    .line 25
    const-string v2, ""

    .line 26
    .line 27
    invoke-virtual {p0, v1, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    new-instance v1, Lz3/N;

    .line 32
    .line 33
    const/4 v2, 0x0

    .line 34
    new-array v2, v2, [Lz3/r;

    .line 35
    .line 36
    invoke-virtual {v0, v2}, LUf/C;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    check-cast v0, [Lz3/r;

    .line 41
    .line 42
    invoke-direct {v1, p0, v0}, Lz3/N;-><init>(Ljava/lang/String;[Lz3/r;)V

    .line 43
    .line 44
    .line 45
    return-object v1
.end method

.method public static c(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 2
    .line 3
    const-string v1, "Different "

    .line 4
    .line 5
    const-string v2, " combined in one TrackGroup: \'"

    .line 6
    .line 7
    const-string v3, "\' (track 0) and \'"

    .line 8
    .line 9
    invoke-static {v1, p0, v2, p2, v3}, LA6/m;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string p2, "\' (track "

    .line 17
    .line 18
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const-string p1, ")"

    .line 25
    .line 26
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string p0, ""

    .line 37
    .line 38
    invoke-static {p0, v0}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method


# virtual methods
.method public final b(Lz3/r;)I
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lz3/N;->d:[Lz3/r;

    .line 3
    .line 4
    array-length v2, v1

    .line 5
    if-ge v0, v2, :cond_1

    .line 6
    .line 7
    aget-object v1, v1, v0

    .line 8
    .line 9
    if-ne p1, v1, :cond_0

    .line 10
    .line 11
    return v0

    .line 12
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_1
    const/4 p0, -0x1

    .line 16
    return p0
.end method

.method public final d()Landroid/os/Bundle;
    .locals 14

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Ljava/util/ArrayList;

    .line 7
    .line 8
    iget-object v2, p0, Lz3/N;->d:[Lz3/r;

    .line 9
    .line 10
    array-length v3, v2

    .line 11
    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 12
    .line 13
    .line 14
    array-length v3, v2

    .line 15
    const/4 v4, 0x0

    .line 16
    move v5, v4

    .line 17
    :goto_0
    if-ge v5, v3, :cond_6

    .line 18
    .line 19
    aget-object v6, v2, v5

    .line 20
    .line 21
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    new-instance v7, Landroid/os/Bundle;

    .line 25
    .line 26
    invoke-direct {v7}, Landroid/os/Bundle;-><init>()V

    .line 27
    .line 28
    .line 29
    sget-object v8, Lz3/r;->Y:Ljava/lang/String;

    .line 30
    .line 31
    iget-object v9, v6, Lz3/r;->a:Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {v7, v8, v9}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    sget-object v8, Lz3/r;->Z:Ljava/lang/String;

    .line 37
    .line 38
    iget-object v9, v6, Lz3/r;->b:Ljava/lang/String;

    .line 39
    .line 40
    invoke-virtual {v7, v8, v9}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    new-instance v8, Ljava/util/ArrayList;

    .line 44
    .line 45
    iget-object v9, v6, Lz3/r;->c:LUf/E;

    .line 46
    .line 47
    invoke-interface {v9}, Ljava/util/Collection;->size()I

    .line 48
    .line 49
    .line 50
    move-result v10

    .line 51
    invoke-direct {v8, v10}, Ljava/util/ArrayList;-><init>(I)V

    .line 52
    .line 53
    .line 54
    invoke-interface {v9}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 55
    .line 56
    .line 57
    move-result-object v9

    .line 58
    :goto_1
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 59
    .line 60
    .line 61
    move-result v10

    .line 62
    if-eqz v10, :cond_1

    .line 63
    .line 64
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v10

    .line 68
    check-cast v10, Lz3/v;

    .line 69
    .line 70
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 71
    .line 72
    .line 73
    new-instance v11, Landroid/os/Bundle;

    .line 74
    .line 75
    invoke-direct {v11}, Landroid/os/Bundle;-><init>()V

    .line 76
    .line 77
    .line 78
    iget-object v12, v10, Lz3/v;->a:Ljava/lang/String;

    .line 79
    .line 80
    if-eqz v12, :cond_0

    .line 81
    .line 82
    sget-object v13, Lz3/v;->c:Ljava/lang/String;

    .line 83
    .line 84
    invoke-virtual {v11, v13, v12}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    :cond_0
    sget-object v12, Lz3/v;->d:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v10, v10, Lz3/v;->b:Ljava/lang/String;

    .line 90
    .line 91
    invoke-virtual {v11, v12, v10}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v8, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_1
    sget-object v9, Lz3/r;->D0:Ljava/lang/String;

    .line 99
    .line 100
    invoke-virtual {v7, v9, v8}, Landroid/os/Bundle;->putParcelableArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 101
    .line 102
    .line 103
    sget-object v8, Lz3/r;->a0:Ljava/lang/String;

    .line 104
    .line 105
    iget-object v9, v6, Lz3/r;->d:Ljava/lang/String;

    .line 106
    .line 107
    invoke-virtual {v7, v8, v9}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    sget-object v8, Lz3/r;->b0:Ljava/lang/String;

    .line 111
    .line 112
    iget v9, v6, Lz3/r;->e:I

    .line 113
    .line 114
    invoke-virtual {v7, v8, v9}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 115
    .line 116
    .line 117
    sget-object v8, Lz3/r;->c0:Ljava/lang/String;

    .line 118
    .line 119
    iget v9, v6, Lz3/r;->f:I

    .line 120
    .line 121
    invoke-virtual {v7, v8, v9}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 122
    .line 123
    .line 124
    sget-object v8, Lz3/r;->X:Lz3/r;

    .line 125
    .line 126
    iget v8, v8, Lz3/r;->g:I

    .line 127
    .line 128
    iget v9, v6, Lz3/r;->g:I

    .line 129
    .line 130
    if-eq v9, v8, :cond_2

    .line 131
    .line 132
    sget-object v8, Lz3/r;->E0:Ljava/lang/String;

    .line 133
    .line 134
    invoke-virtual {v7, v8, v9}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 135
    .line 136
    .line 137
    :cond_2
    sget-object v8, Lz3/r;->d0:Ljava/lang/String;

    .line 138
    .line 139
    iget v9, v6, Lz3/r;->h:I

    .line 140
    .line 141
    invoke-virtual {v7, v8, v9}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 142
    .line 143
    .line 144
    sget-object v8, Lz3/r;->e0:Ljava/lang/String;

    .line 145
    .line 146
    iget v9, v6, Lz3/r;->i:I

    .line 147
    .line 148
    invoke-virtual {v7, v8, v9}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 149
    .line 150
    .line 151
    sget-object v8, Lz3/r;->f0:Ljava/lang/String;

    .line 152
    .line 153
    iget-object v9, v6, Lz3/r;->k:Ljava/lang/String;

    .line 154
    .line 155
    invoke-virtual {v7, v8, v9}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    iget-object v8, v6, Lz3/r;->m:Ljava/lang/String;

    .line 159
    .line 160
    if-eqz v8, :cond_3

    .line 161
    .line 162
    sget-object v9, Lz3/r;->I0:Ljava/lang/String;

    .line 163
    .line 164
    invoke-virtual {v7, v9, v8}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    :cond_3
    sget-object v8, Lz3/r;->g0:Ljava/lang/String;

    .line 168
    .line 169
    iget-object v9, v6, Lz3/r;->n:Ljava/lang/String;

    .line 170
    .line 171
    invoke-virtual {v7, v8, v9}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    sget-object v8, Lz3/r;->h0:Ljava/lang/String;

    .line 175
    .line 176
    iget-object v9, v6, Lz3/r;->o:Ljava/lang/String;

    .line 177
    .line 178
    invoke-virtual {v7, v8, v9}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    sget-object v8, Lz3/r;->i0:Ljava/lang/String;

    .line 182
    .line 183
    iget v9, v6, Lz3/r;->p:I

    .line 184
    .line 185
    invoke-virtual {v7, v8, v9}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 186
    .line 187
    .line 188
    move v8, v4

    .line 189
    :goto_2
    iget-object v9, v6, Lz3/r;->r:Ljava/util/List;

    .line 190
    .line 191
    invoke-interface {v9}, Ljava/util/List;->size()I

    .line 192
    .line 193
    .line 194
    move-result v10

    .line 195
    if-ge v8, v10, :cond_4

    .line 196
    .line 197
    new-instance v10, Ljava/lang/StringBuilder;

    .line 198
    .line 199
    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    .line 200
    .line 201
    .line 202
    sget-object v11, Lz3/r;->j0:Ljava/lang/String;

    .line 203
    .line 204
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 205
    .line 206
    .line 207
    const-string v11, "_"

    .line 208
    .line 209
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 210
    .line 211
    .line 212
    const/16 v11, 0x24

    .line 213
    .line 214
    invoke-static {v8, v11}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object v11

    .line 218
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 219
    .line 220
    .line 221
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object v10

    .line 225
    invoke-interface {v9, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object v9

    .line 229
    check-cast v9, [B

    .line 230
    .line 231
    invoke-virtual {v7, v10, v9}, Landroid/os/Bundle;->putByteArray(Ljava/lang/String;[B)V

    .line 232
    .line 233
    .line 234
    add-int/lit8 v8, v8, 0x1

    .line 235
    .line 236
    goto :goto_2

    .line 237
    :cond_4
    sget-object v8, Lz3/r;->k0:Ljava/lang/String;

    .line 238
    .line 239
    iget-object v9, v6, Lz3/r;->s:Lz3/p;

    .line 240
    .line 241
    invoke-virtual {v7, v8, v9}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 242
    .line 243
    .line 244
    sget-object v8, Lz3/r;->l0:Ljava/lang/String;

    .line 245
    .line 246
    iget-wide v9, v6, Lz3/r;->t:J

    .line 247
    .line 248
    invoke-virtual {v7, v8, v9, v10}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 249
    .line 250
    .line 251
    sget-object v8, Lz3/r;->m0:Ljava/lang/String;

    .line 252
    .line 253
    iget v9, v6, Lz3/r;->v:I

    .line 254
    .line 255
    invoke-virtual {v7, v8, v9}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 256
    .line 257
    .line 258
    sget-object v8, Lz3/r;->n0:Ljava/lang/String;

    .line 259
    .line 260
    iget v9, v6, Lz3/r;->w:I

    .line 261
    .line 262
    invoke-virtual {v7, v8, v9}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 263
    .line 264
    .line 265
    sget-object v8, Lz3/r;->G0:Ljava/lang/String;

    .line 266
    .line 267
    iget v9, v6, Lz3/r;->x:I

    .line 268
    .line 269
    invoke-virtual {v7, v8, v9}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 270
    .line 271
    .line 272
    sget-object v8, Lz3/r;->H0:Ljava/lang/String;

    .line 273
    .line 274
    iget v9, v6, Lz3/r;->y:I

    .line 275
    .line 276
    invoke-virtual {v7, v8, v9}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 277
    .line 278
    .line 279
    sget-object v8, Lz3/r;->o0:Ljava/lang/String;

    .line 280
    .line 281
    iget v9, v6, Lz3/r;->z:F

    .line 282
    .line 283
    invoke-virtual {v7, v8, v9}, Landroid/os/Bundle;->putFloat(Ljava/lang/String;F)V

    .line 284
    .line 285
    .line 286
    sget-object v8, Lz3/r;->p0:Ljava/lang/String;

    .line 287
    .line 288
    iget v9, v6, Lz3/r;->A:I

    .line 289
    .line 290
    invoke-virtual {v7, v8, v9}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 291
    .line 292
    .line 293
    sget-object v8, Lz3/r;->q0:Ljava/lang/String;

    .line 294
    .line 295
    iget v9, v6, Lz3/r;->B:F

    .line 296
    .line 297
    invoke-virtual {v7, v8, v9}, Landroid/os/Bundle;->putFloat(Ljava/lang/String;F)V

    .line 298
    .line 299
    .line 300
    sget-object v8, Lz3/r;->r0:Ljava/lang/String;

    .line 301
    .line 302
    iget-object v9, v6, Lz3/r;->C:[B

    .line 303
    .line 304
    invoke-virtual {v7, v8, v9}, Landroid/os/Bundle;->putByteArray(Ljava/lang/String;[B)V

    .line 305
    .line 306
    .line 307
    sget-object v8, Lz3/r;->s0:Ljava/lang/String;

    .line 308
    .line 309
    iget v9, v6, Lz3/r;->D:I

    .line 310
    .line 311
    invoke-virtual {v7, v8, v9}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 312
    .line 313
    .line 314
    iget-object v8, v6, Lz3/r;->E:Lz3/l;

    .line 315
    .line 316
    if-eqz v8, :cond_5

    .line 317
    .line 318
    new-instance v9, Landroid/os/Bundle;

    .line 319
    .line 320
    invoke-direct {v9}, Landroid/os/Bundle;-><init>()V

    .line 321
    .line 322
    .line 323
    sget-object v10, Lz3/l;->i:Ljava/lang/String;

    .line 324
    .line 325
    iget v11, v8, Lz3/l;->a:I

    .line 326
    .line 327
    invoke-virtual {v9, v10, v11}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 328
    .line 329
    .line 330
    sget-object v10, Lz3/l;->j:Ljava/lang/String;

    .line 331
    .line 332
    iget v11, v8, Lz3/l;->b:I

    .line 333
    .line 334
    invoke-virtual {v9, v10, v11}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 335
    .line 336
    .line 337
    sget-object v10, Lz3/l;->k:Ljava/lang/String;

    .line 338
    .line 339
    iget v11, v8, Lz3/l;->c:I

    .line 340
    .line 341
    invoke-virtual {v9, v10, v11}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 342
    .line 343
    .line 344
    sget-object v10, Lz3/l;->l:Ljava/lang/String;

    .line 345
    .line 346
    iget-object v11, v8, Lz3/l;->d:[B

    .line 347
    .line 348
    invoke-virtual {v9, v10, v11}, Landroid/os/Bundle;->putByteArray(Ljava/lang/String;[B)V

    .line 349
    .line 350
    .line 351
    sget-object v10, Lz3/l;->m:Ljava/lang/String;

    .line 352
    .line 353
    iget v11, v8, Lz3/l;->e:I

    .line 354
    .line 355
    invoke-virtual {v9, v10, v11}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 356
    .line 357
    .line 358
    sget-object v10, Lz3/l;->n:Ljava/lang/String;

    .line 359
    .line 360
    iget v8, v8, Lz3/l;->f:I

    .line 361
    .line 362
    invoke-virtual {v9, v10, v8}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 363
    .line 364
    .line 365
    sget-object v8, Lz3/r;->t0:Ljava/lang/String;

    .line 366
    .line 367
    invoke-virtual {v7, v8, v9}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 368
    .line 369
    .line 370
    :cond_5
    sget-object v8, Lz3/r;->F0:Ljava/lang/String;

    .line 371
    .line 372
    iget v9, v6, Lz3/r;->F:I

    .line 373
    .line 374
    invoke-virtual {v7, v8, v9}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 375
    .line 376
    .line 377
    sget-object v8, Lz3/r;->u0:Ljava/lang/String;

    .line 378
    .line 379
    iget v9, v6, Lz3/r;->G:I

    .line 380
    .line 381
    invoke-virtual {v7, v8, v9}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 382
    .line 383
    .line 384
    sget-object v8, Lz3/r;->v0:Ljava/lang/String;

    .line 385
    .line 386
    iget v9, v6, Lz3/r;->H:I

    .line 387
    .line 388
    invoke-virtual {v7, v8, v9}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 389
    .line 390
    .line 391
    sget-object v8, Lz3/r;->w0:Ljava/lang/String;

    .line 392
    .line 393
    iget v9, v6, Lz3/r;->I:I

    .line 394
    .line 395
    invoke-virtual {v7, v8, v9}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 396
    .line 397
    .line 398
    sget-object v8, Lz3/r;->x0:Ljava/lang/String;

    .line 399
    .line 400
    iget v9, v6, Lz3/r;->J:I

    .line 401
    .line 402
    invoke-virtual {v7, v8, v9}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 403
    .line 404
    .line 405
    sget-object v8, Lz3/r;->y0:Ljava/lang/String;

    .line 406
    .line 407
    iget v9, v6, Lz3/r;->K:I

    .line 408
    .line 409
    invoke-virtual {v7, v8, v9}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 410
    .line 411
    .line 412
    sget-object v8, Lz3/r;->z0:Ljava/lang/String;

    .line 413
    .line 414
    iget v9, v6, Lz3/r;->L:I

    .line 415
    .line 416
    invoke-virtual {v7, v8, v9}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 417
    .line 418
    .line 419
    sget-object v8, Lz3/r;->B0:Ljava/lang/String;

    .line 420
    .line 421
    iget v9, v6, Lz3/r;->N:I

    .line 422
    .line 423
    invoke-virtual {v7, v8, v9}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 424
    .line 425
    .line 426
    sget-object v8, Lz3/r;->C0:Ljava/lang/String;

    .line 427
    .line 428
    iget v9, v6, Lz3/r;->O:I

    .line 429
    .line 430
    invoke-virtual {v7, v8, v9}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 431
    .line 432
    .line 433
    sget-object v8, Lz3/r;->A0:Ljava/lang/String;

    .line 434
    .line 435
    iget v9, v6, Lz3/r;->P:I

    .line 436
    .line 437
    invoke-virtual {v7, v8, v9}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 438
    .line 439
    .line 440
    sget-object v8, Lz3/r;->K0:Ljava/lang/String;

    .line 441
    .line 442
    iget-object v9, v6, Lz3/r;->R:Ljava/lang/String;

    .line 443
    .line 444
    invoke-virtual {v7, v8, v9}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 445
    .line 446
    .line 447
    sget-object v8, Lz3/r;->J0:Ljava/lang/String;

    .line 448
    .line 449
    iget-object v9, v6, Lz3/r;->S:Ljava/lang/String;

    .line 450
    .line 451
    invoke-virtual {v7, v8, v9}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 452
    .line 453
    .line 454
    sget-object v8, Lz3/r;->L0:Ljava/lang/String;

    .line 455
    .line 456
    iget-object v9, v6, Lz3/r;->Q:Ljava/lang/String;

    .line 457
    .line 458
    invoke-virtual {v7, v8, v9}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 459
    .line 460
    .line 461
    sget-object v8, Lz3/r;->M0:Ljava/lang/String;

    .line 462
    .line 463
    iget v9, v6, Lz3/r;->T:I

    .line 464
    .line 465
    invoke-virtual {v7, v8, v9}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 466
    .line 467
    .line 468
    sget-object v8, Lz3/r;->N0:Ljava/lang/String;

    .line 469
    .line 470
    iget-object v9, v6, Lz3/r;->U:Ljava/lang/String;

    .line 471
    .line 472
    invoke-virtual {v7, v8, v9}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 473
    .line 474
    .line 475
    sget-object v8, Lz3/r;->O0:Ljava/lang/String;

    .line 476
    .line 477
    iget-boolean v6, v6, Lz3/r;->V:Z

    .line 478
    .line 479
    invoke-virtual {v7, v8, v6}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 480
    .line 481
    .line 482
    invoke-virtual {v1, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 483
    .line 484
    .line 485
    add-int/lit8 v5, v5, 0x1

    .line 486
    .line 487
    goto/16 :goto_0

    .line 488
    .line 489
    :cond_6
    sget-object v2, Lz3/N;->f:Ljava/lang/String;

    .line 490
    .line 491
    invoke-virtual {v0, v2, v1}, Landroid/os/Bundle;->putParcelableArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 492
    .line 493
    .line 494
    sget-object v1, Lz3/N;->g:Ljava/lang/String;

    .line 495
    .line 496
    iget-object p0, p0, Lz3/N;->b:Ljava/lang/String;

    .line 497
    .line 498
    invoke-virtual {v0, v1, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 499
    .line 500
    .line 501
    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    if-eqz p1, :cond_2

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    const-class v3, Lz3/N;

    .line 13
    .line 14
    if-eq v3, v2, :cond_1

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    check-cast p1, Lz3/N;

    .line 18
    .line 19
    iget-object v2, p0, Lz3/N;->b:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v3, p1, Lz3/N;->b:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_2

    .line 28
    .line 29
    iget-object p0, p0, Lz3/N;->d:[Lz3/r;

    .line 30
    .line 31
    iget-object p1, p1, Lz3/N;->d:[Lz3/r;

    .line 32
    .line 33
    invoke-static {p0, p1}, Ljava/util/Arrays;->equals([Ljava/lang/Object;[Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    if-eqz p0, :cond_2

    .line 38
    .line 39
    return v0

    .line 40
    :cond_2
    :goto_0
    return v1
.end method

.method public final hashCode()I
    .locals 3

    .line 1
    iget v0, p0, Lz3/N;->e:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lz3/N;->b:Ljava/lang/String;

    .line 6
    .line 7
    const/16 v1, 0x20f

    .line 8
    .line 9
    const/16 v2, 0x1f

    .line 10
    .line 11
    invoke-static {v1, v2, v0}, LJ3/C;->a(IILjava/lang/String;)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    iget-object v1, p0, Lz3/N;->d:[Lz3/r;

    .line 16
    .line 17
    invoke-static {v1}, Ljava/util/Arrays;->hashCode([Ljava/lang/Object;)I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    add-int/2addr v1, v0

    .line 22
    iput v1, p0, Lz3/N;->e:I

    .line 23
    .line 24
    :cond_0
    iget p0, p0, Lz3/N;->e:I

    .line 25
    .line 26
    return p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lz3/N;->b:Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    const-string v1, ": "

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, Lz3/N;->d:[Lz3/r;

    .line 17
    .line 18
    invoke-static {p0}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0
.end method
