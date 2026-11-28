.class public final Lׅ/b00;
.super Lׅ/cd;
.source "_"

# interfaces
.implements Lׅ/z51;


# instance fields
.field public a:[Ljava/lang/String;

.field public final b:Lׅ/jq;

.field public final d:Z

.field public final e:[I

.field public final synthetic f:Lcom/maxmpz/widget/player/EqPresetPopupListLayout;

.field public final с:[Ljava/lang/CharSequence;


# direct methods
.method public constructor <init>(Lcom/maxmpz/widget/player/EqPresetPopupListLayout;Landroid/content/Context;Lׅ/u62;Lcom/maxmpz/widget/list/PowerList;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/b00;->f:Lcom/maxmpz/widget/player/EqPresetPopupListLayout;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p2, p3, p4, p1}, Lׅ/cd;-><init>(Landroid/content/Context;Lׅ/u62;Lcom/maxmpz/widget/list/PowerList;I)V

    .line 5
    .line 6
    .line 7
    new-instance p1, Lׅ/jq;

    .line 8
    .line 9
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object p1, p0, Lׅ/b00;->b:Lׅ/jq;

    .line 13
    .line 14
    const p1, 0x7f0d015b

    .line 15
    .line 16
    .line 17
    invoke-static {p2, p1}, Lcom/maxmpz/widget/StateBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    const p3, 0xf0d0158

    .line 22
    .line 23
    .line 24
    invoke-interface {p1, p3}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    xor-int/lit8 p1, p1, 0x1

    .line 29
    .line 30
    iput-boolean p1, p0, Lׅ/b00;->d:Z

    .line 31
    .line 32
    const/4 p1, 0x6

    .line 33
    new-array p1, p1, [I

    .line 34
    .line 35
    iput-object p1, p0, Lׅ/b00;->e:[I

    .line 36
    .line 37
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    const p2, 0x7f0f0019

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getTextArray(I)[Ljava/lang/CharSequence;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    iput-object p1, p0, Lׅ/b00;->с:[Ljava/lang/CharSequence;

    .line 49
    .line 50
    invoke-virtual {p0}, Lׅ/cd;->С()V

    .line 51
    .line 52
    .line 53
    iget p1, p0, Lׅ/cd;->c:I

    .line 54
    .line 55
    add-int/lit8 p1, p1, 0x1

    .line 56
    .line 57
    iput p1, p0, Lׅ/cd;->c:I

    .line 58
    .line 59
    return-void
.end method


# virtual methods
.method public final b(Lׅ/yq;)Lׅ/ez0;
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/cd;->о:Lׅ/bf1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/bf1;->getEqPresets()Lׅ/be1;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lׅ/nc;

    .line 8
    .line 9
    iget-object v2, p1, Lׅ/yq;->В:Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 10
    .line 11
    invoke-direct {v1, v2, v0}, Lׅ/nc;-><init>(Lcom/maxmpz/audioplayer/rest/RestProvider;Lׅ/df1;)V

    .line 12
    .line 13
    .line 14
    iget-object p1, p1, Lׅ/yq;->А:Lׅ/e10;

    .line 15
    .line 16
    invoke-virtual {p1}, Lׅ/e10;->В()Lׅ/d10;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iput-object p1, v1, Lׅ/ez0;->X:Lׅ/a10;

    .line 21
    .line 22
    return-object v1
.end method

.method public final d()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lׅ/cd;->o:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final e(I)Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/cd;->O:Landroid/database/Cursor;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lׅ/b00;->h(Landroid/database/Cursor;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    :cond_0
    iget-object p1, p0, Lׅ/c4;->P:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast p1, Landroid/content/Context;

    .line 19
    .line 20
    const v0, 0x7f080a51

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    return-object p1
.end method

.method public final f()V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/eh0;->р:Lׅ/kl0;

    .line 2
    .line 3
    check-cast v0, Lׅ/h00;

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/b00;->f:Lcom/maxmpz/widget/player/EqPresetPopupListLayout;

    .line 6
    .line 7
    iget-boolean v1, v1, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->O0:Z

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-wide v0, v0, Lׅ/h00;->i:J

    .line 14
    .line 15
    const-wide/16 v2, 0x0

    .line 16
    .line 17
    cmp-long v4, v0, v2

    .line 18
    .line 19
    if-eqz v4, :cond_0

    .line 20
    .line 21
    iput-wide v0, p0, Lׅ/cd;->o:J

    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public final h(Landroid/database/Cursor;)Ljava/lang/String;
    .locals 8

    .line 1
    iget-object v0, p0, Lׅ/c4;->P:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroid/content/Context;

    .line 4
    .line 5
    const v1, 0x7f080a51

    .line 6
    .line 7
    .line 8
    if-eqz p1, :cond_a

    .line 9
    .line 10
    invoke-interface {p1}, Landroid/database/Cursor;->isAfterLast()Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-nez v2, :cond_a

    .line 15
    .line 16
    invoke-interface {p1}, Landroid/database/Cursor;->isBeforeFirst()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-nez v2, :cond_a

    .line 21
    .line 22
    invoke-interface {p1}, Landroid/database/Cursor;->getColumnCount()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    const/16 v3, 0xc

    .line 27
    .line 28
    if-lt v2, v3, :cond_a

    .line 29
    .line 30
    const/4 v2, 0x1

    .line 31
    invoke-interface {p1, v2}, Landroid/database/Cursor;->isNull(I)Z

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    const/4 v5, -0x1

    .line 36
    if-eqz v4, :cond_0

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    :try_start_0
    invoke-interface {p1, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 40
    .line 41
    .line 42
    move-result v5
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 43
    goto :goto_0

    .line 44
    :catch_0
    move-exception v4

    .line 45
    const-string v6, "DataUtilsKt"

    .line 46
    .line 47
    const-string v7, "index=1"

    .line 48
    .line 49
    invoke-static {v6, v7, v4}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 50
    .line 51
    .line 52
    :goto_0
    const/4 v4, 0x3

    .line 53
    invoke-interface {p1, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    invoke-interface {p1, v3}, Landroid/database/Cursor;->isNull(I)Z

    .line 58
    .line 59
    .line 60
    move-result v6

    .line 61
    const/4 v7, 0x0

    .line 62
    if-eqz v6, :cond_2

    .line 63
    .line 64
    :cond_1
    const/4 v2, 0x0

    .line 65
    goto :goto_1

    .line 66
    :cond_2
    invoke-interface {p1, v3}, Landroid/database/Cursor;->getInt(I)I

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    if-eqz p1, :cond_1

    .line 71
    .line 72
    :goto_1
    if-nez v5, :cond_4

    .line 73
    .line 74
    if-eqz v2, :cond_3

    .line 75
    .line 76
    const p1, 0x7f0804e2

    .line 77
    .line 78
    .line 79
    goto :goto_2

    .line 80
    :cond_3
    const p1, 0x7f0802c6

    .line 81
    .line 82
    .line 83
    :goto_2
    invoke-virtual {v0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v4

    .line 87
    goto :goto_3

    .line 88
    :cond_4
    if-eqz v4, :cond_5

    .line 89
    .line 90
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 91
    .line 92
    .line 93
    move-result p1

    .line 94
    if-nez p1, :cond_7

    .line 95
    .line 96
    :cond_5
    iget-object p1, p0, Lׅ/b00;->с:[Ljava/lang/CharSequence;

    .line 97
    .line 98
    if-eqz p1, :cond_6

    .line 99
    .line 100
    if-ltz v5, :cond_6

    .line 101
    .line 102
    array-length v2, p1

    .line 103
    if-ge v5, v2, :cond_6

    .line 104
    .line 105
    aget-object p1, p1, v5

    .line 106
    .line 107
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v4

    .line 111
    goto :goto_3

    .line 112
    :cond_6
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v4

    .line 116
    :cond_7
    :goto_3
    if-eqz v4, :cond_8

    .line 117
    .line 118
    invoke-static {v4}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 119
    .line 120
    .line 121
    move-result p1

    .line 122
    if-eqz p1, :cond_9

    .line 123
    .line 124
    :cond_8
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v4

    .line 128
    :cond_9
    return-object v4

    .line 129
    :cond_a
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    return-object p1
.end method

.method public final i(I)Z
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/cd;->O:Landroid/database/Cursor;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    invoke-interface {v0, p1}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_2

    .line 12
    .line 13
    invoke-interface {v0, v1}, Landroid/database/Cursor;->getLong(I)J

    .line 14
    .line 15
    .line 16
    move-result-wide v2

    .line 17
    const-wide/16 v4, -0x2

    .line 18
    .line 19
    cmp-long p1, v2, v4

    .line 20
    .line 21
    if-eqz p1, :cond_2

    .line 22
    .line 23
    invoke-interface {v0}, Landroid/database/Cursor;->getColumnCount()I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    const/4 v2, 0x1

    .line 28
    if-le p1, v2, :cond_2

    .line 29
    .line 30
    invoke-interface {v0, v2}, Landroid/database/Cursor;->isNull(I)Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    const/4 v3, -0x1

    .line 35
    if-eqz p1, :cond_1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    :try_start_0
    invoke-interface {v0, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 39
    .line 40
    .line 41
    move-result v3
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 42
    goto :goto_0

    .line 43
    :catch_0
    move-exception p1

    .line 44
    const-string v0, "DataUtilsKt"

    .line 45
    .line 46
    const-string v4, "index=1"

    .line 47
    .line 48
    invoke-static {v0, v4, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 49
    .line 50
    .line 51
    :goto_0
    if-nez v3, :cond_2

    .line 52
    .line 53
    return v2

    .line 54
    :cond_2
    return v1
.end method

.method public final j(I)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/cd;->O:Landroid/database/Cursor;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    invoke-interface {v0, p1}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    if-eqz p1, :cond_1

    .line 11
    .line 12
    invoke-interface {v0}, Landroid/database/Cursor;->getColumnCount()I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    const/16 v2, 0xc

    .line 17
    .line 18
    if-le p1, v2, :cond_1

    .line 19
    .line 20
    invoke-interface {v0, v2}, Landroid/database/Cursor;->isNull(I)Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-eqz p1, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-interface {v0, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_1

    .line 32
    .line 33
    const/4 p1, 0x1

    .line 34
    return p1

    .line 35
    :cond_1
    :goto_0
    return v1
.end method

.method public final o(I)I
    .locals 5

    .line 1
    if-ltz p1, :cond_5

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/cd;->O:Landroid/database/Cursor;

    .line 4
    .line 5
    if-eqz v0, :cond_5

    .line 6
    .line 7
    invoke-interface {v0, p1}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_5

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    invoke-interface {v0, p1}, Landroid/database/Cursor;->getLong(I)J

    .line 15
    .line 16
    .line 17
    move-result-wide v1

    .line 18
    const-wide/16 v3, -0x2

    .line 19
    .line 20
    cmp-long p1, v1, v3

    .line 21
    .line 22
    if-nez p1, :cond_0

    .line 23
    .line 24
    const p1, 0x7f0d0141

    .line 25
    .line 26
    .line 27
    return p1

    .line 28
    :cond_0
    const/4 p1, 0x4

    .line 29
    invoke-interface {v0, p1}, Landroid/database/Cursor;->getInt(I)I

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    if-nez p1, :cond_4

    .line 34
    .line 35
    const/4 p1, 0x5

    .line 36
    invoke-interface {v0, p1}, Landroid/database/Cursor;->getInt(I)I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-nez p1, :cond_4

    .line 41
    .line 42
    const/4 p1, 0x6

    .line 43
    invoke-interface {v0, p1}, Landroid/database/Cursor;->getInt(I)I

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    if-nez p1, :cond_4

    .line 48
    .line 49
    const/16 p1, 0xa

    .line 50
    .line 51
    invoke-interface {v0, p1}, Landroid/database/Cursor;->getInt(I)I

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    if-nez p1, :cond_4

    .line 56
    .line 57
    const/4 p1, 0x7

    .line 58
    invoke-interface {v0, p1}, Landroid/database/Cursor;->getInt(I)I

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    if-nez p1, :cond_4

    .line 63
    .line 64
    const/16 p1, 0x8

    .line 65
    .line 66
    invoke-interface {v0, p1}, Landroid/database/Cursor;->getInt(I)I

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    if-nez p1, :cond_4

    .line 71
    .line 72
    const/16 p1, 0x9

    .line 73
    .line 74
    invoke-interface {v0, p1}, Landroid/database/Cursor;->getInt(I)I

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    if-nez p1, :cond_4

    .line 79
    .line 80
    const/16 p1, 0xf

    .line 81
    .line 82
    invoke-interface {v0, p1}, Landroid/database/Cursor;->isNull(I)Z

    .line 83
    .line 84
    .line 85
    move-result p1

    .line 86
    if-eqz p1, :cond_4

    .line 87
    .line 88
    const/4 p1, 0x1

    .line 89
    invoke-interface {v0, p1}, Landroid/database/Cursor;->isNull(I)Z

    .line 90
    .line 91
    .line 92
    move-result v1

    .line 93
    const/4 v2, -0x1

    .line 94
    if-eqz v1, :cond_1

    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_1
    :try_start_0
    invoke-interface {v0, p1}, Landroid/database/Cursor;->getInt(I)I

    .line 98
    .line 99
    .line 100
    move-result v2
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 101
    goto :goto_0

    .line 102
    :catch_0
    move-exception p1

    .line 103
    const-string v1, "DataUtilsKt"

    .line 104
    .line 105
    const-string v3, "index=1"

    .line 106
    .line 107
    invoke-static {v1, v3, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 108
    .line 109
    .line 110
    :goto_0
    if-eqz v2, :cond_3

    .line 111
    .line 112
    const/16 p1, 0xd

    .line 113
    .line 114
    invoke-interface {v0, p1}, Landroid/database/Cursor;->isNull(I)Z

    .line 115
    .line 116
    .line 117
    move-result p1

    .line 118
    if-nez p1, :cond_2

    .line 119
    .line 120
    goto :goto_1

    .line 121
    :cond_2
    const p1, 0x7f04006f

    .line 122
    .line 123
    .line 124
    return p1

    .line 125
    :cond_3
    :goto_1
    const p1, 0x7f0400b0

    .line 126
    .line 127
    .line 128
    return p1

    .line 129
    :cond_4
    const p1, 0x7f040061

    .line 130
    .line 131
    .line 132
    return p1

    .line 133
    :cond_5
    const/16 v0, -0x3e9

    .line 134
    .line 135
    iget-object v1, p0, Lׅ/b00;->f:Lcom/maxmpz/widget/player/EqPresetPopupListLayout;

    .line 136
    .line 137
    if-eq p1, v0, :cond_8

    .line 138
    .line 139
    const/4 v0, -0x4

    .line 140
    if-eq p1, v0, :cond_6

    .line 141
    .line 142
    invoke-super {p0, p1}, Lׅ/cd;->o(I)I

    .line 143
    .line 144
    .line 145
    move-result p1

    .line 146
    return p1

    .line 147
    :cond_6
    iget-boolean p1, v1, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->R0:Z

    .line 148
    .line 149
    if-eqz p1, :cond_7

    .line 150
    .line 151
    const p1, 0x7f04006e

    .line 152
    .line 153
    .line 154
    return p1

    .line 155
    :cond_7
    const p1, 0x7f0400a8

    .line 156
    .line 157
    .line 158
    return p1

    .line 159
    :cond_8
    iget-boolean p1, v1, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->R0:Z

    .line 160
    .line 161
    if-eqz p1, :cond_9

    .line 162
    .line 163
    const p1, 0x7f040066

    .line 164
    .line 165
    .line 166
    return p1

    .line 167
    :cond_9
    const p1, 0x7f040072

    .line 168
    .line 169
    .line 170
    return p1
.end method

.method public final О(Lׅ/s51;Landroid/view/View;II)V
    .locals 25

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p2

    .line 4
    .line 5
    move/from16 v2, p3

    .line 6
    .line 7
    move/from16 v7, p4

    .line 8
    .line 9
    iget-object v3, v1, Lׅ/c4;->P:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v3, Landroid/content/Context;

    .line 12
    .line 13
    iget v4, v1, Lׅ/a61;->x:I

    .line 14
    .line 15
    if-ge v7, v4, :cond_22

    .line 16
    .line 17
    instance-of v4, v0, Lׅ/d61;

    .line 18
    .line 19
    if-eqz v4, :cond_0

    .line 20
    .line 21
    move-object v4, v0

    .line 22
    check-cast v4, Lׅ/d61;

    .line 23
    .line 24
    invoke-interface {v4, v7}, Lׅ/d61;->A(I)V

    .line 25
    .line 26
    .line 27
    :cond_0
    const/16 v4, -0x3e9

    .line 28
    .line 29
    iget-object v5, v1, Lׅ/b00;->f:Lcom/maxmpz/widget/player/EqPresetPopupListLayout;

    .line 30
    .line 31
    const/4 v10, 0x0

    .line 32
    const/4 v11, 0x0

    .line 33
    if-ne v7, v4, :cond_3

    .line 34
    .line 35
    iget-boolean v2, v5, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->R0:Z

    .line 36
    .line 37
    if-eqz v2, :cond_21

    .line 38
    .line 39
    instance-of v2, v0, Lcom/maxmpz/widget/base/FastLayout;

    .line 40
    .line 41
    if-eqz v2, :cond_1

    .line 42
    .line 43
    check-cast v0, Lcom/maxmpz/widget/base/FastLayout;

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    move-object v0, v10

    .line 47
    :goto_0
    if-eqz v0, :cond_21

    .line 48
    .line 49
    invoke-virtual {v0, v11}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    instance-of v2, v0, Lcom/maxmpz/widget/base/FastCheckBox;

    .line 54
    .line 55
    if-eqz v2, :cond_2

    .line 56
    .line 57
    move-object v10, v0

    .line 58
    check-cast v10, Lcom/maxmpz/widget/base/FastCheckBox;

    .line 59
    .line 60
    :cond_2
    if-eqz v10, :cond_21

    .line 61
    .line 62
    iget-boolean v0, v5, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->S0:Z

    .line 63
    .line 64
    invoke-virtual {v10, v0, v11}, Lcom/maxmpz/widget/base/FastCheckBox;->W(ZZ)V

    .line 65
    .line 66
    .line 67
    return-void

    .line 68
    :cond_3
    const/4 v4, -0x4

    .line 69
    if-ne v7, v4, :cond_4

    .line 70
    .line 71
    iget-boolean v2, v5, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->R0:Z

    .line 72
    .line 73
    if-nez v2, :cond_21

    .line 74
    .line 75
    instance-of v2, v0, Lcom/maxmpz/widget/base/FastLayout;

    .line 76
    .line 77
    if-eqz v2, :cond_21

    .line 78
    .line 79
    check-cast v0, Lcom/maxmpz/widget/base/FastLayout;

    .line 80
    .line 81
    const v2, 0x7f0d001e

    .line 82
    .line 83
    .line 84
    invoke-virtual {v0, v2}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    check-cast v0, Landroid/widget/TextView;

    .line 89
    .line 90
    invoke-static {}, Landroid/text/method/LinkMovementMethod;->getInstance()Landroid/text/method/MovementMethod;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 95
    .line 96
    .line 97
    iget-object v2, v1, Lׅ/cd;->С:Lcom/maxmpz/widget/list/PowerList;

    .line 98
    .line 99
    invoke-virtual {v2}, Landroid/view/View;->getId()I

    .line 100
    .line 101
    .line 102
    move-result v2

    .line 103
    const v4, 0x7f08087a

    .line 104
    .line 105
    .line 106
    invoke-virtual {v3, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v4

    .line 110
    new-instance v5, Ljava/lang/StringBuilder;

    .line 111
    .line 112
    const-string v6, "<a href=\'msg/"

    .line 113
    .line 114
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    const-string v2, "/cmd_list_reset_filters\'>"

    .line 121
    .line 122
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    const-string v2, "</a>"

    .line 129
    .line 130
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v2

    .line 137
    const/16 v4, 0x3f

    .line 138
    .line 139
    invoke-static {v3, v2, v4, v10, v10}, Lׅ/s21;->О(Landroid/content/Context;Ljava/lang/String;ILׅ/hc1;Landroid/text/SpannableStringBuilder;)Landroid/text/SpannableStringBuilder;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 144
    .line 145
    .line 146
    return-void

    .line 147
    :cond_4
    iget-object v12, v1, Lׅ/cd;->O:Landroid/database/Cursor;

    .line 148
    .line 149
    if-ltz v7, :cond_21

    .line 150
    .line 151
    if-eqz v12, :cond_21

    .line 152
    .line 153
    invoke-interface {v12, v7}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 154
    .line 155
    .line 156
    move-result v4

    .line 157
    if-eqz v4, :cond_21

    .line 158
    .line 159
    const v4, 0x7f0d0141

    .line 160
    .line 161
    .line 162
    const/4 v13, 0x1

    .line 163
    if-ne v2, v4, :cond_5

    .line 164
    .line 165
    invoke-interface {v12, v11}, Landroid/database/Cursor;->getLong(I)J

    .line 166
    .line 167
    .line 168
    move-result-wide v2

    .line 169
    const-wide/16 v4, -0x2

    .line 170
    .line 171
    cmp-long v6, v2, v4

    .line 172
    .line 173
    if-nez v6, :cond_21

    .line 174
    .line 175
    invoke-interface {v12, v13}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v2

    .line 179
    const-string v3, "null cannot be cast to non-null type com.maxmpz.widget.list.PowerListItemProviderWithTypes.GenericDecorationItemSupport"

    .line 180
    .line 181
    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    check-cast v0, Lׅ/c61;

    .line 185
    .line 186
    invoke-interface {v0, v7, v2}, Lׅ/c61;->z0(ILjava/lang/String;)V

    .line 187
    .line 188
    .line 189
    return-void

    .line 190
    :cond_5
    instance-of v4, v0, Lcom/maxmpz/widget/player/list/TextItemView;

    .line 191
    .line 192
    if-eqz v4, :cond_21

    .line 193
    .line 194
    move-object v4, v0

    .line 195
    check-cast v4, Lcom/maxmpz/widget/player/list/TextItemView;

    .line 196
    .line 197
    iput-boolean v13, v4, Lcom/maxmpz/widget/player/list/AAItemView;->W:Z

    .line 198
    .line 199
    move-object v14, v0

    .line 200
    check-cast v14, Lcom/maxmpz/widget/base/FastLayout;

    .line 201
    .line 202
    invoke-interface {v12, v11}, Landroid/database/Cursor;->getLong(I)J

    .line 203
    .line 204
    .line 205
    move-result-wide v8

    .line 206
    const v0, 0x7f0d0280

    .line 207
    .line 208
    .line 209
    invoke-virtual {v14, v0}, Lcom/maxmpz/widget/base/FastLayout;->j1(I)Landroid/view/View;

    .line 210
    .line 211
    .line 212
    move-result-object v0

    .line 213
    move-object v15, v0

    .line 214
    check-cast v15, Lcom/maxmpz/widget/player/FrequencyResponseScroller;

    .line 215
    .line 216
    if-nez v15, :cond_6

    .line 217
    .line 218
    goto/16 :goto_15

    .line 219
    .line 220
    :cond_6
    invoke-virtual {v1, v12}, Lׅ/b00;->h(Landroid/database/Cursor;)Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object v6

    .line 224
    invoke-interface {v12, v13}, Landroid/database/Cursor;->isNull(I)Z

    .line 225
    .line 226
    .line 227
    move-result v0

    .line 228
    if-eqz v0, :cond_7

    .line 229
    .line 230
    :goto_1
    const/4 v0, -0x1

    .line 231
    goto :goto_2

    .line 232
    :cond_7
    :try_start_0
    invoke-interface {v12, v13}, Landroid/database/Cursor;->getInt(I)I

    .line 233
    .line 234
    .line 235
    move-result v0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 236
    goto :goto_2

    .line 237
    :catch_0
    move-exception v0

    .line 238
    const-string v10, "DataUtilsKt"

    .line 239
    .line 240
    const-string v11, "index=1"

    .line 241
    .line 242
    invoke-static {v10, v11, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 243
    .line 244
    .line 245
    goto :goto_1

    .line 246
    :goto_2
    const/16 v10, 0xc

    .line 247
    .line 248
    invoke-interface {v12, v10}, Landroid/database/Cursor;->isNull(I)Z

    .line 249
    .line 250
    .line 251
    move-result v11

    .line 252
    if-eqz v11, :cond_9

    .line 253
    .line 254
    :cond_8
    const/4 v11, 0x0

    .line 255
    goto :goto_3

    .line 256
    :cond_9
    invoke-interface {v12, v10}, Landroid/database/Cursor;->getInt(I)I

    .line 257
    .line 258
    .line 259
    move-result v11

    .line 260
    if-eqz v11, :cond_8

    .line 261
    .line 262
    const/4 v11, 0x1

    .line 263
    :goto_3
    if-eqz v11, :cond_a

    .line 264
    .line 265
    iget v5, v5, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->L0:I

    .line 266
    .line 267
    goto :goto_4

    .line 268
    :cond_a
    iget v5, v5, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->K0:I

    .line 269
    .line 270
    :goto_4
    const v10, 0x7f0d001d

    .line 271
    .line 272
    .line 273
    invoke-virtual {v14, v10}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 274
    .line 275
    .line 276
    move-result-object v10

    .line 277
    check-cast v10, Lcom/maxmpz/widget/base/FastTextView;

    .line 278
    .line 279
    invoke-virtual {v10, v5}, Lcom/maxmpz/widget/base/FastTextView;->D(I)V

    .line 280
    .line 281
    .line 282
    const v5, 0x7f0d05bb

    .line 283
    .line 284
    .line 285
    invoke-virtual {v14, v5}, Lcom/maxmpz/widget/base/FastLayout;->j1(I)Landroid/view/View;

    .line 286
    .line 287
    .line 288
    move-result-object v5

    .line 289
    check-cast v5, Lcom/maxmpz/widget/base/FastTextView;

    .line 290
    .line 291
    if-nez v5, :cond_b

    .line 292
    .line 293
    goto/16 :goto_15

    .line 294
    .line 295
    :cond_b
    if-eqz v11, :cond_c

    .line 296
    .line 297
    iget-boolean v10, v1, Lׅ/b00;->d:Z

    .line 298
    .line 299
    if-eqz v10, :cond_c

    .line 300
    .line 301
    const/4 v10, 0x0

    .line 302
    goto :goto_5

    .line 303
    :cond_c
    const/16 v10, 0x8

    .line 304
    .line 305
    :goto_5
    invoke-virtual {v5, v10}, Landroid/view/View;->setVisibility(I)V

    .line 306
    .line 307
    .line 308
    const v5, 0x7f040061

    .line 309
    .line 310
    .line 311
    if-ne v2, v5, :cond_d

    .line 312
    .line 313
    const/4 v10, 0x1

    .line 314
    goto :goto_6

    .line 315
    :cond_d
    const/4 v10, 0x0

    .line 316
    :goto_6
    if-nez v0, :cond_e

    .line 317
    .line 318
    const v0, 0x7f0801f6

    .line 319
    .line 320
    .line 321
    invoke-virtual {v3, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 322
    .line 323
    .line 324
    move-result-object v0

    .line 325
    goto :goto_7

    .line 326
    :cond_e
    const/16 v0, 0xd

    .line 327
    .line 328
    invoke-interface {v12, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 329
    .line 330
    .line 331
    move-result-object v0

    .line 332
    :goto_7
    iget-wide v2, v1, Lׅ/cd;->o:J

    .line 333
    .line 334
    cmp-long v5, v8, v2

    .line 335
    .line 336
    move-object v2, v4

    .line 337
    move-wide v3, v8

    .line 338
    if-nez v5, :cond_f

    .line 339
    .line 340
    const/4 v9, 0x1

    .line 341
    goto :goto_8

    .line 342
    :cond_f
    const/4 v9, 0x0

    .line 343
    :goto_8
    const/4 v8, 0x0

    .line 344
    move-object v5, v6

    .line 345
    move-object v6, v0

    .line 346
    invoke-virtual/range {v2 .. v9}, Lcom/maxmpz/widget/player/list/TextItemView;->r(JLjava/lang/String;Ljava/lang/String;IIZ)V

    .line 347
    .line 348
    .line 349
    iput-boolean v13, v2, Lcom/maxmpz/widget/player/list/TextItemView;->n0:Z

    .line 350
    .line 351
    iget-object v0, v2, Lcom/maxmpz/widget/player/list/AAItemView;->G:Lcom/maxmpz/widget/base/FastCheckBoxOnly;

    .line 352
    .line 353
    if-eqz v0, :cond_10

    .line 354
    .line 355
    invoke-virtual {v0, v13}, Landroid/view/View;->setEnabled(Z)V

    .line 356
    .line 357
    .line 358
    :cond_10
    if-eqz v10, :cond_19

    .line 359
    .line 360
    const v0, 0x7f0d0287

    .line 361
    .line 362
    .line 363
    invoke-virtual {v14, v0}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 364
    .line 365
    .line 366
    move-result-object v0

    .line 367
    check-cast v0, Lcom/maxmpz/widget/base/FastTextView;

    .line 368
    .line 369
    const/16 v2, 0xa

    .line 370
    .line 371
    invoke-interface {v12, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 372
    .line 373
    .line 374
    move-result v3

    .line 375
    if-eqz v3, :cond_11

    .line 376
    .line 377
    const/4 v3, 0x0

    .line 378
    goto :goto_9

    .line 379
    :cond_11
    const/16 v3, 0x8

    .line 380
    .line 381
    :goto_9
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 382
    .line 383
    .line 384
    const v0, 0x7f0d0286

    .line 385
    .line 386
    .line 387
    invoke-virtual {v14, v0}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 388
    .line 389
    .line 390
    move-result-object v0

    .line 391
    check-cast v0, Lcom/maxmpz/widget/base/FastTextView;

    .line 392
    .line 393
    const v3, 0x7f0d0285

    .line 394
    .line 395
    .line 396
    invoke-virtual {v14, v3}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 397
    .line 398
    .line 399
    move-result-object v3

    .line 400
    move-object v10, v3

    .line 401
    check-cast v10, Lcom/maxmpz/widget/base/FastTextView;

    .line 402
    .line 403
    const v3, 0x7f0d0284

    .line 404
    .line 405
    .line 406
    invoke-virtual {v14, v3}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 407
    .line 408
    .line 409
    move-result-object v3

    .line 410
    move-object/from16 v17, v3

    .line 411
    .line 412
    check-cast v17, Lcom/maxmpz/widget/base/FastTextView;

    .line 413
    .line 414
    const v3, 0x7f0d0283

    .line 415
    .line 416
    .line 417
    invoke-virtual {v14, v3}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 418
    .line 419
    .line 420
    move-result-object v3

    .line 421
    move-object/from16 v18, v3

    .line 422
    .line 423
    check-cast v18, Lcom/maxmpz/widget/base/FastTextView;

    .line 424
    .line 425
    const v3, 0x7f0d0282

    .line 426
    .line 427
    .line 428
    invoke-virtual {v14, v3}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 429
    .line 430
    .line 431
    move-result-object v3

    .line 432
    check-cast v3, Lcom/maxmpz/widget/base/FastTextView;

    .line 433
    .line 434
    const v4, 0x7f0d04df

    .line 435
    .line 436
    .line 437
    invoke-virtual {v14, v4}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 438
    .line 439
    .line 440
    move-result-object v4

    .line 441
    move-object v14, v4

    .line 442
    check-cast v14, Lcom/maxmpz/widget/base/FastTextView;

    .line 443
    .line 444
    const/16 v4, 0xe

    .line 445
    .line 446
    invoke-interface {v12, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 447
    .line 448
    .line 449
    move-result-object v19

    .line 450
    const/16 v4, 0xf

    .line 451
    .line 452
    invoke-interface {v12, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 453
    .line 454
    .line 455
    move-result-object v4

    .line 456
    const/16 v5, 0xff

    .line 457
    .line 458
    if-eqz v4, :cond_14

    .line 459
    .line 460
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 461
    .line 462
    .line 463
    move-result v6

    .line 464
    if-nez v6, :cond_12

    .line 465
    .line 466
    goto :goto_a

    .line 467
    :cond_12
    const/16 v6, 0x2d

    .line 468
    .line 469
    const/4 v7, 0x6

    .line 470
    const/4 v8, 0x0

    .line 471
    invoke-static {v4, v6, v8, v7}, Lkotlin/text/StringsKt;->P(Ljava/lang/CharSequence;CII)I

    .line 472
    .line 473
    .line 474
    move-result v6

    .line 475
    if-lez v6, :cond_14

    .line 476
    .line 477
    const/4 v9, -0x1

    .line 478
    invoke-static {v4, v8, v6, v2, v9}, Lcom/maxmpz/utils/ParseUtils;->parseInt(Ljava/lang/String;IIII)I

    .line 479
    .line 480
    .line 481
    move-result v2

    .line 482
    if-ltz v2, :cond_13

    .line 483
    .line 484
    if-ge v2, v7, :cond_13

    .line 485
    .line 486
    add-int/2addr v6, v13

    .line 487
    invoke-virtual {v4, v6}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 488
    .line 489
    .line 490
    move-result-object v4

    .line 491
    move v9, v2

    .line 492
    move-object v8, v4

    .line 493
    goto :goto_b

    .line 494
    :cond_13
    move v9, v2

    .line 495
    const/4 v8, 0x0

    .line 496
    goto :goto_b

    .line 497
    :cond_14
    :goto_a
    const/4 v8, 0x0

    .line 498
    const/16 v9, 0xff

    .line 499
    .line 500
    :goto_b
    if-eqz v19, :cond_18

    .line 501
    .line 502
    invoke-virtual/range {v19 .. v19}, Ljava/lang/String;->length()I

    .line 503
    .line 504
    .line 505
    move-result v2

    .line 506
    if-nez v2, :cond_15

    .line 507
    .line 508
    goto :goto_d

    .line 509
    :cond_15
    sget-object v24, Lׅ/kx1;->A:[I

    .line 510
    .line 511
    iget-object v2, v1, Lׅ/b00;->e:[I

    .line 512
    .line 513
    const/4 v4, 0x0

    .line 514
    invoke-static {v2, v4}, Lkotlin/collections/ArraysKt;->H([II)V

    .line 515
    .line 516
    .line 517
    const/16 v20, 0x0

    .line 518
    .line 519
    :goto_c
    const/4 v6, -0x1

    .line 520
    aput v6, v24, v4

    .line 521
    .line 522
    const/16 v22, 0xa

    .line 523
    .line 524
    const/16 v23, 0xff

    .line 525
    .line 526
    const/16 v21, -0x1

    .line 527
    .line 528
    invoke-static/range {v19 .. v24}, Lcom/maxmpz/utils/ParseUtils;->A(Ljava/lang/String;IIII[I)I

    .line 529
    .line 530
    .line 531
    move-result v7

    .line 532
    move-object/from16 p2, v19

    .line 533
    .line 534
    if-eq v7, v5, :cond_16

    .line 535
    .line 536
    aput v13, v2, v7

    .line 537
    .line 538
    :cond_16
    aget v7, v24, v4

    .line 539
    .line 540
    if-ltz v7, :cond_17

    .line 541
    .line 542
    invoke-virtual/range {p2 .. p2}, Ljava/lang/String;->length()I

    .line 543
    .line 544
    .line 545
    move-result v4

    .line 546
    if-ge v7, v4, :cond_17

    .line 547
    .line 548
    move-object/from16 v4, p2

    .line 549
    .line 550
    invoke-virtual {v4, v7}, Ljava/lang/String;->charAt(I)C

    .line 551
    .line 552
    .line 553
    move-result v5

    .line 554
    const/16 v6, 0x2c

    .line 555
    .line 556
    if-ne v5, v6, :cond_17

    .line 557
    .line 558
    add-int/lit8 v20, v7, 0x1

    .line 559
    .line 560
    move-object/from16 v19, v4

    .line 561
    .line 562
    const/4 v4, 0x0

    .line 563
    const/16 v5, 0xff

    .line 564
    .line 565
    goto :goto_c

    .line 566
    :cond_17
    move-object v7, v2

    .line 567
    goto :goto_e

    .line 568
    :cond_18
    :goto_d
    const/4 v7, 0x0

    .line 569
    :goto_e
    sget-object v2, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->X0:[I

    .line 570
    .line 571
    const/4 v5, 0x4

    .line 572
    const/4 v6, 0x1

    .line 573
    move-object v4, v12

    .line 574
    invoke-static/range {v3 .. v9}, Lׅ/cb0;->x(Lcom/maxmpz/widget/base/FastTextView;Landroid/database/Cursor;II[ILjava/lang/String;I)V

    .line 575
    .line 576
    .line 577
    const/4 v5, 0x5

    .line 578
    const/4 v6, 0x0

    .line 579
    move-object/from16 v3, v18

    .line 580
    .line 581
    invoke-static/range {v3 .. v9}, Lׅ/cb0;->x(Lcom/maxmpz/widget/base/FastTextView;Landroid/database/Cursor;II[ILjava/lang/String;I)V

    .line 582
    .line 583
    .line 584
    const/4 v5, 0x6

    .line 585
    const/4 v6, 0x2

    .line 586
    move-object/from16 v3, v17

    .line 587
    .line 588
    invoke-static/range {v3 .. v9}, Lׅ/cb0;->x(Lcom/maxmpz/widget/base/FastTextView;Landroid/database/Cursor;II[ILjava/lang/String;I)V

    .line 589
    .line 590
    .line 591
    const/4 v5, 0x7

    .line 592
    const/4 v6, 0x3

    .line 593
    move-object v3, v10

    .line 594
    invoke-static/range {v3 .. v9}, Lׅ/cb0;->x(Lcom/maxmpz/widget/base/FastTextView;Landroid/database/Cursor;II[ILjava/lang/String;I)V

    .line 595
    .line 596
    .line 597
    const/16 v5, 0x8

    .line 598
    .line 599
    const/4 v6, 0x4

    .line 600
    move-object v3, v0

    .line 601
    invoke-static/range {v3 .. v9}, Lׅ/cb0;->x(Lcom/maxmpz/widget/base/FastTextView;Landroid/database/Cursor;II[ILjava/lang/String;I)V

    .line 602
    .line 603
    .line 604
    const/16 v5, 0x9

    .line 605
    .line 606
    const/4 v6, 0x5

    .line 607
    move-object v3, v14

    .line 608
    invoke-static/range {v3 .. v9}, Lׅ/cb0;->x(Lcom/maxmpz/widget/base/FastTextView;Landroid/database/Cursor;II[ILjava/lang/String;I)V

    .line 609
    .line 610
    .line 611
    goto :goto_f

    .line 612
    :cond_19
    move-object v4, v12

    .line 613
    :goto_f
    const/16 v0, 0xb

    .line 614
    .line 615
    invoke-interface {v4, v0}, Landroid/database/Cursor;->getBlob(I)[B

    .line 616
    .line 617
    .line 618
    move-result-object v0

    .line 619
    if-eqz v0, :cond_1e

    .line 620
    .line 621
    new-instance v2, Lׅ/r71;

    .line 622
    .line 623
    invoke-direct {v2, v0}, Lׅ/r71;-><init>([B)V

    .line 624
    .line 625
    .line 626
    invoke-virtual {v15}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 627
    .line 628
    .line 629
    move-result-object v0

    .line 630
    invoke-virtual {v2, v0}, Lׅ/iv0;->equals(Ljava/lang/Object;)Z

    .line 631
    .line 632
    .line 633
    move-result v0

    .line 634
    if-nez v0, :cond_1d

    .line 635
    .line 636
    if-eqz v11, :cond_1a

    .line 637
    .line 638
    const/16 v10, 0xc

    .line 639
    .line 640
    goto :goto_10

    .line 641
    :cond_1a
    const v10, 0x7fffffff

    .line 642
    .line 643
    .line 644
    :goto_10
    iget-object v0, v1, Lׅ/b00;->b:Lׅ/jq;

    .line 645
    .line 646
    invoke-virtual {v0, v2}, Lׅ/jq;->B(Lׅ/r71;)Z

    .line 647
    .line 648
    .line 649
    move-result v3

    .line 650
    if-nez v3, :cond_1b

    .line 651
    .line 652
    const/4 v10, 0x0

    .line 653
    goto :goto_12

    .line 654
    :cond_1b
    invoke-virtual {v0, v2}, Lׅ/jq;->В(Lׅ/r71;)I

    .line 655
    .line 656
    .line 657
    move-result v3

    .line 658
    const/high16 v4, 0x10000

    .line 659
    .line 660
    and-int/2addr v4, v3

    .line 661
    if-eqz v4, :cond_1c

    .line 662
    .line 663
    const/4 v11, 0x1

    .line 664
    goto :goto_11

    .line 665
    :cond_1c
    const/4 v11, 0x0

    .line 666
    :goto_11
    invoke-virtual {v0, v2, v10, v3, v11}, Lׅ/jq;->A(Lׅ/r71;IIZ)[Lcom/maxmpz/dsp/data/Band;

    .line 667
    .line 668
    .line 669
    move-result-object v10

    .line 670
    :goto_12
    const/4 v11, 0x1

    .line 671
    goto :goto_13

    .line 672
    :cond_1d
    const/4 v10, 0x0

    .line 673
    const/4 v11, 0x0

    .line 674
    :goto_13
    if-eqz v11, :cond_21

    .line 675
    .line 676
    invoke-virtual {v15, v10}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->P([Lcom/maxmpz/dsp/data/Band;)V

    .line 677
    .line 678
    .line 679
    invoke-virtual {v15, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 680
    .line 681
    .line 682
    goto :goto_15

    .line 683
    :cond_1e
    const/4 v0, 0x2

    .line 684
    invoke-interface {v4, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 685
    .line 686
    .line 687
    move-result-object v2

    .line 688
    if-eqz v2, :cond_1f

    .line 689
    .line 690
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 691
    .line 692
    .line 693
    move-result v0

    .line 694
    if-nez v0, :cond_20

    .line 695
    .line 696
    :cond_1f
    const/4 v2, 0x0

    .line 697
    goto :goto_14

    .line 698
    :cond_20
    invoke-virtual {v15}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 699
    .line 700
    .line 701
    move-result-object v0

    .line 702
    invoke-virtual {v2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 703
    .line 704
    .line 705
    move-result v0

    .line 706
    if-nez v0, :cond_21

    .line 707
    .line 708
    :try_start_1
    invoke-static {v2}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->X(Ljava/lang/String;)[[F

    .line 709
    .line 710
    .line 711
    move-result-object v0

    .line 712
    if-eqz v0, :cond_21

    .line 713
    .line 714
    const/16 v16, 0x0

    .line 715
    .line 716
    aget-object v3, v0, v16

    .line 717
    .line 718
    aget-object v0, v0, v13

    .line 719
    .line 720
    invoke-virtual {v15, v3, v0}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->p([F[F)V

    .line 721
    .line 722
    .line 723
    invoke-virtual {v15, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 724
    .line 725
    .line 726
    goto :goto_15

    .line 727
    :catchall_0
    move-exception v0

    .line 728
    const-string v3, "data="

    .line 729
    .line 730
    invoke-virtual {v3, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 731
    .line 732
    .line 733
    move-result-object v2

    .line 734
    const-string v3, "EqPresetPopupListLayout"

    .line 735
    .line 736
    invoke-static {v3, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 737
    .line 738
    .line 739
    const-string v0, ""

    .line 740
    .line 741
    invoke-virtual {v15, v0}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 742
    .line 743
    .line 744
    goto :goto_15

    .line 745
    :goto_14
    invoke-virtual {v15, v2}, Lcom/maxmpz/widget/player/FrequencyResponseScroller;->P([Lcom/maxmpz/dsp/data/Band;)V

    .line 746
    .line 747
    .line 748
    invoke-virtual {v15, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 749
    .line 750
    .line 751
    :cond_21
    :goto_15
    return-void

    .line 752
    :cond_22
    new-instance v0, Ljava/lang/AssertionError;

    .line 753
    .line 754
    iget v2, v1, Lׅ/a61;->x:I

    .line 755
    .line 756
    const-string v3, "pos="

    .line 757
    .line 758
    const-string v4, " count="

    .line 759
    .line 760
    invoke-static {v7, v3, v2, v4}, Lׅ/cz0;->H(ILjava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 761
    .line 762
    .line 763
    move-result-object v2

    .line 764
    invoke-direct {v0, v2}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 765
    .line 766
    .line 767
    throw v0
.end method

.method public final с()Lׅ/kl0;
    .locals 15

    .line 1
    iget-object v0, p0, Lׅ/c4;->P:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroid/content/Context;

    .line 4
    .line 5
    const v1, 0x7f0d0033

    .line 6
    .line 7
    .line 8
    invoke-static {v0, v1}, Lcom/maxmpz/widget/StateBusHelper;->fromContextMainThOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const v1, 0x7f0d00a2

    .line 13
    .line 14
    .line 15
    invoke-interface {v0, v1}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lׅ/m22;

    .line 20
    .line 21
    iget-object v1, p0, Lׅ/b00;->a:[Ljava/lang/String;

    .line 22
    .line 23
    if-nez v1, :cond_0

    .line 24
    .line 25
    sget-object v1, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->Y0:[Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v1}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    check-cast v1, [Ljava/lang/String;

    .line 32
    .line 33
    iput-object v1, p0, Lׅ/b00;->a:[Ljava/lang/String;

    .line 34
    .line 35
    :cond_0
    move-object v5, v1

    .line 36
    const/16 v1, 0xa

    .line 37
    .line 38
    const-wide/16 v2, 0x0

    .line 39
    .line 40
    if-eqz v0, :cond_1

    .line 41
    .line 42
    invoke-virtual {v0}, Lׅ/m22;->P()Z

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    if-eqz v4, :cond_1

    .line 47
    .line 48
    iget-wide v6, v0, Lׅ/m22;->В:J

    .line 49
    .line 50
    const-string v0, "eq_preset_songs.file_id"

    .line 51
    .line 52
    aput-object v0, v5, v1

    .line 53
    .line 54
    move-wide v9, v6

    .line 55
    goto :goto_0

    .line 56
    :cond_1
    const-string v0, "0"

    .line 57
    .line 58
    aput-object v0, v5, v1

    .line 59
    .line 60
    move-wide v9, v2

    .line 61
    :goto_0
    iget-object v0, p0, Lׅ/cd;->о:Lׅ/bf1;

    .line 62
    .line 63
    invoke-virtual {v0}, Lׅ/bf1;->getEqPresets()Lׅ/be1;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    iget-object v4, v1, Lׅ/be1;->P:[Lׅ/ai1;

    .line 68
    .line 69
    iget-object v1, p0, Lׅ/b00;->f:Lcom/maxmpz/widget/player/EqPresetPopupListLayout;

    .line 70
    .line 71
    iget-boolean v6, v1, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->R0:Z

    .line 72
    .line 73
    const-string v7, ""

    .line 74
    .line 75
    if-eqz v6, :cond_2

    .line 76
    .line 77
    iget-object v8, v1, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->T0:Ljava/lang/String;

    .line 78
    .line 79
    if-nez v8, :cond_3

    .line 80
    .line 81
    move-object v8, v7

    .line 82
    goto :goto_1

    .line 83
    :cond_2
    sget-object v8, Lׅ/n20;->Р:Lׅ/yx1;

    .line 84
    .line 85
    iget-object v8, v8, Lׅ/zx1;->А:Ljava/lang/String;

    .line 86
    .line 87
    :cond_3
    :goto_1
    if-eqz v6, :cond_5

    .line 88
    .line 89
    iget-object v6, v1, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->U0:Ljava/lang/String;

    .line 90
    .line 91
    if-nez v6, :cond_4

    .line 92
    .line 93
    goto :goto_2

    .line 94
    :cond_4
    move-object v7, v6

    .line 95
    goto :goto_2

    .line 96
    :cond_5
    sget-object v6, Lׅ/n20;->P:Lׅ/yx1;

    .line 97
    .line 98
    iget-object v7, v6, Lׅ/zx1;->А:Ljava/lang/String;

    .line 99
    .line 100
    :goto_2
    iget-boolean v6, v1, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->O0:Z

    .line 101
    .line 102
    if-eqz v6, :cond_6

    .line 103
    .line 104
    iput-wide v2, p0, Lׅ/cd;->o:J

    .line 105
    .line 106
    const/4 v6, -0x1

    .line 107
    :goto_3
    move-wide v11, v2

    .line 108
    goto :goto_4

    .line 109
    :cond_6
    iget-object v6, v1, Lׅ/fq;->H0:Lcom/maxmpz/widget/StateBus;

    .line 110
    .line 111
    const v11, 0x7f0d0557

    .line 112
    .line 113
    .line 114
    invoke-interface {v6, v11}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 115
    .line 116
    .line 117
    move-result v6

    .line 118
    iget-object v11, v1, Lׅ/fq;->H0:Lcom/maxmpz/widget/StateBus;

    .line 119
    .line 120
    const v12, 0x7f0d0119

    .line 121
    .line 122
    .line 123
    invoke-interface {v11, v12}, Lcom/maxmpz/widget/StateBus;->getLongState(I)J

    .line 124
    .line 125
    .line 126
    move-result-wide v11

    .line 127
    iput-wide v11, p0, Lׅ/cd;->o:J

    .line 128
    .line 129
    goto :goto_3

    .line 130
    :goto_4
    new-instance v2, Lׅ/h00;

    .line 131
    .line 132
    invoke-virtual {v0}, Lׅ/bf1;->getEqPresets()Lׅ/be1;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    invoke-virtual {v0}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 137
    .line 138
    .line 139
    move-result-object v3

    .line 140
    move v0, v6

    .line 141
    move-object v6, v8

    .line 142
    iget-boolean v8, v1, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->R0:Z

    .line 143
    .line 144
    const/16 v13, 0x14

    .line 145
    .line 146
    if-ne v0, v13, :cond_7

    .line 147
    .line 148
    iget-wide v11, p0, Lׅ/cd;->o:J

    .line 149
    .line 150
    :cond_7
    iget v13, v1, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->P0:I

    .line 151
    .line 152
    iget-object v14, v1, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->Q0:Ljava/lang/String;

    .line 153
    .line 154
    invoke-direct/range {v2 .. v14}, Lׅ/h00;-><init>(Landroid/net/Uri;[Lׅ/ai1;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJJILjava/lang/String;)V

    .line 155
    .line 156
    .line 157
    return-object v2
.end method
