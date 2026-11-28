.class public Lׅ/s41;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final O:[Ljava/lang/String;


# instance fields
.field public final A:J

.field public final B:Landroid/database/sqlite/SQLiteDatabase;

.field public final H:Lׅ/ka1;

.field public final K:Lׅ/ka1;

.field public final P:Lׅ/ka1;

.field public final X:Lׅ/ka1;

.field public final p:Lׅ/ka1;

.field public final x:Lׅ/ka1;

.field public final y:Lׅ/ka1;

.field public final А:Lׅ/gk1;

.field public final В:Landroid/content/Context;

.field public final К:Lׅ/ka1;

.field public final Н:Lׅ/ka1;

.field public final О:Lׅ/ka1;

.field public final Р:Lׅ/ka1;

.field public final Х:Lׅ/ka1;

.field public final р:Lׅ/ka1;

.field public final у:Lׅ/ka1;

.field public final х:Lׅ/ka1;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    const-string v0, "pls"

    .line 2
    .line 3
    const-string v1, "wpl"

    .line 4
    .line 5
    const-string v2, "m3u8"

    .line 6
    .line 7
    const-string v3, "m3u"

    .line 8
    .line 9
    filled-new-array {v2, v3, v0, v1}, [Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sput-object v0, Lׅ/s41;->O:[Ljava/lang/String;

    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Lׅ/gk1;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/s41;->В:Landroid/content/Context;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/s41;->B:Landroid/database/sqlite/SQLiteDatabase;

    .line 7
    .line 8
    iput-object p3, p0, Lׅ/s41;->А:Lׅ/gk1;

    .line 9
    .line 10
    iput-wide p4, p0, Lׅ/s41;->A:J

    .line 11
    .line 12
    new-instance p1, Lׅ/p41;

    .line 13
    .line 14
    const/4 p2, 0x0

    .line 15
    invoke-direct {p1, p0, p2}, Lׅ/p41;-><init>(Lׅ/s41;I)V

    .line 16
    .line 17
    .line 18
    invoke-static {p1}, Lׅ/t52;->В(Lkotlin/jvm/functions/Function0;)Lׅ/ka1;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p0, Lׅ/s41;->х:Lׅ/ka1;

    .line 23
    .line 24
    new-instance p1, Lׅ/p41;

    .line 25
    .line 26
    const/16 p2, 0x9

    .line 27
    .line 28
    invoke-direct {p1, p0, p2}, Lׅ/p41;-><init>(Lׅ/s41;I)V

    .line 29
    .line 30
    .line 31
    invoke-static {p1}, Lׅ/t52;->В(Lkotlin/jvm/functions/Function0;)Lׅ/ka1;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    iput-object p1, p0, Lׅ/s41;->Х:Lׅ/ka1;

    .line 36
    .line 37
    new-instance p1, Lׅ/p41;

    .line 38
    .line 39
    const/16 p2, 0xa

    .line 40
    .line 41
    invoke-direct {p1, p0, p2}, Lׅ/p41;-><init>(Lׅ/s41;I)V

    .line 42
    .line 43
    .line 44
    invoke-static {p1}, Lׅ/t52;->В(Lkotlin/jvm/functions/Function0;)Lׅ/ka1;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    iput-object p1, p0, Lׅ/s41;->X:Lׅ/ka1;

    .line 49
    .line 50
    new-instance p1, Lׅ/p41;

    .line 51
    .line 52
    const/16 p2, 0xb

    .line 53
    .line 54
    invoke-direct {p1, p0, p2}, Lׅ/p41;-><init>(Lׅ/s41;I)V

    .line 55
    .line 56
    .line 57
    invoke-static {p1}, Lׅ/t52;->В(Lkotlin/jvm/functions/Function0;)Lׅ/ka1;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    iput-object p1, p0, Lׅ/s41;->x:Lׅ/ka1;

    .line 62
    .line 63
    new-instance p1, Lׅ/p41;

    .line 64
    .line 65
    const/16 p2, 0xc

    .line 66
    .line 67
    invoke-direct {p1, p0, p2}, Lׅ/p41;-><init>(Lׅ/s41;I)V

    .line 68
    .line 69
    .line 70
    invoke-static {p1}, Lׅ/t52;->В(Lkotlin/jvm/functions/Function0;)Lׅ/ka1;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    iput-object p1, p0, Lׅ/s41;->y:Lׅ/ka1;

    .line 75
    .line 76
    new-instance p1, Lׅ/p41;

    .line 77
    .line 78
    const/16 p2, 0xd

    .line 79
    .line 80
    invoke-direct {p1, p0, p2}, Lׅ/p41;-><init>(Lׅ/s41;I)V

    .line 81
    .line 82
    .line 83
    invoke-static {p1}, Lׅ/t52;->В(Lkotlin/jvm/functions/Function0;)Lׅ/ka1;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    iput-object p1, p0, Lׅ/s41;->у:Lׅ/ka1;

    .line 88
    .line 89
    new-instance p1, Lׅ/p41;

    .line 90
    .line 91
    const/4 p3, 0x1

    .line 92
    invoke-direct {p1, p0, p3}, Lׅ/p41;-><init>(Lׅ/s41;I)V

    .line 93
    .line 94
    .line 95
    invoke-static {p1}, Lׅ/t52;->В(Lkotlin/jvm/functions/Function0;)Lׅ/ka1;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    iput-object p1, p0, Lׅ/s41;->К:Lׅ/ka1;

    .line 100
    .line 101
    new-instance p1, Lׅ/p41;

    .line 102
    .line 103
    const/4 p3, 0x2

    .line 104
    invoke-direct {p1, p0, p3}, Lׅ/p41;-><init>(Lׅ/s41;I)V

    .line 105
    .line 106
    .line 107
    invoke-static {p1}, Lׅ/t52;->В(Lkotlin/jvm/functions/Function0;)Lׅ/ka1;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    iput-object p1, p0, Lׅ/s41;->K:Lׅ/ka1;

    .line 112
    .line 113
    new-instance p1, Lׅ/p41;

    .line 114
    .line 115
    const/4 p3, 0x3

    .line 116
    invoke-direct {p1, p0, p3}, Lׅ/p41;-><init>(Lׅ/s41;I)V

    .line 117
    .line 118
    .line 119
    invoke-static {p1}, Lׅ/t52;->В(Lkotlin/jvm/functions/Function0;)Lׅ/ka1;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    iput-object p1, p0, Lׅ/s41;->Н:Lׅ/ka1;

    .line 124
    .line 125
    new-instance p1, Lׅ/p41;

    .line 126
    .line 127
    const/4 p3, 0x4

    .line 128
    invoke-direct {p1, p0, p3}, Lׅ/p41;-><init>(Lׅ/s41;I)V

    .line 129
    .line 130
    .line 131
    invoke-static {p1}, Lׅ/t52;->В(Lkotlin/jvm/functions/Function0;)Lׅ/ka1;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    iput-object p1, p0, Lׅ/s41;->H:Lׅ/ka1;

    .line 136
    .line 137
    new-instance p1, Lׅ/p41;

    .line 138
    .line 139
    const/4 p3, 0x5

    .line 140
    invoke-direct {p1, p0, p3}, Lׅ/p41;-><init>(Lׅ/s41;I)V

    .line 141
    .line 142
    .line 143
    invoke-static {p1}, Lׅ/t52;->В(Lkotlin/jvm/functions/Function0;)Lׅ/ka1;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    iput-object p1, p0, Lׅ/s41;->Р:Lׅ/ka1;

    .line 148
    .line 149
    new-instance p1, Lׅ/p41;

    .line 150
    .line 151
    const/4 p3, 0x6

    .line 152
    invoke-direct {p1, p0, p3}, Lׅ/p41;-><init>(Lׅ/s41;I)V

    .line 153
    .line 154
    .line 155
    invoke-static {p1}, Lׅ/t52;->В(Lkotlin/jvm/functions/Function0;)Lׅ/ka1;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    iput-object p1, p0, Lׅ/s41;->P:Lׅ/ka1;

    .line 160
    .line 161
    new-instance p1, Lׅ/p41;

    .line 162
    .line 163
    const/4 p3, 0x7

    .line 164
    invoke-direct {p1, p0, p3}, Lׅ/p41;-><init>(Lׅ/s41;I)V

    .line 165
    .line 166
    .line 167
    invoke-static {p1}, Lׅ/t52;->В(Lkotlin/jvm/functions/Function0;)Lׅ/ka1;

    .line 168
    .line 169
    .line 170
    move-result-object p1

    .line 171
    iput-object p1, p0, Lׅ/s41;->р:Lׅ/ka1;

    .line 172
    .line 173
    new-instance p1, Lׅ/p41;

    .line 174
    .line 175
    const/16 p3, 0x8

    .line 176
    .line 177
    invoke-direct {p1, p0, p3}, Lׅ/p41;-><init>(Lׅ/s41;I)V

    .line 178
    .line 179
    .line 180
    invoke-static {p1}, Lׅ/t52;->В(Lkotlin/jvm/functions/Function0;)Lׅ/ka1;

    .line 181
    .line 182
    .line 183
    move-result-object p1

    .line 184
    iput-object p1, p0, Lׅ/s41;->p:Lׅ/ka1;

    .line 185
    .line 186
    sget p1, Lׅ/v41;->В:I

    .line 187
    .line 188
    new-instance p1, Lׅ/b0;

    .line 189
    .line 190
    invoke-direct {p1, p2}, Lׅ/b0;-><init>(I)V

    .line 191
    .line 192
    .line 193
    invoke-static {p1}, Lׅ/t52;->В(Lkotlin/jvm/functions/Function0;)Lׅ/ka1;

    .line 194
    .line 195
    .line 196
    move-result-object p1

    .line 197
    iput-object p1, p0, Lׅ/s41;->О:Lׅ/ka1;

    .line 198
    .line 199
    return-void
.end method

.method public static final В(Lׅ/s41;Landroid/database/Cursor;Z)Ljava/util/ArrayList;
    .locals 18

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    new-instance v1, Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-interface {v0}, Landroid/database/Cursor;->getCount()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 10
    .line 11
    .line 12
    :cond_0
    :goto_0
    invoke-interface {v0}, Landroid/database/Cursor;->moveToNext()Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-eqz v2, :cond_5

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    invoke-interface {v0, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v8

    .line 23
    const/4 v3, 0x1

    .line 24
    invoke-interface {v0, v3}, Landroid/database/Cursor;->getLong(I)J

    .line 25
    .line 26
    .line 27
    move-result-wide v4

    .line 28
    const/4 v6, 0x2

    .line 29
    invoke-interface {v0, v6}, Landroid/database/Cursor;->getLong(I)J

    .line 30
    .line 31
    .line 32
    move-result-wide v6

    .line 33
    const/4 v9, 0x3

    .line 34
    invoke-interface {v0, v9}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v9

    .line 38
    const/4 v10, 0x4

    .line 39
    invoke-interface {v0, v10}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v10

    .line 43
    const/4 v11, 0x5

    .line 44
    invoke-interface {v0, v11}, Landroid/database/Cursor;->getLong(I)J

    .line 45
    .line 46
    .line 47
    move-result-wide v11

    .line 48
    const/4 v13, 0x6

    .line 49
    invoke-interface {v0, v13}, Landroid/database/Cursor;->getLong(I)J

    .line 50
    .line 51
    .line 52
    move-result-wide v13

    .line 53
    const-wide/16 v15, 0x0

    .line 54
    .line 55
    cmp-long v17, v11, v15

    .line 56
    .line 57
    if-eqz v17, :cond_1

    .line 58
    .line 59
    cmp-long v17, v11, v13

    .line 60
    .line 61
    if-nez v17, :cond_1

    .line 62
    .line 63
    const/4 v11, 0x1

    .line 64
    goto :goto_1

    .line 65
    :cond_1
    const/4 v11, 0x0

    .line 66
    :goto_1
    if-eqz v8, :cond_0

    .line 67
    .line 68
    if-eqz v9, :cond_0

    .line 69
    .line 70
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    .line 71
    .line 72
    .line 73
    move-result v12

    .line 74
    if-nez v12, :cond_2

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_2
    sget v12, Lׅ/v41;->В:I

    .line 78
    .line 79
    if-nez p2, :cond_3

    .line 80
    .line 81
    cmp-long v12, v6, v15

    .line 82
    .line 83
    if-lez v12, :cond_0

    .line 84
    .line 85
    cmp-long v12, v6, v4

    .line 86
    .line 87
    if-lez v12, :cond_0

    .line 88
    .line 89
    :cond_3
    const/4 v12, 0x1

    .line 90
    new-instance v3, Lׅ/o41;

    .line 91
    .line 92
    if-eqz v11, :cond_4

    .line 93
    .line 94
    sget-object v11, Lׅ/p20;->q1:Lׅ/mt1;

    .line 95
    .line 96
    iget-boolean v11, v11, Lׅ/hh;->А:Z

    .line 97
    .line 98
    if-eqz v11, :cond_4

    .line 99
    .line 100
    const/4 v11, 0x1

    .line 101
    goto :goto_2

    .line 102
    :cond_4
    const/4 v11, 0x0

    .line 103
    :goto_2
    invoke-direct/range {v3 .. v11}, Lׅ/o41;-><init>(JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    goto :goto_0

    .line 110
    :cond_5
    return-object v1
.end method

.method public static Х(Lׅ/w41;Ljava/util/concurrent/Semaphore;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/w41;->В:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x0

    .line 9
    :goto_0
    if-ge v3, v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    add-int/lit8 v3, v3, 0x1

    .line 16
    .line 17
    check-cast v4, Lׅ/y91;

    .line 18
    .line 19
    iget-object v4, v4, Lׅ/y91;->В:Lׅ/o41;

    .line 20
    .line 21
    sget-object v5, Lׅ/eb0;->B:Lׅ/eb0;

    .line 22
    .line 23
    iput-object v5, v4, Lׅ/o41;->X:Lׅ/m41;

    .line 24
    .line 25
    invoke-static {v4, p1}, Lׅ/s41;->у(Lׅ/o41;Ljava/util/concurrent/Semaphore;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 30
    .line 31
    .line 32
    iput v2, p0, Lׅ/w41;->B:I

    .line 33
    .line 34
    return-void
.end method

.method public static у(Lׅ/o41;Ljava/util/concurrent/Semaphore;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lׅ/o41;->x:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    iput-boolean v0, p0, Lׅ/o41;->x:Z

    .line 8
    .line 9
    if-eqz p1, :cond_1

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/util/concurrent/Semaphore;->release()V

    .line 12
    .line 13
    .line 14
    :cond_1
    :goto_0
    return-void
.end method

.method public static х(Lׅ/o41;Lׅ/w41;Ljava/util/concurrent/Semaphore;Ljava/util/ArrayList;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/o41;->X:Lׅ/m41;

    .line 2
    .line 3
    instance-of v1, v0, Lׅ/l41;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Lׅ/l41;

    .line 8
    .line 9
    iget-object p2, p1, Lׅ/w41;->В:Ljava/util/ArrayList;

    .line 10
    .line 11
    new-instance p3, Lׅ/y91;

    .line 12
    .line 13
    invoke-direct {p3, p0, v0}, Lׅ/y91;-><init>(Lׅ/o41;Lׅ/l41;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p2, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    iget p0, p1, Lׅ/w41;->B:I

    .line 20
    .line 21
    iget-object p2, v0, Lׅ/l41;->X:Ljava/util/List;

    .line 22
    .line 23
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    add-int/2addr p2, p0

    .line 28
    iput p2, p1, Lׅ/w41;->B:I

    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    sget-object p1, Lׅ/fb0;->B:Lׅ/fb0;

    .line 32
    .line 33
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    if-eqz p1, :cond_1

    .line 38
    .line 39
    invoke-static {p0, p2}, Lׅ/s41;->у(Lׅ/o41;Ljava/util/concurrent/Semaphore;)V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_1
    sget-object p1, Lׅ/eb0;->B:Lׅ/eb0;

    .line 44
    .line 45
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    if-eqz p1, :cond_2

    .line 50
    .line 51
    invoke-static {p0, p2}, Lׅ/s41;->у(Lׅ/o41;Ljava/util/concurrent/Semaphore;)V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_2
    instance-of p1, v0, Lׅ/k41;

    .line 56
    .line 57
    if-eqz p1, :cond_3

    .line 58
    .line 59
    invoke-virtual {p3, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    invoke-static {p0, p2}, Lׅ/s41;->у(Lׅ/o41;Ljava/util/concurrent/Semaphore;)V

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :cond_3
    new-instance p0, Lׅ/zm;

    .line 67
    .line 68
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 69
    .line 70
    .line 71
    throw p0
.end method


# virtual methods
.method public final A(Lׅ/o41;Lׅ/l41;Z)Z
    .locals 11

    .line 1
    iget-object v0, p0, Lׅ/s41;->у:Lׅ/ka1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/ka1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/database/sqlite/SQLiteStatement;

    .line 8
    .line 9
    iget-object v1, p1, Lׅ/o41;->В:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v5, p1, Lׅ/o41;->В:Ljava/lang/String;

    .line 12
    .line 13
    const/4 v9, 0x1

    .line 14
    invoke-virtual {v0, v9, v1}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteStatement;->execute()V

    .line 18
    .line 19
    .line 20
    iget-boolean v1, p2, Lׅ/l41;->x:Z

    .line 21
    .line 22
    const/4 v10, 0x0

    .line 23
    :try_start_0
    iget-object v3, p2, Lׅ/l41;->X:Ljava/util/List;

    .line 24
    .line 25
    iget-object v4, p1, Lׅ/o41;->A:Ljava/lang/String;

    .line 26
    .line 27
    iget-wide v6, p2, Lׅ/l41;->B:J
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2

    .line 28
    .line 29
    move-object v2, p0

    .line 30
    move v8, p3

    .line 31
    :try_start_1
    invoke-virtual/range {v2 .. v8}, Lׅ/s41;->А(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;JZ)V
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 32
    .line 33
    .line 34
    goto :goto_3

    .line 35
    :catch_0
    move-exception v0

    .line 36
    :goto_0
    move-object p3, v0

    .line 37
    goto :goto_2

    .line 38
    :catch_1
    move-exception v0

    .line 39
    :goto_1
    move-object p1, v0

    .line 40
    goto :goto_4

    .line 41
    :catch_2
    move-exception v0

    .line 42
    move-object v2, p0

    .line 43
    goto :goto_0

    .line 44
    :catch_3
    move-exception v0

    .line 45
    move-object v2, p0

    .line 46
    goto :goto_1

    .line 47
    :goto_2
    const-string v0, "PlaylistProcessor"

    .line 48
    .line 49
    iget-object p1, p1, Lׅ/o41;->A:Ljava/lang/String;

    .line 50
    .line 51
    invoke-static {v0, p1, p3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 52
    .line 53
    .line 54
    iget p1, p2, Lׅ/l41;->A:I

    .line 55
    .line 56
    const/4 p3, 0x3

    .line 57
    if-ne p1, p3, :cond_0

    .line 58
    .line 59
    const/4 v1, 0x0

    .line 60
    :cond_0
    :goto_3
    if-eqz v1, :cond_1

    .line 61
    .line 62
    iget-wide p1, p2, Lׅ/l41;->B:J

    .line 63
    .line 64
    iget-object p3, v2, Lׅ/s41;->Н:Lׅ/ka1;

    .line 65
    .line 66
    invoke-virtual {p3}, Lׅ/ka1;->getValue()Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    check-cast v0, Landroid/database/sqlite/SQLiteStatement;

    .line 71
    .line 72
    invoke-virtual {v0, v9, p1, p2}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p3}, Lׅ/ka1;->getValue()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    check-cast p1, Landroid/database/sqlite/SQLiteStatement;

    .line 80
    .line 81
    const/4 p2, 0x2

    .line 82
    invoke-virtual {p1, p2, v5}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {p3}, Lׅ/ka1;->getValue()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    check-cast p1, Landroid/database/sqlite/SQLiteStatement;

    .line 90
    .line 91
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteStatement;->execute()V

    .line 92
    .line 93
    .line 94
    return v9

    .line 95
    :cond_1
    return v10

    .line 96
    :goto_4
    throw p1
.end method

.method public final B(Ljava/util/ArrayList;Lׅ/n41;IZLׅ/О;)I
    .locals 27

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v10, p3

    .line 4
    .line 5
    move/from16 v7, p4

    .line 6
    .line 7
    move-object/from16 v11, p5

    .line 8
    .line 9
    sget-object v12, Lׅ/eb0;->B:Lׅ/eb0;

    .line 10
    .line 11
    invoke-virtual/range {p1 .. p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v13, 0x0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    return v13

    .line 19
    :cond_0
    new-instance v14, Lׅ/w41;

    .line 20
    .line 21
    invoke-direct {v14, v10}, Lׅ/w41;-><init>(I)V

    .line 22
    .line 23
    .line 24
    invoke-virtual/range {p1 .. p1}, Ljava/util/ArrayList;->size()I

    .line 25
    .line 26
    .line 27
    move-result v15

    .line 28
    const/4 v0, 0x0

    .line 29
    const/4 v2, 0x0

    .line 30
    :goto_0
    if-ge v0, v15, :cond_12

    .line 31
    .line 32
    move-object/from16 v4, p1

    .line 33
    .line 34
    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v5

    .line 38
    add-int/lit8 v16, v0, 0x1

    .line 39
    .line 40
    check-cast v5, Lׅ/o41;

    .line 41
    .line 42
    iget-object v0, v5, Lׅ/o41;->X:Lׅ/m41;

    .line 43
    .line 44
    move v6, v2

    .line 45
    iget-object v2, v5, Lׅ/o41;->В:Ljava/lang/String;

    .line 46
    .line 47
    iget-object v8, v5, Lׅ/o41;->A:Ljava/lang/String;

    .line 48
    .line 49
    instance-of v9, v0, Lׅ/k41;

    .line 50
    .line 51
    if-eqz v9, :cond_1

    .line 52
    .line 53
    check-cast v0, Lׅ/k41;

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_1
    const/4 v0, 0x0

    .line 57
    :goto_1
    if-nez v0, :cond_2

    .line 58
    .line 59
    :goto_2
    move/from16 v19, v15

    .line 60
    .line 61
    goto/16 :goto_1a

    .line 62
    .line 63
    :cond_2
    iget-object v9, v0, Lׅ/k41;->B:Lׅ/xn1;

    .line 64
    .line 65
    invoke-virtual {v9}, Ljava/lang/Enum;->ordinal()I

    .line 66
    .line 67
    .line 68
    move-result v9

    .line 69
    iget-object v13, v1, Lׅ/s41;->А:Lׅ/gk1;

    .line 70
    .line 71
    const-string v3, "PlaylistProcessor"

    .line 72
    .line 73
    move-object/from16 v18, v13

    .line 74
    .line 75
    const/4 v13, 0x1

    .line 76
    if-eqz v9, :cond_4

    .line 77
    .line 78
    if-ne v9, v13, :cond_3

    .line 79
    .line 80
    move-object v13, v5

    .line 81
    move-object/from16 v4, v18

    .line 82
    .line 83
    goto :goto_6

    .line 84
    :cond_3
    new-instance v0, Lׅ/zm;

    .line 85
    .line 86
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 87
    .line 88
    .line 89
    throw v0

    .line 90
    :cond_4
    :try_start_0
    iget-object v9, v1, Lׅ/s41;->О:Lׅ/ka1;

    .line 91
    .line 92
    iget-object v13, v0, Lׅ/k41;->A:Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 93
    .line 94
    move-object/from16 v17, v5

    .line 95
    .line 96
    :try_start_1
    iget-wide v4, v0, Lׅ/k41;->X:J

    .line 97
    .line 98
    const/16 v24, 0x0

    .line 99
    .line 100
    move-object/from16 v19, p2

    .line 101
    .line 102
    move-wide/from16 v22, v4

    .line 103
    .line 104
    move-object/from16 v20, v9

    .line 105
    .line 106
    move-object/from16 v21, v13

    .line 107
    .line 108
    invoke-static/range {v17 .. v24}, Lׅ/v41;->x(Lׅ/o41;Lׅ/gk1;Lׅ/n41;Lkotlin/Lazy;Ljava/lang/String;JZ)Lׅ/m41;

    .line 109
    .line 110
    .line 111
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 112
    move-object/from16 v13, v17

    .line 113
    .line 114
    move-object/from16 v4, v18

    .line 115
    .line 116
    goto :goto_5

    .line 117
    :catch_0
    move-exception v0

    .line 118
    move-object/from16 v13, v17

    .line 119
    .line 120
    :goto_3
    move-object/from16 v4, v18

    .line 121
    .line 122
    goto :goto_4

    .line 123
    :catch_1
    move-exception v0

    .line 124
    move-object v13, v5

    .line 125
    goto :goto_3

    .line 126
    :goto_4
    invoke-static {v3, v8, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 127
    .line 128
    .line 129
    move-object v0, v12

    .line 130
    :goto_5
    iput-object v0, v13, Lׅ/o41;->X:Lׅ/m41;

    .line 131
    .line 132
    :goto_6
    iget-object v0, v13, Lׅ/o41;->X:Lׅ/m41;

    .line 133
    .line 134
    instance-of v5, v0, Lׅ/l41;

    .line 135
    .line 136
    if-eqz v5, :cond_9

    .line 137
    .line 138
    iget-object v2, v14, Lׅ/w41;->В:Ljava/util/ArrayList;

    .line 139
    .line 140
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 141
    .line 142
    .line 143
    move-result v3

    .line 144
    iget v4, v14, Lׅ/w41;->B:I

    .line 145
    .line 146
    check-cast v0, Lׅ/l41;

    .line 147
    .line 148
    iget-object v5, v0, Lׅ/l41;->X:Ljava/util/List;

    .line 149
    .line 150
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 151
    .line 152
    .line 153
    move-result v8

    .line 154
    sget v9, Lׅ/v41;->В:I

    .line 155
    .line 156
    const/16 v9, 0x1000

    .line 157
    .line 158
    if-lez v3, :cond_6

    .line 159
    .line 160
    if-ge v3, v10, :cond_5

    .line 161
    .line 162
    add-int/2addr v4, v8

    .line 163
    if-le v4, v9, :cond_6

    .line 164
    .line 165
    :cond_5
    const/4 v3, 0x0

    .line 166
    invoke-virtual {v1, v14, v3, v7, v11}, Lׅ/s41;->Р(Lׅ/w41;Ljava/util/concurrent/Semaphore;ZLׅ/О;)I

    .line 167
    .line 168
    .line 169
    move-result v4

    .line 170
    add-int/2addr v4, v6

    .line 171
    goto :goto_7

    .line 172
    :cond_6
    move v4, v6

    .line 173
    :goto_7
    new-instance v3, Lׅ/y91;

    .line 174
    .line 175
    invoke-direct {v3, v13, v0}, Lׅ/y91;-><init>(Lׅ/o41;Lׅ/l41;)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 179
    .line 180
    .line 181
    iget v0, v14, Lׅ/w41;->B:I

    .line 182
    .line 183
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 184
    .line 185
    .line 186
    move-result v3

    .line 187
    add-int/2addr v3, v0

    .line 188
    iput v3, v14, Lׅ/w41;->B:I

    .line 189
    .line 190
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 191
    .line 192
    .line 193
    move-result v0

    .line 194
    if-ge v0, v10, :cond_7

    .line 195
    .line 196
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 197
    .line 198
    .line 199
    move-result v0

    .line 200
    const/4 v5, 0x1

    .line 201
    if-ne v0, v5, :cond_8

    .line 202
    .line 203
    iget v0, v14, Lׅ/w41;->B:I

    .line 204
    .line 205
    if-le v0, v9, :cond_8

    .line 206
    .line 207
    :cond_7
    const/4 v9, 0x0

    .line 208
    goto :goto_a

    .line 209
    :cond_8
    move v2, v4

    .line 210
    :goto_8
    move/from16 v0, v16

    .line 211
    .line 212
    :goto_9
    const/4 v13, 0x0

    .line 213
    goto/16 :goto_0

    .line 214
    .line 215
    :goto_a
    invoke-virtual {v1, v14, v9, v7, v11}, Lׅ/s41;->Р(Lׅ/w41;Ljava/util/concurrent/Semaphore;ZLׅ/О;)I

    .line 216
    .line 217
    .line 218
    move-result v0

    .line 219
    add-int v2, v0, v4

    .line 220
    .line 221
    goto :goto_8

    .line 222
    :cond_9
    const/4 v9, 0x0

    .line 223
    instance-of v5, v0, Lׅ/k41;

    .line 224
    .line 225
    if-eqz v5, :cond_f

    .line 226
    .line 227
    check-cast v0, Lׅ/k41;

    .line 228
    .line 229
    iget-object v5, v0, Lׅ/k41;->B:Lׅ/xn1;

    .line 230
    .line 231
    sget-object v9, Lׅ/xn1;->A:Lׅ/xn1;

    .line 232
    .line 233
    if-eq v5, v9, :cond_a

    .line 234
    .line 235
    goto/16 :goto_2

    .line 236
    .line 237
    :cond_a
    const/4 v9, 0x0

    .line 238
    invoke-virtual {v1, v14, v9, v7, v11}, Lׅ/s41;->Р(Lׅ/w41;Ljava/util/concurrent/Semaphore;ZLׅ/О;)I

    .line 239
    .line 240
    .line 241
    move-result v5

    .line 242
    add-int v17, v5, v6

    .line 243
    .line 244
    iget-object v5, v1, Lׅ/s41;->B:Landroid/database/sqlite/SQLiteDatabase;

    .line 245
    .line 246
    :try_start_2
    iget-object v6, v1, Lׅ/s41;->В:Landroid/content/Context;

    .line 247
    .line 248
    invoke-virtual {v4, v6, v8}, Lׅ/gk1;->О(Landroid/content/Context;Ljava/lang/String;)Ljava/io/InputStream;

    .line 249
    .line 250
    .line 251
    move-result-object v4
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 252
    move-object/from16 v25, v9

    .line 253
    .line 254
    move-object v9, v4

    .line 255
    goto :goto_b

    .line 256
    :catch_2
    nop

    .line 257
    move-object/from16 v25, v9

    .line 258
    .line 259
    :goto_b
    if-nez v9, :cond_b

    .line 260
    .line 261
    new-instance v0, Ljava/lang/StringBuilder;

    .line 262
    .line 263
    const-string v4, "open failed, playlist retained id="

    .line 264
    .line 265
    invoke-direct {v0, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 266
    .line 267
    .line 268
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 269
    .line 270
    .line 271
    const-string v2, " path="

    .line 272
    .line 273
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 274
    .line 275
    .line 276
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 277
    .line 278
    .line 279
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 280
    .line 281
    .line 282
    move-result-object v0

    .line 283
    invoke-static {v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 284
    .line 285
    .line 286
    move/from16 v19, v15

    .line 287
    .line 288
    :goto_c
    const/16 v26, 0x0

    .line 289
    .line 290
    goto/16 :goto_14

    .line 291
    .line 292
    :cond_b
    :try_start_3
    invoke-virtual {v5}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_5

    .line 293
    .line 294
    .line 295
    move-object v4, v3

    .line 296
    :try_start_4
    iget-object v3, v13, Lׅ/o41;->A:Ljava/lang/String;
    :try_end_4
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_4 .. :try_end_4} :catch_9
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_a
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 297
    .line 298
    move-object v6, v4

    .line 299
    :try_start_5
    iget-object v4, v0, Lׅ/k41;->A:Ljava/lang/String;
    :try_end_5
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_5 .. :try_end_5} :catch_9
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_8
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 300
    .line 301
    :try_start_6
    iget-wide v0, v0, Lׅ/k41;->X:J
    :try_end_6
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_6 .. :try_end_6} :catch_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_7
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 302
    .line 303
    move-object/from16 v18, v8

    .line 304
    .line 305
    :try_start_7
    iget-boolean v8, v13, Lׅ/o41;->Х:Z
    :try_end_7
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_7 .. :try_end_7} :catch_6
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_5
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 306
    .line 307
    move/from16 v19, v15

    .line 308
    .line 309
    move-object/from16 v10, v18

    .line 310
    .line 311
    const/16 v26, 0x1

    .line 312
    .line 313
    move-object/from16 v18, v5

    .line 314
    .line 315
    move-object v15, v6

    .line 316
    move-wide v5, v0

    .line 317
    move-object/from16 v1, p0

    .line 318
    .line 319
    :try_start_8
    invoke-virtual/range {v1 .. v9}, Lׅ/s41;->р(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JZZLjava/io/InputStream;)V
    :try_end_8
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_8 .. :try_end_8} :catch_4
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_3
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 320
    .line 321
    .line 322
    const/4 v3, 0x0

    .line 323
    goto :goto_13

    .line 324
    :catchall_0
    move-exception v0

    .line 325
    goto/16 :goto_18

    .line 326
    .line 327
    :catch_3
    move-exception v0

    .line 328
    :goto_d
    move-object v3, v0

    .line 329
    goto :goto_12

    .line 330
    :catch_4
    move-exception v0

    .line 331
    goto/16 :goto_17

    .line 332
    .line 333
    :catchall_1
    move-exception v0

    .line 334
    move-object/from16 v1, p0

    .line 335
    .line 336
    :goto_e
    move-object/from16 v18, v5

    .line 337
    .line 338
    goto/16 :goto_18

    .line 339
    .line 340
    :catch_5
    move-exception v0

    .line 341
    move-object/from16 v1, p0

    .line 342
    .line 343
    move/from16 v19, v15

    .line 344
    .line 345
    move-object/from16 v10, v18

    .line 346
    .line 347
    move-object/from16 v18, v5

    .line 348
    .line 349
    :goto_f
    move-object v15, v6

    .line 350
    goto :goto_d

    .line 351
    :catch_6
    move-exception v0

    .line 352
    move-object/from16 v1, p0

    .line 353
    .line 354
    :goto_10
    move-object/from16 v18, v5

    .line 355
    .line 356
    goto :goto_17

    .line 357
    :catch_7
    move-exception v0

    .line 358
    move-object/from16 v1, p0

    .line 359
    .line 360
    :goto_11
    move-object/from16 v18, v5

    .line 361
    .line 362
    move-object v10, v8

    .line 363
    move/from16 v19, v15

    .line 364
    .line 365
    goto :goto_f

    .line 366
    :catchall_2
    move-exception v0

    .line 367
    goto :goto_e

    .line 368
    :catch_8
    move-exception v0

    .line 369
    goto :goto_11

    .line 370
    :catch_9
    move-exception v0

    .line 371
    goto :goto_10

    .line 372
    :catch_a
    move-exception v0

    .line 373
    move-object/from16 v18, v5

    .line 374
    .line 375
    move-object v10, v8

    .line 376
    move/from16 v19, v15

    .line 377
    .line 378
    move-object v15, v4

    .line 379
    goto :goto_d

    .line 380
    :goto_12
    const/16 v26, 0x0

    .line 381
    .line 382
    :goto_13
    if-nez v3, :cond_c

    .line 383
    .line 384
    :try_start_9
    invoke-virtual/range {v18 .. v18}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 385
    .line 386
    .line 387
    :cond_c
    :try_start_a
    invoke-virtual/range {v18 .. v18}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_4

    .line 388
    .line 389
    .line 390
    if-eqz v3, :cond_d

    .line 391
    .line 392
    :try_start_b
    invoke-static {v15, v10, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_3

    .line 393
    .line 394
    .line 395
    invoke-static {v9}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 396
    .line 397
    .line 398
    iput-object v12, v13, Lׅ/o41;->X:Lׅ/m41;

    .line 399
    .line 400
    goto :goto_c

    .line 401
    :catchall_3
    move-exception v0

    .line 402
    goto :goto_19

    .line 403
    :cond_d
    invoke-static {v9}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 404
    .line 405
    .line 406
    iput-object v12, v13, Lׅ/o41;->X:Lׅ/m41;

    .line 407
    .line 408
    :goto_14
    if-eqz v26, :cond_e

    .line 409
    .line 410
    add-int/lit8 v2, v17, 0x1

    .line 411
    .line 412
    invoke-virtual {v11}, Lׅ/О;->invoke()Ljava/lang/Object;

    .line 413
    .line 414
    .line 415
    move/from16 v10, p3

    .line 416
    .line 417
    :goto_15
    move/from16 v0, v16

    .line 418
    .line 419
    :goto_16
    move/from16 v15, v19

    .line 420
    .line 421
    goto/16 :goto_9

    .line 422
    .line 423
    :cond_e
    move/from16 v10, p3

    .line 424
    .line 425
    move/from16 v0, v16

    .line 426
    .line 427
    move/from16 v2, v17

    .line 428
    .line 429
    goto :goto_16

    .line 430
    :catchall_4
    move-exception v0

    .line 431
    :try_start_c
    throw v0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_3

    .line 432
    :goto_17
    :try_start_d
    throw v0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_0

    .line 433
    :goto_18
    :try_start_e
    invoke-virtual/range {v18 .. v18}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_4

    .line 434
    .line 435
    .line 436
    :try_start_f
    throw v0

    .line 437
    :catchall_5
    move-exception v0

    .line 438
    throw v0
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_3

    .line 439
    :goto_19
    invoke-static {v9}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 440
    .line 441
    .line 442
    iput-object v12, v13, Lׅ/o41;->X:Lׅ/m41;

    .line 443
    .line 444
    throw v0

    .line 445
    :cond_f
    move/from16 v19, v15

    .line 446
    .line 447
    sget-object v2, Lׅ/fb0;->B:Lׅ/fb0;

    .line 448
    .line 449
    invoke-virtual {v0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 450
    .line 451
    .line 452
    move-result v2

    .line 453
    if-eqz v2, :cond_10

    .line 454
    .line 455
    goto :goto_1a

    .line 456
    :cond_10
    invoke-virtual {v0, v12}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 457
    .line 458
    .line 459
    move-result v0

    .line 460
    if-eqz v0, :cond_11

    .line 461
    .line 462
    :goto_1a
    move/from16 v10, p3

    .line 463
    .line 464
    move v2, v6

    .line 465
    goto :goto_15

    .line 466
    :cond_11
    new-instance v0, Lׅ/zm;

    .line 467
    .line 468
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 469
    .line 470
    .line 471
    throw v0

    .line 472
    :cond_12
    move v6, v2

    .line 473
    const/4 v9, 0x0

    .line 474
    invoke-virtual {v1, v14, v9, v7, v11}, Lׅ/s41;->Р(Lׅ/w41;Ljava/util/concurrent/Semaphore;ZLׅ/О;)I

    .line 475
    .line 476
    .line 477
    move-result v0

    .line 478
    add-int/2addr v0, v6

    .line 479
    return v0
.end method

.method public final H(Ljava/lang/String;[Ljava/lang/String;)J
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    const-string v3, "/"

    .line 8
    .line 9
    const-string v4, ".."

    .line 10
    .line 11
    const-string v5, "."

    .line 12
    .line 13
    const-string v6, ""

    .line 14
    .line 15
    :try_start_0
    invoke-static {v0}, Lׅ/fk1;->С(Ljava/lang/String;)Z

    .line 16
    .line 17
    .line 18
    move-result v9

    .line 19
    const/4 v10, 0x0

    .line 20
    const/4 v11, 0x2

    .line 21
    const/4 v12, 0x1

    .line 22
    if-eqz v9, :cond_1

    .line 23
    .line 24
    if-eqz v2, :cond_0

    .line 25
    .line 26
    array-length v3, v2

    .line 27
    if-lt v3, v11, :cond_0

    .line 28
    .line 29
    aput-object v6, v2, v10

    .line 30
    .line 31
    aput-object v0, v2, v12

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :catch_0
    move-exception v0

    .line 35
    const-wide/16 v16, 0x0

    .line 36
    .line 37
    goto/16 :goto_6

    .line 38
    .line 39
    :catch_1
    move-exception v0

    .line 40
    goto/16 :goto_7

    .line 41
    .line 42
    :cond_0
    :goto_0
    iget-object v2, v1, Lׅ/s41;->X:Lׅ/ka1;

    .line 43
    .line 44
    invoke-virtual {v2}, Lׅ/ka1;->getValue()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    check-cast v2, Landroid/database/sqlite/SQLiteStatement;

    .line 49
    .line 50
    invoke-virtual {v2, v12, v0}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForLong()J

    .line 54
    .line 55
    .line 56
    move-result-wide v2

    .line 57
    return-wide v2

    .line 58
    :cond_1
    const/16 v9, 0x5c

    .line 59
    .line 60
    const/16 v13, 0x2f

    .line 61
    .line 62
    invoke-static {v0, v9, v13}, Lkotlin/text/StringsKt;->b(Ljava/lang/String;CC)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    const/4 v9, 0x6

    .line 67
    invoke-static {v10, v0, v9, v3}, Lkotlin/text/StringsKt;->p(ILjava/lang/String;ILjava/lang/String;)I

    .line 68
    .line 69
    .line 70
    move-result v9

    .line 71
    const/4 v13, -0x1

    .line 72
    if-eq v9, v13, :cond_5

    .line 73
    .line 74
    add-int/lit8 v13, v9, 0x1

    .line 75
    .line 76
    invoke-virtual {v0, v13}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v14
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 80
    if-le v9, v12, :cond_4

    .line 81
    .line 82
    add-int/lit8 v15, v9, -0x1

    .line 83
    .line 84
    const-wide/16 v16, 0x0

    .line 85
    .line 86
    const/4 v7, 0x4

    .line 87
    :try_start_1
    invoke-static {v15, v0, v7, v3}, Lkotlin/text/StringsKt;->p(ILjava/lang/String;ILjava/lang/String;)I

    .line 88
    .line 89
    .line 90
    move-result v8

    .line 91
    if-le v8, v12, :cond_3

    .line 92
    .line 93
    if-ge v8, v9, :cond_3

    .line 94
    .line 95
    add-int/lit8 v15, v8, 0x1

    .line 96
    .line 97
    invoke-virtual {v0, v15, v9}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v9

    .line 101
    add-int/lit8 v15, v8, -0x1

    .line 102
    .line 103
    invoke-static {v15, v0, v7, v3}, Lkotlin/text/StringsKt;->p(ILjava/lang/String;ILjava/lang/String;)I

    .line 104
    .line 105
    .line 106
    move-result v3

    .line 107
    if-le v3, v12, :cond_2

    .line 108
    .line 109
    if-ge v3, v8, :cond_2

    .line 110
    .line 111
    add-int/2addr v3, v12

    .line 112
    invoke-virtual {v0, v3, v8}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v3

    .line 116
    goto :goto_1

    .line 117
    :catch_2
    move-exception v0

    .line 118
    goto/16 :goto_6

    .line 119
    .line 120
    :cond_2
    move-object v3, v6

    .line 121
    goto :goto_1

    .line 122
    :cond_3
    move-object v3, v6

    .line 123
    move-object v9, v3

    .line 124
    :goto_1
    invoke-virtual {v0, v10, v13}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    goto :goto_3

    .line 129
    :cond_4
    const-wide/16 v16, 0x0

    .line 130
    .line 131
    :goto_2
    move-object v0, v6

    .line 132
    move-object v3, v0

    .line 133
    move-object v9, v3

    .line 134
    goto :goto_3

    .line 135
    :cond_5
    const-wide/16 v16, 0x0

    .line 136
    .line 137
    move-object v14, v0

    .line 138
    goto :goto_2

    .line 139
    :goto_3
    if-eqz v2, :cond_6

    .line 140
    .line 141
    array-length v7, v2

    .line 142
    if-lt v7, v11, :cond_6

    .line 143
    .line 144
    aput-object v0, v2, v10

    .line 145
    .line 146
    aput-object v14, v2, v12

    .line 147
    .line 148
    :cond_6
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    .line 149
    .line 150
    .line 151
    move-result v2

    .line 152
    if-lez v2, :cond_8

    .line 153
    .line 154
    invoke-virtual {v9, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    move-result v2

    .line 158
    if-nez v2, :cond_8

    .line 159
    .line 160
    invoke-virtual {v9, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    move-result v2

    .line 164
    if-nez v2, :cond_8

    .line 165
    .line 166
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 167
    .line 168
    .line 169
    move-result v2

    .line 170
    const/4 v7, 0x3

    .line 171
    if-lez v2, :cond_7

    .line 172
    .line 173
    invoke-virtual {v3, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    move-result v2

    .line 177
    if-nez v2, :cond_7

    .line 178
    .line 179
    invoke-virtual {v3, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    move-result v2

    .line 183
    if-nez v2, :cond_7

    .line 184
    .line 185
    iget-object v2, v1, Lׅ/s41;->Х:Lׅ/ka1;

    .line 186
    .line 187
    invoke-virtual {v2}, Lׅ/ka1;->getValue()Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object v2

    .line 191
    check-cast v2, Landroid/database/sqlite/SQLiteStatement;

    .line 192
    .line 193
    invoke-virtual {v2, v12, v14}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {v2, v11, v3}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {v2, v7, v9}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 200
    .line 201
    .line 202
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForLong()J

    .line 203
    .line 204
    .line 205
    move-result-wide v2

    .line 206
    goto :goto_4

    .line 207
    :cond_7
    move-wide/from16 v2, v16

    .line 208
    .line 209
    :goto_4
    cmp-long v4, v2, v16

    .line 210
    .line 211
    if-nez v4, :cond_9

    .line 212
    .line 213
    iget-object v2, v1, Lׅ/s41;->х:Lׅ/ka1;

    .line 214
    .line 215
    invoke-virtual {v2}, Lׅ/ka1;->getValue()Ljava/lang/Object;

    .line 216
    .line 217
    .line 218
    move-result-object v2

    .line 219
    check-cast v2, Landroid/database/sqlite/SQLiteStatement;

    .line 220
    .line 221
    invoke-virtual {v2, v12, v14}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {v2, v11, v9}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 225
    .line 226
    .line 227
    invoke-virtual {v2, v7, v0}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 228
    .line 229
    .line 230
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForLong()J

    .line 231
    .line 232
    .line 233
    move-result-wide v2

    .line 234
    goto :goto_5

    .line 235
    :cond_8
    move-wide/from16 v2, v16

    .line 236
    .line 237
    :cond_9
    :goto_5
    cmp-long v0, v2, v16

    .line 238
    .line 239
    if-nez v0, :cond_a

    .line 240
    .line 241
    iget-object v0, v1, Lׅ/s41;->x:Lׅ/ka1;

    .line 242
    .line 243
    invoke-virtual {v0}, Lׅ/ka1;->getValue()Ljava/lang/Object;

    .line 244
    .line 245
    .line 246
    move-result-object v0

    .line 247
    check-cast v0, Landroid/database/sqlite/SQLiteStatement;

    .line 248
    .line 249
    invoke-virtual {v0, v12, v14}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 250
    .line 251
    .line 252
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForLong()J

    .line 253
    .line 254
    .line 255
    move-result-wide v2
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2

    .line 256
    :cond_a
    return-wide v2

    .line 257
    :goto_6
    const-string v2, "PlaylistProcessor"

    .line 258
    .line 259
    invoke-static {v2, v6, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 260
    .line 261
    .line 262
    return-wide v16

    .line 263
    :goto_7
    throw v0
.end method

.method public final K(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JIZZ)J
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    move/from16 v3, p6

    .line 8
    .line 9
    const-wide/16 v4, 0x0

    .line 10
    .line 11
    :try_start_0
    iget-object v6, v1, Lׅ/s41;->H:Lׅ/ka1;

    .line 12
    .line 13
    invoke-virtual {v6}, Lׅ/ka1;->getValue()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v6

    .line 17
    check-cast v6, Landroid/database/sqlite/SQLiteStatement;

    .line 18
    .line 19
    const/4 v7, 0x1

    .line 20
    invoke-virtual {v6, v7, v0}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v6}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForLong()J

    .line 24
    .line 25
    .line 26
    move-result-wide v8
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    const/4 v6, 0x0

    .line 28
    cmp-long v10, v8, v4

    .line 29
    .line 30
    if-nez v10, :cond_0

    .line 31
    .line 32
    const/4 v10, 0x1

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 v10, 0x0

    .line 35
    :goto_0
    const/4 v11, 0x2

    .line 36
    iget-wide v12, v1, Lׅ/s41;->A:J

    .line 37
    .line 38
    if-nez v10, :cond_2

    .line 39
    .line 40
    if-eqz p7, :cond_1

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_1
    :try_start_1
    iget-object v0, v1, Lׅ/s41;->р:Lׅ/ka1;

    .line 44
    .line 45
    invoke-virtual {v0}, Lׅ/ka1;->getValue()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    check-cast v0, Landroid/database/sqlite/SQLiteStatement;

    .line 50
    .line 51
    invoke-virtual {v0, v7, v12, v13}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0, v11, v8, v9}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I

    .line 58
    .line 59
    .line 60
    return-wide v8

    .line 61
    :catchall_0
    move-exception v0

    .line 62
    move-wide v15, v4

    .line 63
    goto/16 :goto_9

    .line 64
    .line 65
    :cond_2
    :goto_1
    if-eqz v10, :cond_3

    .line 66
    .line 67
    iget-object v14, v1, Lׅ/s41;->Р:Lׅ/ka1;

    .line 68
    .line 69
    invoke-virtual {v14}, Lׅ/ka1;->getValue()Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v14

    .line 73
    check-cast v14, Landroid/database/sqlite/SQLiteStatement;

    .line 74
    .line 75
    goto :goto_2

    .line 76
    :cond_3
    iget-object v14, v1, Lׅ/s41;->P:Lׅ/ka1;

    .line 77
    .line 78
    invoke-virtual {v14}, Lׅ/ka1;->getValue()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v14

    .line 82
    check-cast v14, Landroid/database/sqlite/SQLiteStatement;

    .line 83
    .line 84
    :goto_2
    invoke-virtual {v14, v7, v0}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 85
    .line 86
    .line 87
    const/4 v0, 0x3

    .line 88
    if-eqz v2, :cond_4

    .line 89
    .line 90
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 91
    .line 92
    .line 93
    move-result v7

    .line 94
    if-nez v7, :cond_5

    .line 95
    .line 96
    :cond_4
    move-object/from16 v2, p2

    .line 97
    .line 98
    goto :goto_3

    .line 99
    :cond_5
    invoke-virtual {v14, v11, v2}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v14, v0, v2}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 103
    .line 104
    .line 105
    goto :goto_4

    .line 106
    :goto_3
    invoke-virtual {v14, v11, v2}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v14, v0}, Landroid/database/sqlite/SQLiteProgram;->bindNull(I)V

    .line 110
    .line 111
    .line 112
    :goto_4
    const-string v0, "..."

    .line 113
    .line 114
    const/4 v2, 0x4

    .line 115
    invoke-virtual {v14, v2, v0}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 116
    .line 117
    .line 118
    const/4 v0, 0x5

    .line 119
    invoke-virtual {v14, v0}, Landroid/database/sqlite/SQLiteProgram;->bindNull(I)V

    .line 120
    .line 121
    .line 122
    const/4 v0, 0x6

    .line 123
    invoke-virtual {v14, v0, v12, v13}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 124
    .line 125
    .line 126
    cmp-long v0, p4, v4

    .line 127
    .line 128
    move-wide v15, v4

    .line 129
    if-lez v0, :cond_6

    .line 130
    .line 131
    move-wide/from16 v4, p4

    .line 132
    .line 133
    goto :goto_5

    .line 134
    :cond_6
    move-wide v4, v12

    .line 135
    :goto_5
    const/4 v0, 0x7

    .line 136
    :try_start_2
    invoke-virtual {v14, v0, v4, v5}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 137
    .line 138
    .line 139
    const/16 v0, 0x8

    .line 140
    .line 141
    invoke-virtual {v14, v0, v12, v13}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 142
    .line 143
    .line 144
    iget-object v0, v1, Lׅ/s41;->В:Landroid/content/Context;

    .line 145
    .line 146
    const v2, 0x7f0809e6

    .line 147
    .line 148
    .line 149
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    const/16 v2, 0x9

    .line 154
    .line 155
    invoke-virtual {v14, v2, v0}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 156
    .line 157
    .line 158
    const-wide/16 v4, 0x1

    .line 159
    .line 160
    const/16 v0, 0xb

    .line 161
    .line 162
    const/16 v2, 0xa

    .line 163
    .line 164
    if-eqz v10, :cond_8

    .line 165
    .line 166
    invoke-static {v6, v3}, Ljava/lang/Math;->max(II)I

    .line 167
    .line 168
    .line 169
    move-result v3

    .line 170
    int-to-long v6, v3

    .line 171
    invoke-virtual {v14, v2, v6, v7}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 172
    .line 173
    .line 174
    if-eqz p8, :cond_7

    .line 175
    .line 176
    goto :goto_6

    .line 177
    :cond_7
    move-wide v4, v15

    .line 178
    :goto_6
    invoke-virtual {v14, v0, v4, v5}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {v14}, Landroid/database/sqlite/SQLiteStatement;->executeInsert()J

    .line 182
    .line 183
    .line 184
    move-result-wide v2

    .line 185
    return-wide v2

    .line 186
    :catchall_1
    move-exception v0

    .line 187
    goto :goto_9

    .line 188
    :cond_8
    if-ltz v3, :cond_9

    .line 189
    .line 190
    int-to-long v6, v3

    .line 191
    invoke-virtual {v14, v2, v6, v7}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 192
    .line 193
    .line 194
    goto :goto_7

    .line 195
    :cond_9
    invoke-virtual {v14, v2}, Landroid/database/sqlite/SQLiteProgram;->bindNull(I)V

    .line 196
    .line 197
    .line 198
    :goto_7
    if-eqz p8, :cond_a

    .line 199
    .line 200
    goto :goto_8

    .line 201
    :cond_a
    move-wide v4, v15

    .line 202
    :goto_8
    invoke-virtual {v14, v0, v4, v5}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 203
    .line 204
    .line 205
    const/16 v0, 0xc

    .line 206
    .line 207
    invoke-virtual {v14, v0, v8, v9}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 208
    .line 209
    .line 210
    invoke-virtual {v14}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 211
    .line 212
    .line 213
    return-wide v8

    .line 214
    :goto_9
    instance-of v2, v0, Landroid/database/sqlite/SQLiteException;

    .line 215
    .line 216
    if-nez v2, :cond_b

    .line 217
    .line 218
    const-string v2, "PlaylistProcessor"

    .line 219
    .line 220
    const-string v3, ""

    .line 221
    .line 222
    invoke-static {v2, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 223
    .line 224
    .line 225
    return-wide v15

    .line 226
    :cond_b
    throw v0
.end method

.method public final P(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)Z
    .locals 10

    .line 1
    :try_start_0
    iget-object v0, p0, Lׅ/s41;->А:Lׅ/gk1;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/s41;->В:Landroid/content/Context;

    .line 4
    .line 5
    invoke-virtual {v0, v1, p2}, Lׅ/gk1;->О(Landroid/content/Context;Ljava/lang/String;)Ljava/io/InputStream;

    .line 6
    .line 7
    .line 8
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    :goto_0
    move-object v9, v0

    .line 10
    goto :goto_1

    .line 11
    :catch_0
    const/4 v0, 0x0

    .line 12
    goto :goto_0

    .line 13
    :goto_1
    if-nez v9, :cond_0

    .line 14
    .line 15
    new-instance p3, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    const-string p4, "open failed, playlist retained id="

    .line 18
    .line 19
    invoke-direct {p3, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string p1, " path="

    .line 26
    .line 27
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    const-string p2, "PlaylistProcessor"

    .line 38
    .line 39
    invoke-static {p2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 40
    .line 41
    .line 42
    const/4 p1, 0x0

    .line 43
    return p1

    .line 44
    :cond_0
    const/4 v7, 0x1

    .line 45
    const/4 v8, 0x0

    .line 46
    move-object v1, p0

    .line 47
    move-object v2, p1

    .line 48
    move-object v3, p2

    .line 49
    move-object v4, p3

    .line 50
    move-wide v5, p4

    .line 51
    :try_start_1
    invoke-virtual/range {v1 .. v9}, Lׅ/s41;->р(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JZZLjava/io/InputStream;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 52
    .line 53
    .line 54
    invoke-static {v9}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 55
    .line 56
    .line 57
    const/4 p1, 0x1

    .line 58
    return p1

    .line 59
    :catchall_0
    move-exception v0

    .line 60
    move-object p1, v0

    .line 61
    invoke-static {v9}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 62
    .line 63
    .line 64
    throw p1
.end method

.method public final X(Ljava/lang/String;Ljava/lang/String;)J
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    const-string v9, "PlaylistProcessor"

    .line 6
    .line 7
    const-string v10, ""

    .line 8
    .line 9
    invoke-virtual/range {p0 .. p2}, Lׅ/s41;->y(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    const-wide/16 v11, 0x0

    .line 18
    .line 19
    if-nez v3, :cond_0

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :try_start_0
    invoke-static {v2}, Lׅ/fk1;->О(Ljava/lang/String;)Z

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    if-eqz v3, :cond_1

    .line 27
    .line 28
    const-wide/16 v3, -0x1

    .line 29
    .line 30
    move-object/from16 v8, p2

    .line 31
    .line 32
    move-wide v5, v3

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    iget-object v3, v1, Lׅ/s41;->В:Landroid/content/Context;

    .line 35
    .line 36
    iget-object v4, v1, Lׅ/s41;->А:Lׅ/gk1;

    .line 37
    .line 38
    invoke-static {v3, v4, v2}, Lׅ/v41;->X(Landroid/content/Context;Lׅ/gk1;Ljava/lang/String;)Lׅ/j41;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    iget-object v4, v3, Lׅ/j41;->А:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v4, Ljava/lang/String;

    .line 45
    .line 46
    iget-wide v5, v3, Lׅ/j41;->B:J

    .line 47
    .line 48
    move-object v8, v4

    .line 49
    :goto_0
    if-nez v8, :cond_2

    .line 50
    .line 51
    :goto_1
    return-wide v11

    .line 52
    :cond_2
    new-instance v3, Landroid/content/ContentValues;

    .line 53
    .line 54
    invoke-direct {v3}, Landroid/content/ContentValues;-><init>()V

    .line 55
    .line 56
    .line 57
    const-string v4, "playlists.playlist"

    .line 58
    .line 59
    invoke-static {v4}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    invoke-virtual {v3, v4, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    const-string v0, "playlists.mtime"

    .line 67
    .line 68
    invoke-static {v0}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    iget-wide v13, v1, Lׅ/s41;->A:J

    .line 73
    .line 74
    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 75
    .line 76
    .line 77
    move-result-object v4

    .line 78
    invoke-virtual {v3, v0, v4}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 79
    .line 80
    .line 81
    const-string v0, "playlists.created_at"

    .line 82
    .line 83
    invoke-static {v0}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    iget-wide v13, v1, Lׅ/s41;->A:J

    .line 88
    .line 89
    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 90
    .line 91
    .line 92
    move-result-object v4

    .line 93
    invoke-virtual {v3, v0, v4}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 94
    .line 95
    .line 96
    const-string v0, "playlists.updated_at"

    .line 97
    .line 98
    invoke-static {v0}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    iget-wide v13, v1, Lׅ/s41;->A:J

    .line 103
    .line 104
    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 105
    .line 106
    .line 107
    move-result-object v4

    .line 108
    invoke-virtual {v3, v0, v4}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 109
    .line 110
    .line 111
    iget-object v0, v1, Lׅ/s41;->B:Landroid/database/sqlite/SQLiteDatabase;

    .line 112
    .line 113
    const-string v4, "playlists"

    .line 114
    .line 115
    invoke-virtual {v0, v4, v10, v3}, Landroid/database/sqlite/SQLiteDatabase;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    .line 116
    .line 117
    .line 118
    move-result-wide v13
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 119
    :try_start_1
    iget-object v0, v1, Lׅ/s41;->А:Lׅ/gk1;

    .line 120
    .line 121
    iget-object v3, v1, Lׅ/s41;->В:Landroid/content/Context;

    .line 122
    .line 123
    invoke-virtual {v0, v3, v2}, Lׅ/gk1;->О(Landroid/content/Context;Ljava/lang/String;)Ljava/io/InputStream;

    .line 124
    .line 125
    .line 126
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 127
    :goto_2
    move-object v15, v0

    .line 128
    goto :goto_3

    .line 129
    :catchall_0
    move-exception v0

    .line 130
    move-object v15, v1

    .line 131
    goto :goto_6

    .line 132
    :catch_0
    move-exception v0

    .line 133
    :try_start_2
    invoke-static {v9, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 134
    .line 135
    .line 136
    const/4 v0, 0x0

    .line 137
    goto :goto_2

    .line 138
    :goto_3
    if-eqz v15, :cond_3

    .line 139
    .line 140
    :try_start_3
    new-instance v0, Lׅ/r41;

    .line 141
    .line 142
    invoke-static/range {p1 .. p1}, Lׅ/vp0;->h(Ljava/lang/String;)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v2

    .line 146
    invoke-static {v13, v14}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v4

    .line 150
    const/4 v7, 0x1

    .line 151
    move-object/from16 v3, p1

    .line 152
    .line 153
    invoke-direct/range {v0 .. v7}, Lׅ/r41;-><init>(Lׅ/s41;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JZ)V

    .line 154
    .line 155
    .line 156
    move-object v2, v3

    .line 157
    invoke-static {v8, v2}, Lׅ/v41;->А(Ljava/lang/String;Ljava/lang/String;)I

    .line 158
    .line 159
    .line 160
    move-result v3

    .line 161
    sget-object v4, Lׅ/p20;->b1:Lׅ/mt1;

    .line 162
    .line 163
    iget-boolean v4, v4, Lׅ/hh;->А:Z

    .line 164
    .line 165
    move-object v8, v0

    .line 166
    move v0, v3

    .line 167
    move v3, v4

    .line 168
    sget-object v4, Lׅ/sk;->В:Ljava/nio/charset/Charset;

    .line 169
    .line 170
    sget-object v5, Lׅ/p20;->q1:Lׅ/mt1;

    .line 171
    .line 172
    iget-boolean v6, v5, Lׅ/hh;->А:Z

    .line 173
    .line 174
    iget-object v7, v1, Lׅ/s41;->О:Lׅ/ka1;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 175
    .line 176
    const/4 v5, 0x0

    .line 177
    move-object/from16 v16, v15

    .line 178
    .line 179
    move-object v15, v1

    .line 180
    move-object/from16 v1, v16

    .line 181
    .line 182
    :try_start_4
    invoke-static/range {v0 .. v8}, Lׅ/v41;->y(ILjava/io/InputStream;Ljava/lang/String;ZLjava/nio/charset/Charset;ZZLkotlin/Lazy;Lׅ/x21;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 183
    .line 184
    .line 185
    :try_start_5
    invoke-static {v1}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 186
    .line 187
    .line 188
    goto :goto_5

    .line 189
    :catchall_1
    move-exception v0

    .line 190
    goto :goto_6

    .line 191
    :catch_1
    move-exception v0

    .line 192
    goto :goto_7

    .line 193
    :catchall_2
    move-exception v0

    .line 194
    goto :goto_4

    .line 195
    :catchall_3
    move-exception v0

    .line 196
    move-object/from16 v16, v15

    .line 197
    .line 198
    move-object v15, v1

    .line 199
    move-object/from16 v1, v16

    .line 200
    .line 201
    :goto_4
    invoke-static {v1}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 202
    .line 203
    .line 204
    throw v0

    .line 205
    :cond_3
    move-object v15, v1

    .line 206
    :goto_5
    sget-object v0, Lׅ/gh1;->Р:[Ljava/lang/String;

    .line 207
    .line 208
    iget-object v0, v15, Lׅ/s41;->B:Landroid/database/sqlite/SQLiteDatabase;

    .line 209
    .line 210
    invoke-static {v0, v13, v14}, Lׅ/ta0;->Х(Landroid/database/sqlite/SQLiteDatabase;J)V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_1
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 211
    .line 212
    .line 213
    return-wide v13

    .line 214
    :catch_2
    move-exception v0

    .line 215
    move-object v15, v1

    .line 216
    goto :goto_7

    .line 217
    :goto_6
    throw v0

    .line 218
    :goto_7
    invoke-static {v9, v10, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 219
    .line 220
    .line 221
    return-wide v11
.end method

.method public final x(J)V
    .locals 21

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const-string v7, ""

    .line 4
    .line 5
    const-string v8, "PlaylistProcessor"

    .line 6
    .line 7
    const-string v0, "playlists.file_mtime"

    .line 8
    .line 9
    invoke-static {v0}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v2, "SELECT mtime, "

    .line 14
    .line 15
    const-string v3, ", playlist_path, playlist FROM playlists WHERE _id=?"

    .line 16
    .line 17
    invoke-static {v2, v0, v3}, Lׅ/hw1;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-static/range {p1 .. p2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    filled-new-array {v2}, [Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    iget-object v3, v1, Lׅ/s41;->B:Landroid/database/sqlite/SQLiteDatabase;

    .line 30
    .line 31
    invoke-virtual {v3, v0, v2}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 32
    .line 33
    .line 34
    move-result-object v9

    .line 35
    if-eqz v9, :cond_2

    .line 36
    .line 37
    :try_start_0
    invoke-interface {v9}, Landroid/database/Cursor;->moveToNext()Z

    .line 38
    .line 39
    .line 40
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 41
    if-eqz v0, :cond_1

    .line 42
    .line 43
    const/4 v0, 0x0

    .line 44
    :try_start_1
    invoke-interface {v9, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 45
    .line 46
    .line 47
    move-result-wide v14

    .line 48
    const/4 v0, 0x1

    .line 49
    invoke-interface {v9, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 50
    .line 51
    .line 52
    move-result-wide v16

    .line 53
    const/4 v0, 0x2

    .line 54
    invoke-interface {v9, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    const/4 v0, 0x3

    .line 59
    invoke-interface {v9, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v13

    .line 63
    if-eqz v3, :cond_1

    .line 64
    .line 65
    invoke-static/range {p1 .. p2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 70
    .line 71
    .line 72
    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 73
    if-lez v0, :cond_1

    .line 74
    .line 75
    :try_start_2
    sget v0, Lׅ/v41;->В:I

    .line 76
    .line 77
    iget-object v10, v1, Lׅ/s41;->В:Landroid/content/Context;

    .line 78
    .line 79
    iget-object v11, v1, Lׅ/s41;->А:Lׅ/gk1;

    .line 80
    .line 81
    iget-wide v4, v1, Lׅ/s41;->A:J

    .line 82
    .line 83
    const/16 v18, 0x1

    .line 84
    .line 85
    move-object v12, v3

    .line 86
    move-wide/from16 v19, v4

    .line 87
    .line 88
    invoke-static/range {v10 .. v20}, Lׅ/v41;->у(Landroid/content/Context;Lׅ/gk1;Ljava/lang/String;Ljava/lang/String;JJZJ)Lׅ/nc1;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    if-nez v0, :cond_0

    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_0
    iget-object v4, v0, Lׅ/nc1;->В:Ljava/lang/String;

    .line 96
    .line 97
    iget-wide v5, v0, Lׅ/nc1;->B:J

    .line 98
    .line 99
    invoke-virtual/range {v1 .. v6}, Lׅ/s41;->P(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)Z
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 100
    .line 101
    .line 102
    goto :goto_0

    .line 103
    :catch_0
    move-exception v0

    .line 104
    :try_start_3
    invoke-static {v8, v7, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 105
    .line 106
    .line 107
    goto :goto_0

    .line 108
    :catchall_0
    move-exception v0

    .line 109
    :try_start_4
    invoke-static {v8, v7, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 110
    .line 111
    .line 112
    goto :goto_0

    .line 113
    :catchall_1
    move-exception v0

    .line 114
    move-object v1, v0

    .line 115
    goto :goto_1

    .line 116
    :cond_1
    :goto_0
    invoke-interface {v9}, Ljava/io/Closeable;->close()V

    .line 117
    .line 118
    .line 119
    return-void

    .line 120
    :goto_1
    :try_start_5
    throw v1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 121
    :catchall_2
    move-exception v0

    .line 122
    invoke-static {v9, v1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 123
    .line 124
    .line 125
    throw v0

    .line 126
    :cond_2
    return-void
.end method

.method public final y(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    invoke-interface {p2}, Ljava/lang/CharSequence;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_2

    .line 8
    .line 9
    :cond_0
    if-eqz p1, :cond_2

    .line 10
    .line 11
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    invoke-static {p1}, Lׅ/vp0;->t(Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    :cond_2
    :goto_0
    iget-object p1, p0, Lׅ/s41;->В:Landroid/content/Context;

    .line 23
    .line 24
    if-eqz p2, :cond_4

    .line 25
    .line 26
    invoke-interface {p2}, Ljava/lang/CharSequence;->length()I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-nez v0, :cond_3

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_3
    sget-object v0, Lׅ/s41;->O:[Ljava/lang/String;

    .line 34
    .line 35
    invoke-static {p2, v0}, Lcom/maxmpz/utils/Utils;->x(Ljava/lang/String;[Ljava/lang/String;)I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    const/4 v1, -0x1

    .line 40
    if-eq v0, v1, :cond_5

    .line 41
    .line 42
    invoke-static {p2}, Lׅ/vp0;->l(Ljava/lang/String;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    goto :goto_2

    .line 47
    :cond_4
    :goto_1
    const p2, 0x7f080522

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    :cond_5
    :goto_2
    invoke-static {}, Ljava/text/DateFormat;->getDateTimeInstance()Ljava/text/DateFormat;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    const v1, 0x7f080343

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    new-instance v1, Ljava/util/Date;

    .line 66
    .line 67
    invoke-direct {v1}, Ljava/util/Date;-><init>()V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0, v1}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    new-instance v1, Ljava/lang/StringBuilder;

    .line 75
    .line 76
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    const-string p2, " ("

    .line 83
    .line 84
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    const-string p1, " "

    .line 91
    .line 92
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    const-string p1, ")"

    .line 99
    .line 100
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    return-object p1
.end method

.method public final А(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;JZ)V
    .locals 17

    .line 1
    invoke-static/range {p2 .. p2}, Lׅ/vp0;->h(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v3

    .line 5
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    const/4 v9, 0x0

    .line 11
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_2

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Lׅ/w21;

    .line 22
    .line 23
    iget-object v4, v1, Lׅ/w21;->В:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v5, v1, Lׅ/w21;->B:Ljava/lang/String;

    .line 26
    .line 27
    iget v10, v1, Lׅ/w21;->А:I

    .line 28
    .line 29
    iget-boolean v1, v1, Lׅ/w21;->A:Z

    .line 30
    .line 31
    if-eqz v1, :cond_1

    .line 32
    .line 33
    invoke-static/range {p2 .. p2}, Lׅ/vp0;->t(Ljava/lang/String;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-static {v1}, Lׅ/vp0;->l(Ljava/lang/String;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v6

    .line 41
    const/4 v12, -0x1

    .line 42
    const-wide/16 v13, -0x1

    .line 43
    .line 44
    const/4 v7, 0x0

    .line 45
    move-object/from16 v8, p3

    .line 46
    .line 47
    move-wide/from16 v10, p4

    .line 48
    .line 49
    move/from16 v15, p6

    .line 50
    .line 51
    move-object v5, v4

    .line 52
    move-object/from16 v4, p0

    .line 53
    .line 54
    invoke-virtual/range {v4 .. v15}, Lׅ/s41;->Н(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJIJZ)J

    .line 55
    .line 56
    .line 57
    move-result-wide v1

    .line 58
    goto :goto_1

    .line 59
    :cond_1
    const-wide/16 v13, -0x1

    .line 60
    .line 61
    const/16 v16, 0x0

    .line 62
    .line 63
    const-wide/16 v11, -0x1

    .line 64
    .line 65
    move-object/from16 v2, p0

    .line 66
    .line 67
    move-object/from16 v6, p3

    .line 68
    .line 69
    move/from16 v15, p6

    .line 70
    .line 71
    move v7, v9

    .line 72
    move-wide/from16 v8, p4

    .line 73
    .line 74
    invoke-virtual/range {v2 .. v16}, Lׅ/s41;->К(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJIJJZZ)J

    .line 75
    .line 76
    .line 77
    move-result-wide v4

    .line 78
    move v9, v7

    .line 79
    move-wide v1, v4

    .line 80
    :goto_1
    const-wide/16 v4, 0x0

    .line 81
    .line 82
    cmp-long v6, v1, v4

    .line 83
    .line 84
    if-eqz v6, :cond_0

    .line 85
    .line 86
    add-int/lit8 v9, v9, 0x1

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_2
    return-void
.end method

.method public final К(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJIJJZZ)J
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p2

    .line 4
    .line 5
    move-object/from16 v5, p4

    .line 6
    .line 7
    move/from16 v6, p5

    .line 8
    .line 9
    move/from16 v9, p8

    .line 10
    .line 11
    move-wide/from16 v3, p11

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    invoke-virtual {v2, v0}, Ljava/lang/String;->charAt(I)C

    .line 15
    .line 16
    .line 17
    move-result v7

    .line 18
    const/4 v8, 0x1

    .line 19
    const/4 v10, 0x2

    .line 20
    const/4 v11, 0x3

    .line 21
    const/16 v12, 0x2f

    .line 22
    .line 23
    if-ne v7, v12, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 27
    .line 28
    .line 29
    move-result v13

    .line 30
    if-le v13, v11, :cond_2

    .line 31
    .line 32
    invoke-static {v7}, Ljava/lang/Character;->isLetter(C)Z

    .line 33
    .line 34
    .line 35
    move-result v7

    .line 36
    if-eqz v7, :cond_2

    .line 37
    .line 38
    invoke-virtual {v2, v8}, Ljava/lang/String;->charAt(I)C

    .line 39
    .line 40
    .line 41
    move-result v7

    .line 42
    const/16 v13, 0x3a

    .line 43
    .line 44
    if-ne v7, v13, :cond_2

    .line 45
    .line 46
    invoke-virtual {v2, v10}, Ljava/lang/String;->charAt(I)C

    .line 47
    .line 48
    .line 49
    move-result v7

    .line 50
    const/16 v13, 0x5c

    .line 51
    .line 52
    if-eq v7, v13, :cond_1

    .line 53
    .line 54
    invoke-virtual {v2, v10}, Ljava/lang/String;->charAt(I)C

    .line 55
    .line 56
    .line 57
    move-result v7

    .line 58
    if-ne v7, v12, :cond_2

    .line 59
    .line 60
    :cond_1
    invoke-virtual {v2, v11}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    const-string v7, "/"

    .line 65
    .line 66
    invoke-virtual {v7, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    goto :goto_0

    .line 71
    :cond_2
    invoke-static {v2}, Lׅ/ww0;->h(Ljava/lang/String;)Z

    .line 72
    .line 73
    .line 74
    move-result v7

    .line 75
    if-nez v7, :cond_b

    .line 76
    .line 77
    if-eqz p14, :cond_3

    .line 78
    .line 79
    invoke-static {v2}, Lׅ/ww0;->e(Ljava/lang/String;)Z

    .line 80
    .line 81
    .line 82
    move-result v7

    .line 83
    if-nez v7, :cond_b

    .line 84
    .line 85
    invoke-static {v2}, Lׅ/ww0;->g(Ljava/lang/String;)Z

    .line 86
    .line 87
    .line 88
    move-result v7

    .line 89
    if-eqz v7, :cond_3

    .line 90
    .line 91
    goto/16 :goto_8

    .line 92
    .line 93
    :cond_3
    invoke-static {v2}, Lׅ/fk1;->С(Ljava/lang/String;)Z

    .line 94
    .line 95
    .line 96
    move-result v7

    .line 97
    if-nez v7, :cond_5

    .line 98
    .line 99
    invoke-static {v2}, Lׅ/fk1;->О(Ljava/lang/String;)Z

    .line 100
    .line 101
    .line 102
    move-result v7

    .line 103
    if-eqz v7, :cond_4

    .line 104
    .line 105
    goto :goto_0

    .line 106
    :cond_4
    if-eqz p1, :cond_5

    .line 107
    .line 108
    invoke-virtual/range {p1 .. p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    :cond_5
    :goto_0
    :try_start_0
    new-array v7, v10, [Ljava/lang/String;

    .line 113
    .line 114
    invoke-virtual {v1, v2, v7}, Lׅ/s41;->H(Ljava/lang/String;[Ljava/lang/String;)J

    .line 115
    .line 116
    .line 117
    move-result-wide v14
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2

    .line 118
    const/16 v16, 0x0

    .line 119
    .line 120
    const-wide/16 p1, 0x0

    .line 121
    .line 122
    const/4 v12, 0x5

    .line 123
    const/4 v13, 0x4

    .line 124
    const/4 v0, 0x7

    .line 125
    cmp-long v17, v14, p1

    .line 126
    .line 127
    if-eqz v17, :cond_7

    .line 128
    .line 129
    :try_start_1
    iget-object v3, v1, Lׅ/s41;->К:Lׅ/ka1;

    .line 130
    .line 131
    invoke-virtual {v3}, Lׅ/ka1;->getValue()Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v3

    .line 135
    check-cast v3, Landroid/database/sqlite/SQLiteStatement;

    .line 136
    .line 137
    invoke-virtual {v3, v8, v5}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v3, v10, v14, v15}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 141
    .line 142
    .line 143
    int-to-long v4, v6

    .line 144
    invoke-virtual {v3, v11, v4, v5}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 145
    .line 146
    .line 147
    cmp-long v4, p9, p1

    .line 148
    .line 149
    if-gez v4, :cond_6

    .line 150
    .line 151
    move-wide/from16 v4, p1

    .line 152
    .line 153
    goto :goto_1

    .line 154
    :cond_6
    move-wide/from16 v4, p9

    .line 155
    .line 156
    :goto_1
    invoke-virtual {v3, v13, v4, v5}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v3, v12, v14, v15}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 160
    .line 161
    .line 162
    const/4 v4, 0x6

    .line 163
    invoke-virtual {v3, v4, v14, v15}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {v3, v0, v14, v15}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteStatement;->executeInsert()J

    .line 170
    .line 171
    .line 172
    if-ltz v9, :cond_a

    .line 173
    .line 174
    iget-object v0, v1, Lׅ/s41;->y:Lׅ/ka1;

    .line 175
    .line 176
    invoke-virtual {v0}, Lׅ/ka1;->getValue()Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    check-cast v0, Landroid/database/sqlite/SQLiteStatement;

    .line 181
    .line 182
    int-to-long v3, v9

    .line 183
    invoke-virtual {v0, v8, v3, v4}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {v0, v10, v14, v15}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I

    .line 190
    .line 191
    .line 192
    goto :goto_5

    .line 193
    :catch_0
    move-exception v0

    .line 194
    goto :goto_6

    .line 195
    :catch_1
    move-exception v0

    .line 196
    goto :goto_7

    .line 197
    :cond_7
    aget-object v9, v7, v16

    .line 198
    .line 199
    aget-object v7, v7, v8

    .line 200
    .line 201
    iget-object v0, v1, Lׅ/s41;->K:Lׅ/ka1;

    .line 202
    .line 203
    invoke-virtual {v0}, Lׅ/ka1;->getValue()Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object v0

    .line 207
    check-cast v0, Landroid/database/sqlite/SQLiteStatement;

    .line 208
    .line 209
    invoke-virtual {v0, v8, v5}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {v0, v10, v14, v15}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 213
    .line 214
    .line 215
    int-to-long v5, v6

    .line 216
    invoke-virtual {v0, v11, v5, v6}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 217
    .line 218
    .line 219
    invoke-virtual {v0, v13, v9}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 220
    .line 221
    .line 222
    invoke-virtual {v0, v12, v7}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 223
    .line 224
    .line 225
    cmp-long v5, p9, p1

    .line 226
    .line 227
    if-gez v5, :cond_8

    .line 228
    .line 229
    move-wide/from16 v5, p1

    .line 230
    .line 231
    :goto_2
    const/4 v7, 0x6

    .line 232
    goto :goto_3

    .line 233
    :cond_8
    move-wide/from16 v5, p9

    .line 234
    .line 235
    goto :goto_2

    .line 236
    :goto_3
    invoke-virtual {v0, v7, v5, v6}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 237
    .line 238
    .line 239
    cmp-long v5, v3, p1

    .line 240
    .line 241
    if-gez v5, :cond_9

    .line 242
    .line 243
    const/4 v5, 0x7

    .line 244
    invoke-virtual {v0, v5}, Landroid/database/sqlite/SQLiteProgram;->bindNull(I)V

    .line 245
    .line 246
    .line 247
    goto :goto_4

    .line 248
    :cond_9
    const/4 v5, 0x7

    .line 249
    invoke-virtual {v0, v5, v3, v4}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 250
    .line 251
    .line 252
    :goto_4
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteStatement;->executeInsert()J

    .line 253
    .line 254
    .line 255
    move-result-wide v2
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 256
    neg-long v14, v2

    .line 257
    :cond_a
    :goto_5
    return-wide v14

    .line 258
    :catch_2
    move-exception v0

    .line 259
    const-wide/16 p1, 0x0

    .line 260
    .line 261
    :goto_6
    new-instance v3, Ljava/lang/StringBuilder;

    .line 262
    .line 263
    const-string v4, "FAIL path="

    .line 264
    .line 265
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 266
    .line 267
    .line 268
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 269
    .line 270
    .line 271
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 272
    .line 273
    .line 274
    move-result-object v2

    .line 275
    const-string v3, "PlaylistProcessor"

    .line 276
    .line 277
    invoke-static {v3, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 278
    .line 279
    .line 280
    return-wide p1

    .line 281
    :goto_7
    throw v0

    .line 282
    :cond_b
    :goto_8
    invoke-static {v2}, Lׅ/vp0;->t(Ljava/lang/String;)Ljava/lang/String;

    .line 283
    .line 284
    .line 285
    move-result-object v0

    .line 286
    invoke-static {v0}, Lׅ/vp0;->l(Ljava/lang/String;)Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    move-result-object v3

    .line 290
    move-object/from16 v4, p3

    .line 291
    .line 292
    move-wide/from16 v7, p6

    .line 293
    .line 294
    move-wide/from16 v10, p9

    .line 295
    .line 296
    move/from16 v12, p13

    .line 297
    .line 298
    invoke-virtual/range {v1 .. v12}, Lׅ/s41;->Н(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJIJZ)J

    .line 299
    .line 300
    .line 301
    move-result-wide v2

    .line 302
    return-wide v2
.end method

.method public final Н(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJIJZ)J
    .locals 12

    .line 1
    const/4 v9, 0x0

    .line 2
    const-wide/16 v10, 0x0

    .line 3
    .line 4
    move-object v1, p0

    .line 5
    move-object v2, p1

    .line 6
    move-object v3, p2

    .line 7
    move-object v4, p3

    .line 8
    move-wide/from16 v5, p6

    .line 9
    .line 10
    move/from16 v7, p8

    .line 11
    .line 12
    move/from16 v8, p11

    .line 13
    .line 14
    :try_start_0
    invoke-virtual/range {v1 .. v9}, Lׅ/s41;->K(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JIZZ)J

    .line 15
    .line 16
    .line 17
    move-result-wide p2

    .line 18
    cmp-long v0, p2, v10

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    iget-object v0, p0, Lׅ/s41;->p:Lׅ/ka1;

    .line 23
    .line 24
    invoke-virtual {v0}, Lׅ/ka1;->getValue()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Landroid/database/sqlite/SQLiteStatement;

    .line 29
    .line 30
    const/4 v3, 0x1

    .line 31
    move-object/from16 v4, p4

    .line 32
    .line 33
    invoke-virtual {v0, v3, v4}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const/4 v3, 0x2

    .line 37
    invoke-virtual {v0, v3, p2, p3}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 38
    .line 39
    .line 40
    move/from16 v3, p5

    .line 41
    .line 42
    int-to-long v3, v3

    .line 43
    const/4 v5, 0x3

    .line 44
    invoke-virtual {v0, v5, v3, v4}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 45
    .line 46
    .line 47
    const/4 v3, 0x4

    .line 48
    invoke-virtual {v0, v3, p1}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 49
    .line 50
    .line 51
    cmp-long p1, p9, v10

    .line 52
    .line 53
    if-gez p1, :cond_0

    .line 54
    .line 55
    move-wide v2, v10

    .line 56
    goto :goto_0

    .line 57
    :cond_0
    move-wide/from16 v2, p9

    .line 58
    .line 59
    :goto_0
    const/4 p1, 0x5

    .line 60
    invoke-virtual {v0, p1, v2, v3}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteStatement;->executeInsert()J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 64
    .line 65
    .line 66
    return-wide p2

    .line 67
    :catchall_0
    move-exception v0

    .line 68
    move-object p1, v0

    .line 69
    goto :goto_1

    .line 70
    :cond_1
    return-wide v10

    .line 71
    :goto_1
    instance-of p2, p1, Landroid/database/sqlite/SQLiteException;

    .line 72
    .line 73
    if-nez p2, :cond_2

    .line 74
    .line 75
    const-string p2, "PlaylistProcessor"

    .line 76
    .line 77
    const-string p3, ""

    .line 78
    .line 79
    invoke-static {p2, p3, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 80
    .line 81
    .line 82
    return-wide v10

    .line 83
    :cond_2
    throw p1
.end method

.method public final Р(Lׅ/w41;Ljava/util/concurrent/Semaphore;ZLׅ/О;)I
    .locals 8

    .line 1
    iget-object v0, p0, Lׅ/s41;->B:Landroid/database/sqlite/SQLiteDatabase;

    .line 2
    .line 3
    iget-object v1, p1, Lׅ/w41;->В:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    const/4 v3, 0x0

    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    return v3

    .line 13
    :cond_0
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 14
    .line 15
    .line 16
    :try_start_0
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 17
    .line 18
    .line 19
    :try_start_1
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    const/4 v4, 0x0

    .line 24
    const/4 v5, 0x0

    .line 25
    :cond_1
    :goto_0
    if-ge v5, v2, :cond_2

    .line 26
    .line 27
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v6

    .line 31
    add-int/lit8 v5, v5, 0x1

    .line 32
    .line 33
    check-cast v6, Lׅ/y91;

    .line 34
    .line 35
    iget-object v7, v6, Lׅ/y91;->В:Lׅ/o41;

    .line 36
    .line 37
    iget-object v6, v6, Lׅ/y91;->B:Lׅ/l41;

    .line 38
    .line 39
    invoke-virtual {p0, v7, v6, p3}, Lׅ/s41;->A(Lׅ/o41;Lׅ/l41;Z)Z

    .line 40
    .line 41
    .line 42
    move-result v6

    .line 43
    if-eqz v6, :cond_1

    .line 44
    .line 45
    add-int/lit8 v4, v4, 0x1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :catchall_0
    move-exception p3

    .line 49
    goto :goto_2

    .line 50
    :cond_2
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 51
    .line 52
    .line 53
    :try_start_2
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 54
    .line 55
    .line 56
    :goto_1
    if-ge v3, v4, :cond_3

    .line 57
    .line 58
    :try_start_3
    invoke-virtual {p4}, Lׅ/О;->invoke()Ljava/lang/Object;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 59
    .line 60
    .line 61
    add-int/lit8 v3, v3, 0x1

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :catchall_1
    move-exception p3

    .line 65
    goto :goto_3

    .line 66
    :cond_3
    invoke-static {p1, p2}, Lׅ/s41;->Х(Lׅ/w41;Ljava/util/concurrent/Semaphore;)V

    .line 67
    .line 68
    .line 69
    return v4

    .line 70
    :catchall_2
    move-exception p3

    .line 71
    :try_start_4
    throw p3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 72
    :goto_2
    :try_start_5
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 73
    .line 74
    .line 75
    :try_start_6
    throw p3

    .line 76
    :catchall_3
    move-exception p3

    .line 77
    throw p3
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 78
    :goto_3
    invoke-static {p1, p2}, Lׅ/s41;->Х(Lׅ/w41;Ljava/util/concurrent/Semaphore;)V

    .line 79
    .line 80
    .line 81
    throw p3
.end method

.method public final р(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JZZLjava/io/InputStream;)V
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v4, p1

    .line 4
    .line 5
    iget-object v0, v1, Lׅ/s41;->у:Lׅ/ka1;

    .line 6
    .line 7
    invoke-virtual {v0}, Lׅ/ka1;->getValue()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Landroid/database/sqlite/SQLiteStatement;

    .line 12
    .line 13
    const/4 v8, 0x1

    .line 14
    invoke-virtual {v0, v8, v4}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteStatement;->execute()V

    .line 18
    .line 19
    .line 20
    new-instance v0, Lׅ/r41;

    .line 21
    .line 22
    invoke-static/range {p2 .. p2}, Lׅ/vp0;->h(Ljava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    move-object/from16 v3, p2

    .line 27
    .line 28
    move-wide/from16 v5, p4

    .line 29
    .line 30
    move/from16 v7, p6

    .line 31
    .line 32
    invoke-direct/range {v0 .. v7}, Lׅ/r41;-><init>(Lׅ/s41;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JZ)V

    .line 33
    .line 34
    .line 35
    move-object/from16 v17, v0

    .line 36
    .line 37
    move-object v11, v3

    .line 38
    move-object/from16 v0, p3

    .line 39
    .line 40
    invoke-static {v0, v11}, Lׅ/v41;->А(Ljava/lang/String;Ljava/lang/String;)I

    .line 41
    .line 42
    .line 43
    move-result v9

    .line 44
    sget-object v0, Lׅ/p20;->b1:Lׅ/mt1;

    .line 45
    .line 46
    iget-boolean v12, v0, Lׅ/hh;->А:Z

    .line 47
    .line 48
    sget-object v13, Lׅ/sk;->В:Ljava/nio/charset/Charset;

    .line 49
    .line 50
    const/4 v14, 0x1

    .line 51
    iget-object v0, v1, Lׅ/s41;->О:Lׅ/ka1;

    .line 52
    .line 53
    move/from16 v15, p7

    .line 54
    .line 55
    move-object/from16 v10, p8

    .line 56
    .line 57
    move-object/from16 v16, v0

    .line 58
    .line 59
    invoke-static/range {v9 .. v17}, Lׅ/v41;->y(ILjava/io/InputStream;Ljava/lang/String;ZLjava/nio/charset/Charset;ZZLkotlin/Lazy;Lׅ/x21;)V

    .line 60
    .line 61
    .line 62
    iget-object v0, v1, Lׅ/s41;->Н:Lׅ/ka1;

    .line 63
    .line 64
    invoke-virtual {v0}, Lׅ/ka1;->getValue()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    check-cast v2, Landroid/database/sqlite/SQLiteStatement;

    .line 69
    .line 70
    invoke-virtual {v2, v8, v5, v6}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0}, Lׅ/ka1;->getValue()Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    check-cast v2, Landroid/database/sqlite/SQLiteStatement;

    .line 78
    .line 79
    const/4 v3, 0x2

    .line 80
    invoke-virtual {v2, v3, v4}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v0}, Lׅ/ka1;->getValue()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    check-cast v0, Landroid/database/sqlite/SQLiteStatement;

    .line 88
    .line 89
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteStatement;->execute()V

    .line 90
    .line 91
    .line 92
    return-void
.end method
