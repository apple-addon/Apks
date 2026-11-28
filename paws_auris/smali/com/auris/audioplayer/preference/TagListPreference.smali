.class public Lcom/auris/audioplayer/preference/TagListPreference;
.super Lcom/auris/audioplayer/preference/PrefBase;
.source "_"

# interfaces
.implements Lׅ/p81;
.implements Lׅ/mz1;
.implements Lׅ/m81;
.implements Lׅ/n81;


# instance fields
.field public C:[Ljava/lang/CharSequence;

.field public final synthetic H:Lׅ/i81;

.field public final O:I

.field public P:Z

.field public final a:I

.field public b:I

.field public c:Lcom/auris/audioplayer/preference/Tags;

.field public final d:Ljava/util/LinkedHashSet;

.field public e:Ljava/lang/String;

.field public o:[Ljava/lang/String;

.field public p:[Landroid/graphics/drawable/Drawable;

.field public О:[I

.field public final Р:Lׅ/r81;

.field public final С:I

.field public о:[I

.field public р:[Ljava/lang/CharSequence;

.field public с:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 12

    .line 1
    const/4 v4, 0x4

    .line 2
    const/4 v5, 0x0

    .line 3
    const/4 v3, 0x0

    .line 4
    move-object v0, p0

    .line 5
    move-object v1, p1

    .line 6
    move-object v2, p2

    .line 7
    invoke-direct/range {v0 .. v5}, Lcom/auris/audioplayer/preference/PrefBase;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 8
    .line 9
    .line 10
    new-instance p1, Lׅ/i81;

    .line 11
    .line 12
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object p1, v0, Lcom/auris/audioplayer/preference/TagListPreference;->H:Lׅ/i81;

    .line 16
    .line 17
    const/4 p1, 0x1

    .line 18
    iput-boolean p1, v0, Lcom/auris/audioplayer/preference/TagListPreference;->P:Z

    .line 19
    .line 20
    const/4 p2, 0x0

    .line 21
    new-array v3, p2, [Ljava/lang/CharSequence;

    .line 22
    .line 23
    iput-object v3, v0, Lcom/auris/audioplayer/preference/TagListPreference;->р:[Ljava/lang/CharSequence;

    .line 24
    .line 25
    sget-object v3, Lׅ/rx1;->x:[I

    .line 26
    .line 27
    iput-object v3, v0, Lcom/auris/audioplayer/preference/TagListPreference;->о:[I

    .line 28
    .line 29
    sget-object v4, Lׅ/rx1;->y:[Ljava/lang/String;

    .line 30
    .line 31
    iput-object v4, v0, Lcom/auris/audioplayer/preference/TagListPreference;->o:[Ljava/lang/String;

    .line 32
    .line 33
    new-instance v5, Ljava/util/LinkedHashSet;

    .line 34
    .line 35
    invoke-direct {v5}, Ljava/util/LinkedHashSet;-><init>()V

    .line 36
    .line 37
    .line 38
    iput-object v5, v0, Lcom/auris/audioplayer/preference/TagListPreference;->d:Ljava/util/LinkedHashSet;

    .line 39
    .line 40
    invoke-virtual {p0, p0}, Lcom/auris/audioplayer/preference/TagListPreference;->setPrefForAnimHelper(Lcom/auris/audioplayer/preference/PrefBase;)V

    .line 41
    .line 42
    .line 43
    sget-object v5, Lׅ/wa1;->D0:[I

    .line 44
    .line 45
    invoke-virtual {v1, v2, v5, p2, p2}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    invoke-virtual {v5, p2}, Landroid/content/res/TypedArray;->getTextArray(I)[Ljava/lang/CharSequence;

    .line 50
    .line 51
    .line 52
    move-result-object v6

    .line 53
    if-nez v6, :cond_0

    .line 54
    .line 55
    new-array v6, p2, [Ljava/lang/CharSequence;

    .line 56
    .line 57
    :cond_0
    invoke-virtual {p0, v6}, Lcom/auris/audioplayer/preference/TagListPreference;->setEntries([Ljava/lang/CharSequence;)V

    .line 58
    .line 59
    .line 60
    const/4 v6, 0x5

    .line 61
    iget v7, v0, Lcom/auris/audioplayer/preference/TagListPreference;->a:I

    .line 62
    .line 63
    invoke-virtual {v5, v6, v7}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 64
    .line 65
    .line 66
    move-result v6

    .line 67
    iput v6, v0, Lcom/auris/audioplayer/preference/TagListPreference;->a:I

    .line 68
    .line 69
    invoke-virtual {v5, p1, p2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 70
    .line 71
    .line 72
    move-result v7

    .line 73
    invoke-virtual {p0}, Lcom/auris/audioplayer/preference/TagListPreference;->isStringSelectType()Z

    .line 74
    .line 75
    .line 76
    move-result v8

    .line 77
    if-eqz v8, :cond_2

    .line 78
    .line 79
    if-eqz v7, :cond_1

    .line 80
    .line 81
    invoke-virtual {v5}, Landroid/content/res/TypedArray;->getResources()Landroid/content/res/Resources;

    .line 82
    .line 83
    .line 84
    move-result-object v4

    .line 85
    invoke-virtual {v4, v7}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v4

    .line 89
    :cond_1
    invoke-virtual {p0, v4}, Lcom/auris/audioplayer/preference/TagListPreference;->setStringValues([Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {p0, v3}, Lcom/auris/audioplayer/preference/TagListPreference;->setValues([I)V

    .line 93
    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_2
    invoke-virtual {p0}, Lcom/auris/audioplayer/preference/TagListPreference;->isIntSelectType()Z

    .line 97
    .line 98
    .line 99
    move-result v8

    .line 100
    if-eqz v8, :cond_5

    .line 101
    .line 102
    if-eqz v7, :cond_3

    .line 103
    .line 104
    invoke-virtual {v5}, Landroid/content/res/TypedArray;->getResources()Landroid/content/res/Resources;

    .line 105
    .line 106
    .line 107
    move-result-object v3

    .line 108
    invoke-virtual {v3, v7}, Landroid/content/res/Resources;->getIntArray(I)[I

    .line 109
    .line 110
    .line 111
    move-result-object v3

    .line 112
    :cond_3
    invoke-virtual {p0, v3}, Lcom/auris/audioplayer/preference/TagListPreference;->setValues([I)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {p0, v4}, Lcom/auris/audioplayer/preference/TagListPreference;->setStringValues([Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    :goto_0
    const/4 v3, 0x2

    .line 119
    invoke-virtual {v5, v3, p2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 120
    .line 121
    .line 122
    move-result v3

    .line 123
    if-eqz v3, :cond_4

    .line 124
    .line 125
    invoke-virtual {v5}, Landroid/content/res/TypedArray;->getResources()Landroid/content/res/Resources;

    .line 126
    .line 127
    .line 128
    move-result-object v4

    .line 129
    invoke-virtual {v4, v3}, Landroid/content/res/Resources;->getTextArray(I)[Ljava/lang/CharSequence;

    .line 130
    .line 131
    .line 132
    move-result-object v3

    .line 133
    goto :goto_1

    .line 134
    :cond_4
    const/4 v3, 0x0

    .line 135
    :goto_1
    invoke-virtual {p0, v3}, Lcom/auris/audioplayer/preference/TagListPreference;->setSummaries([Ljava/lang/CharSequence;)V

    .line 136
    .line 137
    .line 138
    const/4 v3, 0x4

    .line 139
    invoke-virtual {v5, v3, p2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 140
    .line 141
    .line 142
    move-result v3

    .line 143
    iput v3, v0, Lcom/auris/audioplayer/preference/TagListPreference;->O:I

    .line 144
    .line 145
    const/4 v3, 0x3

    .line 146
    invoke-virtual {v5, v3, p2}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 147
    .line 148
    .line 149
    move-result p2

    .line 150
    iput p2, v0, Lcom/auris/audioplayer/preference/TagListPreference;->С:I

    .line 151
    .line 152
    invoke-virtual {v5}, Landroid/content/res/TypedArray;->recycle()V

    .line 153
    .line 154
    .line 155
    new-instance v6, Lׅ/r81;

    .line 156
    .line 157
    invoke-super {p0}, Landroid/preference/Preference;->getSummary()Ljava/lang/CharSequence;

    .line 158
    .line 159
    .line 160
    move-result-object v10

    .line 161
    const/4 v11, 0x0

    .line 162
    move-object v9, v0

    .line 163
    move-object v7, v1

    .line 164
    move-object v8, v2

    .line 165
    invoke-direct/range {v6 .. v11}, Lׅ/r81;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;Landroid/preference/Preference;Ljava/lang/CharSequence;Z)V

    .line 166
    .line 167
    .line 168
    iput-object v6, v0, Lcom/auris/audioplayer/preference/TagListPreference;->Р:Lׅ/r81;

    .line 169
    .line 170
    const p2, 0x7f04012d

    .line 171
    .line 172
    .line 173
    invoke-virtual {p0, p2}, Landroid/preference/Preference;->setLayoutResource(I)V

    .line 174
    .line 175
    .line 176
    invoke-static {p0, p1}, Lׅ/hg0;->H(Landroid/preference/Preference;Z)V

    .line 177
    .line 178
    .line 179
    return-void

    .line 180
    :cond_5
    new-instance p1, Ljava/lang/AssertionError;

    .line 181
    .line 182
    invoke-direct {p1, v6}, Ljava/lang/AssertionError;-><init>(I)V

    .line 183
    .line 184
    .line 185
    throw p1
.end method

.method public static Х(Ljava/lang/String;Ljava/util/LinkedHashSet;)V
    .locals 7

    .line 1
    invoke-interface {p1}, Ljava/util/Set;->clear()V

    .line 2
    .line 3
    .line 4
    if-eqz p0, :cond_8

    .line 5
    .line 6
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    goto/16 :goto_4

    .line 13
    .line 14
    :cond_0
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    goto/16 :goto_4

    .line 21
    .line 22
    :cond_1
    const/4 v0, 0x0

    .line 23
    invoke-static {v0, p0}, Lcom/auris/utils/ParseUtils;->X(ILjava/lang/String;)I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    :cond_2
    :goto_0
    add-int/lit8 v2, v0, 0x1

    .line 28
    .line 29
    const v3, 0x7ffffffe

    .line 30
    .line 31
    .line 32
    const v4, 0x7fffffff

    .line 33
    .line 34
    .line 35
    if-ge v2, v4, :cond_5

    .line 36
    .line 37
    const/16 v5, 0x2c

    .line 38
    .line 39
    invoke-virtual {p0, v5, v1}, Ljava/lang/String;->indexOf(II)I

    .line 40
    .line 41
    .line 42
    move-result v5

    .line 43
    const/4 v6, -0x1

    .line 44
    if-eq v5, v6, :cond_5

    .line 45
    .line 46
    move v4, v5

    .line 47
    :goto_1
    if-le v4, v1, :cond_3

    .line 48
    .line 49
    add-int/lit8 v6, v4, -0x1

    .line 50
    .line 51
    invoke-virtual {p0, v6}, Ljava/lang/String;->charAt(I)C

    .line 52
    .line 53
    .line 54
    move-result v6

    .line 55
    invoke-static {v6}, Ljava/lang/Character;->isWhitespace(C)Z

    .line 56
    .line 57
    .line 58
    move-result v6

    .line 59
    if-eqz v6, :cond_3

    .line 60
    .line 61
    add-int/lit8 v4, v4, -0x1

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_3
    if-gt v4, v1, :cond_4

    .line 65
    .line 66
    goto :goto_2

    .line 67
    :cond_4
    invoke-virtual {p0, v1, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-interface {p1, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move v0, v2

    .line 75
    :goto_2
    add-int/lit8 v1, v5, 0x1

    .line 76
    .line 77
    if-ge v0, v3, :cond_2

    .line 78
    .line 79
    invoke-static {v1, p0}, Lcom/auris/utils/ParseUtils;->X(ILjava/lang/String;)I

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    goto :goto_0

    .line 84
    :cond_5
    if-ge v0, v4, :cond_8

    .line 85
    .line 86
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    if-lt v1, v2, :cond_6

    .line 91
    .line 92
    goto :goto_4

    .line 93
    :cond_6
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 94
    .line 95
    .line 96
    move-result v2

    .line 97
    if-ge v0, v3, :cond_7

    .line 98
    .line 99
    :goto_3
    if-le v2, v1, :cond_7

    .line 100
    .line 101
    add-int/lit8 v0, v2, -0x1

    .line 102
    .line 103
    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    invoke-static {v0}, Ljava/lang/Character;->isWhitespace(C)Z

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    if-eqz v0, :cond_7

    .line 112
    .line 113
    add-int/lit8 v2, v2, -0x1

    .line 114
    .line 115
    goto :goto_3

    .line 116
    :cond_7
    invoke-virtual {p0, v1, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    invoke-interface {p1, p0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    :cond_8
    :goto_4
    return-void
.end method


# virtual methods
.method public final A(I)Ljava/lang/CharSequence;
    .locals 4

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    :try_start_0
    iget-object v1, p0, Lcom/auris/audioplayer/preference/TagListPreference;->C:[Ljava/lang/CharSequence;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v1, :cond_2

    .line 7
    .line 8
    invoke-static {p1, v1}, Lkotlin/collections/ArraysKt;->Р(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v3

    .line 12
    check-cast v3, Ljava/lang/CharSequence;

    .line 13
    .line 14
    if-eqz v3, :cond_2

    .line 15
    .line 16
    invoke-static {v3}, Lcom/auris/utils/TUtils;->x(Ljava/lang/CharSequence;)Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_1

    .line 21
    .line 22
    iget-object v2, p0, Lcom/auris/audioplayer/preference/TagListPreference;->р:[Ljava/lang/CharSequence;

    .line 23
    .line 24
    if-ltz p1, :cond_0

    .line 25
    .line 26
    array-length v3, v2

    .line 27
    if-ge p1, v3, :cond_0

    .line 28
    .line 29
    aget-object v2, v2, p1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :catchall_0
    move-exception p1

    .line 33
    goto :goto_1

    .line 34
    :cond_0
    move-object v2, v0

    .line 35
    :goto_0
    aget-object p1, v1, p1

    .line 36
    .line 37
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-static {v2, p1}, Lcom/auris/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    return-object p1

    .line 46
    :cond_1
    return-object v3

    .line 47
    :cond_2
    return-object v2

    .line 48
    :goto_1
    const-string v1, "TagListPreference"

    .line 49
    .line 50
    invoke-static {v1, v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 51
    .line 52
    .line 53
    const-string p1, "BAD TRANSLATION"

    .line 54
    .line 55
    return-object p1
.end method

.method public final X()V
    .locals 5

    .line 1
    iget-boolean v0, p0, Lcom/auris/audioplayer/preference/TagListPreference;->с:Z

    .line 2
    .line 3
    if-eqz v0, :cond_6

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auris/audioplayer/preference/TagListPreference;->C:[Ljava/lang/CharSequence;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_3

    .line 10
    :cond_0
    iget v0, p0, Lcom/auris/audioplayer/preference/TagListPreference;->a:I

    .line 11
    .line 12
    if-eqz v0, :cond_2

    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    if-eq v0, v1, :cond_2

    .line 16
    .line 17
    const/4 v1, 0x4

    .line 18
    if-eq v0, v1, :cond_1

    .line 19
    .line 20
    goto :goto_3

    .line 21
    :cond_1
    iget-object v0, p0, Lcom/auris/audioplayer/preference/TagListPreference;->e:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {p0, v0}, Lcom/auris/audioplayer/preference/TagListPreference;->x(Ljava/lang/String;)I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    invoke-virtual {p0, v0}, Lcom/auris/audioplayer/preference/TagListPreference;->A(I)Ljava/lang/CharSequence;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    goto :goto_2

    .line 32
    :cond_2
    iget v0, p0, Lcom/auris/audioplayer/preference/TagListPreference;->b:I

    .line 33
    .line 34
    iget-object v1, p0, Lcom/auris/audioplayer/preference/TagListPreference;->о:[I

    .line 35
    .line 36
    array-length v2, v1

    .line 37
    if-nez v2, :cond_3

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_3
    array-length v2, v1

    .line 41
    const/4 v3, 0x0

    .line 42
    :goto_0
    if-ge v3, v2, :cond_5

    .line 43
    .line 44
    aget v4, v1, v3

    .line 45
    .line 46
    if-ne v0, v4, :cond_4

    .line 47
    .line 48
    move v0, v3

    .line 49
    goto :goto_1

    .line 50
    :cond_4
    add-int/lit8 v3, v3, 0x1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_5
    const/4 v0, -0x1

    .line 54
    :goto_1
    invoke-virtual {p0, v0}, Lcom/auris/audioplayer/preference/TagListPreference;->A(I)Ljava/lang/CharSequence;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    :goto_2
    invoke-virtual {p0, v0}, Lcom/auris/audioplayer/preference/TagListPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 59
    .line 60
    .line 61
    :cond_6
    :goto_3
    return-void
.end method

.method public animateAppearanceOnceOnBind()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/preference/TagListPreference;->H:Lׅ/i81;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/i81;->animateAppearanceOnceOnBind()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public animateRemoval(Lkotlin/jvm/functions/Function0;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/preference/TagListPreference;->H:Lׅ/i81;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1, v1, p1}, Lׅ/i81;->В(IZLkotlin/jvm/functions/Function0;)Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    return p1
.end method

.method public animateResizeToInitialHeight(Lkotlin/jvm/functions/Function0;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/preference/TagListPreference;->H:Lׅ/i81;

    .line 2
    .line 3
    iget v1, v0, Lׅ/i81;->H:I

    .line 4
    .line 5
    if-nez v1, :cond_1

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void

    .line 13
    :cond_1
    const/4 v2, 0x0

    .line 14
    invoke-virtual {v0, v1, v2, p1}, Lׅ/i81;->В(IZLkotlin/jvm/functions/Function0;)Z

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public animateSizeChangeOnBind()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/preference/TagListPreference;->H:Lׅ/i81;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/i81;->animateSizeChangeOnBind()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public calcThrottleTimeDelayMs(I)J
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/preference/TagListPreference;->H:Lׅ/i81;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/i81;->B(I)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public cancelAllAnims()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/preference/TagListPreference;->H:Lׅ/i81;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput v1, v0, Lׅ/i81;->A:I

    .line 5
    .line 6
    const/4 v2, 0x1

    .line 7
    iput-boolean v2, v0, Lׅ/i81;->P:Z

    .line 8
    .line 9
    iget-object v2, v0, Lׅ/i81;->X:Lׅ/h5;

    .line 10
    .line 11
    if-eqz v2, :cond_0

    .line 12
    .line 13
    invoke-virtual {v2}, Lׅ/h5;->H()V

    .line 14
    .line 15
    .line 16
    :cond_0
    iput v1, v0, Lׅ/i81;->x:I

    .line 17
    .line 18
    return-void
.end method

.method public cancelNextAnimateOnBind()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/preference/TagListPreference;->H:Lׅ/i81;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput v1, v0, Lׅ/i81;->A:I

    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic getDp(I)I
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lׅ/fw1;->В(Lׅ/sw;I)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public final getEntries()[Ljava/lang/CharSequence;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/preference/TagListPreference;->р:[Ljava/lang/CharSequence;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getIntValue()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auris/audioplayer/preference/TagListPreference;->b:I

    .line 2
    .line 3
    return v0
.end method

.method public getLastBoundValidView()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/preference/TagListPreference;->H:Lׅ/i81;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/i81;->А()Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final getPreferenceHelper()Lׅ/r81;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/preference/TagListPreference;->Р:Lׅ/r81;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getStringValue()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/preference/TagListPreference;->e:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getStringValues()[Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/preference/TagListPreference;->o:[Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getSummaries()[Ljava/lang/CharSequence;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/preference/TagListPreference;->C:[Ljava/lang/CharSequence;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSummary()Ljava/lang/CharSequence;
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lcom/auris/audioplayer/preference/TagListPreference;->Р:Lׅ/r81;

    .line 3
    .line 4
    if-eqz v1, :cond_5

    .line 5
    .line 6
    iget v2, p0, Lcom/auris/audioplayer/preference/TagListPreference;->a:I

    .line 7
    .line 8
    if-eqz v2, :cond_1

    .line 9
    .line 10
    const/4 v3, 0x1

    .line 11
    if-eq v2, v3, :cond_1

    .line 12
    .line 13
    const/4 v3, 0x4

    .line 14
    if-eq v2, v3, :cond_0

    .line 15
    .line 16
    goto :goto_2

    .line 17
    :cond_0
    iget-object v0, p0, Lcom/auris/audioplayer/preference/TagListPreference;->р:[Ljava/lang/CharSequence;

    .line 18
    .line 19
    iget-object v2, p0, Lcom/auris/audioplayer/preference/TagListPreference;->e:Ljava/lang/String;

    .line 20
    .line 21
    invoke-virtual {p0, v2}, Lcom/auris/audioplayer/preference/TagListPreference;->x(Ljava/lang/String;)I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    invoke-static {v2, v0}, Lkotlin/collections/ArraysKt;->Р(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Ljava/lang/CharSequence;

    .line 30
    .line 31
    goto :goto_2

    .line 32
    :cond_1
    iget-object v0, p0, Lcom/auris/audioplayer/preference/TagListPreference;->р:[Ljava/lang/CharSequence;

    .line 33
    .line 34
    iget v2, p0, Lcom/auris/audioplayer/preference/TagListPreference;->b:I

    .line 35
    .line 36
    iget-object v3, p0, Lcom/auris/audioplayer/preference/TagListPreference;->о:[I

    .line 37
    .line 38
    array-length v4, v3

    .line 39
    if-nez v4, :cond_2

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_2
    array-length v4, v3

    .line 43
    const/4 v5, 0x0

    .line 44
    :goto_0
    if-ge v5, v4, :cond_4

    .line 45
    .line 46
    aget v6, v3, v5

    .line 47
    .line 48
    if-ne v2, v6, :cond_3

    .line 49
    .line 50
    move v2, v5

    .line 51
    goto :goto_1

    .line 52
    :cond_3
    add-int/lit8 v5, v5, 0x1

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_4
    const/4 v2, -0x1

    .line 56
    :goto_1
    invoke-static {v2, v0}, Lkotlin/collections/ArraysKt;->Р(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    check-cast v0, Ljava/lang/CharSequence;

    .line 61
    .line 62
    :goto_2
    invoke-virtual {v1, v0}, Lׅ/r81;->А(Ljava/lang/Object;)Ljava/lang/CharSequence;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    :cond_5
    return-object v0
.end method

.method public getTitle()Ljava/lang/CharSequence;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/preference/TagListPreference;->Р:Lׅ/r81;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0}, Landroid/preference/Preference;->getTitle()Ljava/lang/CharSequence;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, Lׅ/r81;->A(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    return-object v0
.end method

.method public final getValue()Ljava/lang/Object;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auris/audioplayer/preference/TagListPreference;->isIntSelectType()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget v0, p0, Lcom/auris/audioplayer/preference/TagListPreference;->b:I

    .line 8
    .line 9
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0

    .line 14
    :cond_0
    invoke-virtual {p0}, Lcom/auris/audioplayer/preference/TagListPreference;->isSingleSelectType()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    iget-object v0, p0, Lcom/auris/audioplayer/preference/TagListPreference;->e:Ljava/lang/String;

    .line 21
    .line 22
    return-object v0

    .line 23
    :cond_1
    new-instance v0, Ljava/lang/AssertionError;

    .line 24
    .line 25
    iget v1, p0, Lcom/auris/audioplayer/preference/TagListPreference;->a:I

    .line 26
    .line 27
    invoke-direct {v0, v1}, Ljava/lang/AssertionError;-><init>(I)V

    .line 28
    .line 29
    .line 30
    throw v0
.end method

.method public final getValues()[I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/preference/TagListPreference;->о:[I

    .line 2
    .line 3
    return-object v0
.end method

.method public isAimatingRemoval()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/preference/TagListPreference;->H:Lׅ/i81;

    .line 2
    .line 3
    iget-boolean v0, v0, Lׅ/i81;->р:Z

    .line 4
    .line 5
    return v0
.end method

.method public final isIntSelectType()Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    iget v1, p0, Lcom/auris/audioplayer/preference/TagListPreference;->a:I

    .line 3
    .line 4
    if-eqz v1, :cond_0

    .line 5
    .line 6
    if-eq v1, v0, :cond_0

    .line 7
    .line 8
    const/4 v2, 0x3

    .line 9
    if-eq v1, v2, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    :cond_0
    return v0
.end method

.method public final isMultiSelectType()Z
    .locals 2

    .line 1
    const/4 v0, 0x2

    .line 2
    iget v1, p0, Lcom/auris/audioplayer/preference/TagListPreference;->a:I

    .line 3
    .line 4
    if-eq v1, v0, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x3

    .line 7
    if-eq v1, v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    return v0

    .line 11
    :cond_0
    const/4 v0, 0x1

    .line 12
    return v0
.end method

.method public final isSingleSelectType()Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    iget v1, p0, Lcom/auris/audioplayer/preference/TagListPreference;->a:I

    .line 3
    .line 4
    if-eqz v1, :cond_0

    .line 5
    .line 6
    if-eq v1, v0, :cond_0

    .line 7
    .line 8
    const/4 v2, 0x4

    .line 9
    if-eq v1, v2, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    :cond_0
    return v0
.end method

.method public final isStringSelectType()Z
    .locals 2

    .line 1
    const/4 v0, 0x2

    .line 2
    iget v1, p0, Lcom/auris/audioplayer/preference/TagListPreference;->a:I

    .line 3
    .line 4
    if-eq v1, v0, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x4

    .line 7
    if-eq v1, v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    return v0

    .line 11
    :cond_0
    const/4 v0, 0x1

    .line 12
    return v0
.end method

.method public notifyChanged()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/preference/TagListPreference;->Р:Lׅ/r81;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    iput-object v1, v0, Lׅ/r81;->O:Landroid/text/SpannableStringBuilder;

    .line 7
    .line 8
    :cond_0
    invoke-super {p0}, Landroid/preference/Preference;->notifyChanged()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public notifyChanged2()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroid/preference/Preference;->notifyChanged()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic onActivityResume()V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onActivityStart()V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onActivityStop()V
    .locals 0

    .line 1
    return-void
.end method

.method public onBindView(Landroid/view/View;)V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-super/range {p0 .. p1}, Landroid/preference/Preference;->onBindView(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    iget-object v1, v0, Lcom/auris/audioplayer/preference/TagListPreference;->Р:Lׅ/r81;

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    const/4 v5, 0x1

    .line 11
    const/16 v6, 0x20

    .line 12
    .line 13
    const/4 v3, 0x0

    .line 14
    const/4 v4, 0x0

    .line 15
    move-object/from16 v2, p1

    .line 16
    .line 17
    invoke-static/range {v1 .. v6}, Lׅ/r81;->Х(Lׅ/r81;Landroid/view/View;Landroid/widget/TextView;Landroid/widget/TextView;ZI)Lׅ/q81;

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move-object/from16 v2, p1

    .line 22
    .line 23
    :goto_0
    invoke-virtual/range {p0 .. p1}, Lcom/auris/audioplayer/preference/TagListPreference;->onBindViewAnimHelper(Landroid/view/View;)V

    .line 24
    .line 25
    .line 26
    const-string v1, "null cannot be cast to non-null type com.auris.widget.base.FastLayout"

    .line 27
    .line 28
    invoke-static {v2, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    move-object v1, v2

    .line 32
    check-cast v1, Lcom/auris/widget/base/FastLayout;

    .line 33
    .line 34
    const v3, 0x7f0d0741

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1, v3}, Lcom/auris/widget/base/FastLayout;->k1(I)Landroid/view/View;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    check-cast v1, Lcom/auris/audioplayer/preference/Tags;

    .line 42
    .line 43
    invoke-virtual {v2, v3}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 48
    .line 49
    .line 50
    move-result v5

    .line 51
    invoke-virtual {v0}, Lcom/auris/audioplayer/preference/TagListPreference;->isMultiSelectType()Z

    .line 52
    .line 53
    .line 54
    move-result v6

    .line 55
    iget-boolean v7, v0, Lcom/auris/audioplayer/preference/TagListPreference;->P:Z

    .line 56
    .line 57
    const/4 v8, 0x0

    .line 58
    const/4 v9, 0x1

    .line 59
    if-nez v7, :cond_d

    .line 60
    .line 61
    iget-object v7, v0, Lcom/auris/audioplayer/preference/TagListPreference;->c:Lcom/auris/audioplayer/preference/Tags;

    .line 62
    .line 63
    if-ne v7, v1, :cond_d

    .line 64
    .line 65
    instance-of v7, v4, Ljava/lang/Integer;

    .line 66
    .line 67
    if-eqz v7, :cond_d

    .line 68
    .line 69
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 70
    .line 71
    .line 72
    move-result-object v7

    .line 73
    invoke-virtual {v4, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v4

    .line 77
    if-nez v4, :cond_1

    .line 78
    .line 79
    goto/16 :goto_6

    .line 80
    .line 81
    :cond_1
    if-eqz v6, :cond_3

    .line 82
    .line 83
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 84
    .line 85
    .line 86
    move-result v2

    .line 87
    const/4 v3, 0x0

    .line 88
    :goto_1
    if-ge v3, v2, :cond_b

    .line 89
    .line 90
    invoke-virtual {v1, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    invoke-virtual {v4}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v5

    .line 98
    instance-of v6, v5, Lׅ/nz1;

    .line 99
    .line 100
    if-eqz v6, :cond_2

    .line 101
    .line 102
    check-cast v5, Lׅ/nz1;

    .line 103
    .line 104
    check-cast v4, Lcom/auris/widget/base/FastCheckBox;

    .line 105
    .line 106
    iget v5, v5, Lׅ/nz1;->B:I

    .line 107
    .line 108
    invoke-virtual {v0, v5}, Lcom/auris/audioplayer/preference/TagListPreference;->х(I)Z

    .line 109
    .line 110
    .line 111
    move-result v5

    .line 112
    invoke-virtual {v4, v5, v8}, Lcom/auris/widget/base/FastCheckBox;->W(ZZ)V

    .line 113
    .line 114
    .line 115
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 116
    .line 117
    goto :goto_1

    .line 118
    :cond_3
    invoke-virtual {v0}, Lcom/auris/audioplayer/preference/TagListPreference;->isSingleSelectType()Z

    .line 119
    .line 120
    .line 121
    move-result v2

    .line 122
    iget v3, v0, Lcom/auris/audioplayer/preference/TagListPreference;->a:I

    .line 123
    .line 124
    if-eqz v2, :cond_c

    .line 125
    .line 126
    const/4 v2, -0x1

    .line 127
    if-eqz v3, :cond_5

    .line 128
    .line 129
    if-eq v3, v9, :cond_5

    .line 130
    .line 131
    const/4 v4, 0x4

    .line 132
    if-eq v3, v4, :cond_4

    .line 133
    .line 134
    goto :goto_3

    .line 135
    :cond_4
    iget-object v2, v0, Lcom/auris/audioplayer/preference/TagListPreference;->e:Ljava/lang/String;

    .line 136
    .line 137
    invoke-virtual {v0, v2}, Lcom/auris/audioplayer/preference/TagListPreference;->x(Ljava/lang/String;)I

    .line 138
    .line 139
    .line 140
    move-result v2

    .line 141
    goto :goto_3

    .line 142
    :cond_5
    iget v3, v0, Lcom/auris/audioplayer/preference/TagListPreference;->b:I

    .line 143
    .line 144
    iget-object v4, v0, Lcom/auris/audioplayer/preference/TagListPreference;->о:[I

    .line 145
    .line 146
    array-length v5, v4

    .line 147
    if-nez v5, :cond_6

    .line 148
    .line 149
    move v2, v3

    .line 150
    goto :goto_3

    .line 151
    :cond_6
    array-length v5, v4

    .line 152
    const/4 v6, 0x0

    .line 153
    :goto_2
    if-ge v6, v5, :cond_8

    .line 154
    .line 155
    aget v7, v4, v6

    .line 156
    .line 157
    if-ne v3, v7, :cond_7

    .line 158
    .line 159
    move v2, v6

    .line 160
    goto :goto_3

    .line 161
    :cond_7
    add-int/lit8 v6, v6, 0x1

    .line 162
    .line 163
    goto :goto_2

    .line 164
    :cond_8
    :goto_3
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 165
    .line 166
    .line 167
    move-result v3

    .line 168
    const/4 v4, 0x0

    .line 169
    :goto_4
    if-ge v4, v3, :cond_b

    .line 170
    .line 171
    invoke-virtual {v1, v4}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 172
    .line 173
    .line 174
    move-result-object v5

    .line 175
    invoke-virtual {v5}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object v6

    .line 179
    instance-of v7, v6, Lׅ/nz1;

    .line 180
    .line 181
    if-eqz v7, :cond_a

    .line 182
    .line 183
    check-cast v6, Lׅ/nz1;

    .line 184
    .line 185
    iget-boolean v7, v6, Lׅ/nz1;->В:Z

    .line 186
    .line 187
    if-nez v7, :cond_a

    .line 188
    .line 189
    check-cast v5, Lcom/auris/widget/base/FastCheckBox;

    .line 190
    .line 191
    iget v6, v6, Lׅ/nz1;->B:I

    .line 192
    .line 193
    if-ne v6, v2, :cond_9

    .line 194
    .line 195
    const/4 v6, 0x1

    .line 196
    goto :goto_5

    .line 197
    :cond_9
    const/4 v6, 0x0

    .line 198
    :goto_5
    invoke-virtual {v5, v6, v8}, Lcom/auris/widget/base/FastCheckBox;->W(ZZ)V

    .line 199
    .line 200
    .line 201
    :cond_a
    add-int/lit8 v4, v4, 0x1

    .line 202
    .line 203
    goto :goto_4

    .line 204
    :cond_b
    return-void

    .line 205
    :cond_c
    new-instance v1, Ljava/lang/AssertionError;

    .line 206
    .line 207
    invoke-direct {v1, v3}, Ljava/lang/AssertionError;-><init>(I)V

    .line 208
    .line 209
    .line 210
    throw v1

    .line 211
    :cond_d
    :goto_6
    iput-object v1, v0, Lcom/auris/audioplayer/preference/TagListPreference;->c:Lcom/auris/audioplayer/preference/Tags;

    .line 212
    .line 213
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 214
    .line 215
    .line 216
    move-result-object v4

    .line 217
    invoke-virtual {v2, v3, v4}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 218
    .line 219
    .line 220
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 221
    .line 222
    .line 223
    move-result v2

    .line 224
    new-instance v3, Ljava/util/ArrayList;

    .line 225
    .line 226
    invoke-direct {v3, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 227
    .line 228
    .line 229
    sub-int/2addr v2, v9

    .line 230
    :goto_7
    if-ltz v2, :cond_f

    .line 231
    .line 232
    invoke-virtual {v1, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 233
    .line 234
    .line 235
    move-result-object v4

    .line 236
    invoke-virtual {v4}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 237
    .line 238
    .line 239
    move-result-object v5

    .line 240
    instance-of v5, v5, Lׅ/nz1;

    .line 241
    .line 242
    if-eqz v5, :cond_e

    .line 243
    .line 244
    instance-of v5, v4, Lcom/auris/widget/base/FastCheckBox;

    .line 245
    .line 246
    if-eqz v5, :cond_e

    .line 247
    .line 248
    invoke-virtual {v1, v2, v9}, Landroid/view/ViewGroup;->removeViewsInLayout(II)V

    .line 249
    .line 250
    .line 251
    check-cast v4, Lcom/auris/widget/base/FastCheckBox;

    .line 252
    .line 253
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 254
    .line 255
    .line 256
    :cond_e
    add-int/lit8 v2, v2, -0x1

    .line 257
    .line 258
    goto :goto_7

    .line 259
    :cond_f
    invoke-virtual {v0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 260
    .line 261
    .line 262
    move-result-object v2

    .line 263
    iget-object v4, v0, Lcom/auris/audioplayer/preference/TagListPreference;->р:[Ljava/lang/CharSequence;

    .line 264
    .line 265
    array-length v5, v4

    .line 266
    const/4 v7, 0x0

    .line 267
    :goto_8
    if-ge v7, v5, :cond_1f

    .line 268
    .line 269
    iget-object v10, v0, Lcom/auris/audioplayer/preference/TagListPreference;->p:[Landroid/graphics/drawable/Drawable;

    .line 270
    .line 271
    const/4 v11, 0x0

    .line 272
    if-eqz v10, :cond_11

    .line 273
    .line 274
    array-length v12, v10

    .line 275
    if-ge v7, v12, :cond_11

    .line 276
    .line 277
    aget-object v10, v10, v7

    .line 278
    .line 279
    iget-object v12, v0, Lcom/auris/audioplayer/preference/TagListPreference;->О:[I

    .line 280
    .line 281
    if-eqz v12, :cond_10

    .line 282
    .line 283
    array-length v13, v12

    .line 284
    if-ge v7, v13, :cond_10

    .line 285
    .line 286
    aget v12, v12, v7

    .line 287
    .line 288
    move v13, v12

    .line 289
    move-object v12, v10

    .line 290
    const/4 v10, 0x0

    .line 291
    goto :goto_b

    .line 292
    :cond_10
    move-object v12, v10

    .line 293
    const/4 v10, 0x0

    .line 294
    :goto_9
    const/4 v13, 0x1

    .line 295
    goto :goto_b

    .line 296
    :cond_11
    iget v10, v0, Lcom/auris/audioplayer/preference/TagListPreference;->O:I

    .line 297
    .line 298
    if-eqz v10, :cond_12

    .line 299
    .line 300
    invoke-static {v2, v10, v7}, Lcom/auris/utils/AUtils;->D(Landroid/content/Context;II)I

    .line 301
    .line 302
    .line 303
    move-result v10

    .line 304
    goto :goto_a

    .line 305
    :cond_12
    const/4 v10, 0x0

    .line 306
    :goto_a
    move-object v12, v11

    .line 307
    goto :goto_9

    .line 308
    :goto_b
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    .line 309
    .line 310
    .line 311
    move-result v14

    .line 312
    if-nez v14, :cond_13

    .line 313
    .line 314
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 315
    .line 316
    .line 317
    move-result v14

    .line 318
    sub-int/2addr v14, v9

    .line 319
    invoke-virtual {v3, v14}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 320
    .line 321
    .line 322
    move-result-object v14

    .line 323
    check-cast v14, Lcom/auris/widget/base/FastCheckBox;

    .line 324
    .line 325
    goto :goto_c

    .line 326
    :cond_13
    move-object v14, v11

    .line 327
    :goto_c
    aget-object v15, v4, v7

    .line 328
    .line 329
    if-eqz v15, :cond_14

    .line 330
    .line 331
    invoke-virtual {v15}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 332
    .line 333
    .line 334
    move-result-object v15

    .line 335
    if-nez v15, :cond_15

    .line 336
    .line 337
    :cond_14
    const-string v15, ""

    .line 338
    .line 339
    :cond_15
    invoke-virtual {v0, v7}, Lcom/auris/audioplayer/preference/TagListPreference;->х(I)Z

    .line 340
    .line 341
    .line 342
    move-result v16

    .line 343
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 344
    .line 345
    .line 346
    move-result-object v9

    .line 347
    const v8, 0x7f0e0633

    .line 348
    .line 349
    .line 350
    if-eqz v14, :cond_16

    .line 351
    .line 352
    move-object/from16 p1, v2

    .line 353
    .line 354
    move-object/from16 v17, v3

    .line 355
    .line 356
    move-object v2, v14

    .line 357
    goto :goto_d

    .line 358
    :cond_16
    move-object/from16 p1, v2

    .line 359
    .line 360
    new-instance v2, Lcom/auris/widget/base/FastCheckBox;

    .line 361
    .line 362
    move-object/from16 v17, v3

    .line 363
    .line 364
    const/4 v3, 0x0

    .line 365
    invoke-direct {v2, v9, v11, v3, v8}, Lcom/auris/widget/base/FastCheckBox;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 366
    .line 367
    .line 368
    :goto_d
    invoke-virtual {v2, v15}, Lcom/auris/widget/base/FastTextView;->Q(Ljava/lang/String;)V

    .line 369
    .line 370
    .line 371
    iput-object v1, v2, Lcom/auris/widget/base/FastCheckBox;->y0:Ljava/lang/Object;

    .line 372
    .line 373
    invoke-virtual {v2}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 374
    .line 375
    .line 376
    move-result-object v3

    .line 377
    instance-of v15, v3, Lׅ/nz1;

    .line 378
    .line 379
    if-eqz v15, :cond_17

    .line 380
    .line 381
    check-cast v3, Lׅ/nz1;

    .line 382
    .line 383
    goto :goto_e

    .line 384
    :cond_17
    new-instance v3, Lׅ/nz1;

    .line 385
    .line 386
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 387
    .line 388
    .line 389
    invoke-virtual {v2, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 390
    .line 391
    .line 392
    :goto_e
    iput v7, v3, Lׅ/nz1;->B:I

    .line 393
    .line 394
    iput-boolean v6, v3, Lׅ/nz1;->В:Z

    .line 395
    .line 396
    const/4 v3, 0x1

    .line 397
    if-eq v13, v3, :cond_19

    .line 398
    .line 399
    if-nez v13, :cond_18

    .line 400
    .line 401
    move-object v3, v11

    .line 402
    goto :goto_f

    .line 403
    :cond_18
    invoke-static {v13}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 404
    .line 405
    .line 406
    move-result-object v3

    .line 407
    :goto_f
    iput-object v3, v2, Lcom/auris/widget/base/FastTextView;->C:Landroid/content/res/ColorStateList;

    .line 408
    .line 409
    :cond_19
    if-eqz v12, :cond_1a

    .line 410
    .line 411
    const/4 v3, 0x0

    .line 412
    invoke-virtual {v2, v12, v3}, Lcom/auris/widget/base/FastTextView;->z(Landroid/graphics/drawable/Drawable;I)V

    .line 413
    .line 414
    .line 415
    goto :goto_10

    .line 416
    :cond_1a
    const/4 v3, 0x0

    .line 417
    if-eqz v10, :cond_1b

    .line 418
    .line 419
    invoke-virtual {v2, v10}, Lcom/auris/widget/base/FastTextView;->E(I)V

    .line 420
    .line 421
    .line 422
    goto :goto_10

    .line 423
    :cond_1b
    if-eqz v14, :cond_1c

    .line 424
    .line 425
    invoke-virtual {v2, v11, v3}, Lcom/auris/widget/base/FastTextView;->z(Landroid/graphics/drawable/Drawable;I)V

    .line 426
    .line 427
    .line 428
    :cond_1c
    :goto_10
    if-eqz v16, :cond_1d

    .line 429
    .line 430
    const/4 v10, 0x1

    .line 431
    invoke-virtual {v2, v10, v3}, Lcom/auris/widget/base/FastCheckBox;->W(ZZ)V

    .line 432
    .line 433
    .line 434
    goto :goto_11

    .line 435
    :cond_1d
    const/4 v10, 0x1

    .line 436
    if-eqz v14, :cond_1e

    .line 437
    .line 438
    invoke-virtual {v2, v3, v3}, Lcom/auris/widget/base/FastCheckBox;->W(ZZ)V

    .line 439
    .line 440
    .line 441
    :cond_1e
    :goto_11
    invoke-virtual {v1}, Landroid/view/View;->isEnabled()Z

    .line 442
    .line 443
    .line 444
    move-result v12

    .line 445
    invoke-virtual {v2, v12}, Lcom/auris/widget/base/FastTextView;->setEnabled(Z)V

    .line 446
    .line 447
    .line 448
    new-instance v12, Lׅ/r40;

    .line 449
    .line 450
    invoke-direct {v12, v9, v11, v3, v8}, Lׅ/r40;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 451
    .line 452
    .line 453
    invoke-virtual {v1, v2, v12}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 454
    .line 455
    .line 456
    add-int/lit8 v7, v7, 0x1

    .line 457
    .line 458
    move-object/from16 v2, p1

    .line 459
    .line 460
    move-object/from16 v3, v17

    .line 461
    .line 462
    const/4 v8, 0x0

    .line 463
    const/4 v9, 0x1

    .line 464
    goto/16 :goto_8

    .line 465
    .line 466
    :cond_1f
    const/4 v3, 0x0

    .line 467
    iput-object v0, v1, Lcom/auris/audioplayer/preference/Tags;->t:Lcom/auris/audioplayer/preference/TagListPreference;

    .line 468
    .line 469
    iput-boolean v3, v0, Lcom/auris/audioplayer/preference/TagListPreference;->P:Z

    .line 470
    .line 471
    return-void
.end method

.method public onBindViewAnimHelper(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/preference/TagListPreference;->H:Lׅ/i81;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/i81;->х(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/preference/Preference;->onClick()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final onGetDefaultValue(Landroid/content/res/TypedArray;I)Ljava/lang/Object;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iget v1, p0, Lcom/auris/audioplayer/preference/TagListPreference;->a:I

    .line 3
    .line 4
    if-eqz v1, :cond_3

    .line 5
    .line 6
    const/4 v2, 0x1

    .line 7
    if-eq v1, v2, :cond_2

    .line 8
    .line 9
    const/4 v2, 0x2

    .line 10
    if-eq v1, v2, :cond_1

    .line 11
    .line 12
    const/4 v2, 0x3

    .line 13
    if-eq v1, v2, :cond_3

    .line 14
    .line 15
    const/4 v0, 0x4

    .line 16
    if-ne v1, v0, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    new-instance p1, Ljava/lang/AssertionError;

    .line 20
    .line 21
    invoke-direct {p1, v1}, Ljava/lang/AssertionError;-><init>(I)V

    .line 22
    .line 23
    .line 24
    throw p1

    .line 25
    :cond_1
    :goto_0
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    goto :goto_1

    .line 30
    :cond_2
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    goto :goto_1

    .line 39
    :cond_3
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    :goto_1
    return-object p1
.end method

.method public final onSetInitialValue(ZLjava/lang/Object;)V
    .locals 5

    .line 1
    const/4 v0, 0x4

    .line 2
    const/4 v1, 0x3

    .line 3
    const/4 v2, 0x2

    .line 4
    const/4 v3, 0x1

    .line 5
    iget v4, p0, Lcom/auris/audioplayer/preference/TagListPreference;->a:I

    .line 6
    .line 7
    if-eqz p1, :cond_5

    .line 8
    .line 9
    if-eqz v4, :cond_4

    .line 10
    .line 11
    if-eq v4, v3, :cond_2

    .line 12
    .line 13
    if-eq v4, v2, :cond_1

    .line 14
    .line 15
    if-eq v4, v1, :cond_4

    .line 16
    .line 17
    if-ne v4, v0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    :try_start_0
    new-instance p1, Ljava/lang/AssertionError;

    .line 21
    .line 22
    invoke-direct {p1, v4}, Ljava/lang/AssertionError;-><init>(I)V

    .line 23
    .line 24
    .line 25
    throw p1

    .line 26
    :catch_0
    move-exception p1

    .line 27
    goto/16 :goto_4

    .line 28
    .line 29
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lcom/auris/audioplayer/preference/TagListPreference;->getStringValue()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p0, p1}, Landroid/preference/Preference;->getPersistedString(Ljava/lang/String;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {p0, p1}, Lcom/auris/audioplayer/preference/TagListPreference;->setStringValue(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_2
    iget p1, p0, Lcom/auris/audioplayer/preference/TagListPreference;->b:I

    .line 42
    .line 43
    if-eqz p1, :cond_3

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_3
    const/4 v3, 0x0

    .line 47
    :goto_1
    invoke-virtual {p0, v3}, Landroid/preference/Preference;->getPersistedBoolean(Z)Z

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    invoke-virtual {p0, p1}, Lcom/auris/audioplayer/preference/TagListPreference;->setIntValue(I)V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_4
    iget p1, p0, Lcom/auris/audioplayer/preference/TagListPreference;->b:I

    .line 56
    .line 57
    invoke-virtual {p0, p1}, Landroid/preference/Preference;->getPersistedInt(I)I

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    invoke-virtual {p0, p1}, Lcom/auris/audioplayer/preference/TagListPreference;->setIntValue(I)V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :cond_5
    if-ne v4, v3, :cond_6

    .line 66
    .line 67
    instance-of p1, p2, Ljava/lang/Boolean;

    .line 68
    .line 69
    if-eqz p1, :cond_6

    .line 70
    .line 71
    check-cast p2, Ljava/lang/Boolean;

    .line 72
    .line 73
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 74
    .line 75
    .line 76
    move-result p1

    .line 77
    invoke-virtual {p0, p1}, Lcom/auris/audioplayer/preference/TagListPreference;->setIntValue(I)V

    .line 78
    .line 79
    .line 80
    return-void

    .line 81
    :cond_6
    instance-of p1, p2, Ljava/lang/Integer;

    .line 82
    .line 83
    if-eqz p1, :cond_7

    .line 84
    .line 85
    check-cast p2, Ljava/lang/Number;

    .line 86
    .line 87
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 88
    .line 89
    .line 90
    move-result p1

    .line 91
    invoke-virtual {p0, p1}, Lcom/auris/audioplayer/preference/TagListPreference;->setIntValue(I)V

    .line 92
    .line 93
    .line 94
    return-void

    .line 95
    :cond_7
    instance-of p1, p2, Ljava/lang/String;

    .line 96
    .line 97
    if-eqz p1, :cond_d

    .line 98
    .line 99
    if-eq v4, v2, :cond_c

    .line 100
    .line 101
    if-ne v4, v0, :cond_8

    .line 102
    .line 103
    goto :goto_3

    .line 104
    :cond_8
    if-ne v4, v3, :cond_9

    .line 105
    .line 106
    const-string p1, "true"

    .line 107
    .line 108
    invoke-virtual {p1, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result p1

    .line 112
    invoke-virtual {p0, p1}, Lcom/auris/audioplayer/preference/TagListPreference;->setIntValue(I)V

    .line 113
    .line 114
    .line 115
    return-void

    .line 116
    :cond_9
    if-eqz v4, :cond_b

    .line 117
    .line 118
    if-ne v4, v1, :cond_a

    .line 119
    .line 120
    goto :goto_2

    .line 121
    :cond_a
    new-instance p1, Ljava/lang/AssertionError;

    .line 122
    .line 123
    invoke-direct {p1, v4}, Ljava/lang/AssertionError;-><init>(I)V

    .line 124
    .line 125
    .line 126
    throw p1
    :try_end_0
    .catch Ljava/lang/ClassCastException; {:try_start_0 .. :try_end_0} :catch_0

    .line 127
    :cond_b
    :goto_2
    :try_start_1
    check-cast p2, Ljava/lang/String;

    .line 128
    .line 129
    invoke-static {p2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 130
    .line 131
    .line 132
    move-result p1

    .line 133
    invoke-virtual {p0, p1}, Lcom/auris/audioplayer/preference/TagListPreference;->setIntValue(I)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 134
    .line 135
    .line 136
    return-void

    .line 137
    :catch_1
    move-exception p1

    .line 138
    :try_start_2
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 139
    .line 140
    .line 141
    goto :goto_5

    .line 142
    :cond_c
    :goto_3
    check-cast p2, Ljava/lang/String;

    .line 143
    .line 144
    invoke-virtual {p0, p2}, Lcom/auris/audioplayer/preference/TagListPreference;->setStringValue(Ljava/lang/String;)V
    :try_end_2
    .catch Ljava/lang/ClassCastException; {:try_start_2 .. :try_end_2} :catch_0

    .line 145
    .line 146
    .line 147
    return-void

    .line 148
    :goto_4
    const-string p2, "TagListPreference"

    .line 149
    .line 150
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    invoke-static {p2, v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 155
    .line 156
    .line 157
    :cond_d
    :goto_5
    return-void
.end method

.method public onTagChecked(Ljava/lang/String;IZ)V
    .locals 6

    .line 1
    const/4 p1, 0x2

    .line 2
    const/4 v0, 0x0

    .line 3
    const/4 v1, 0x1

    .line 4
    iget v2, p0, Lcom/auris/audioplayer/preference/TagListPreference;->a:I

    .line 5
    .line 6
    if-ne v2, p1, :cond_0

    .line 7
    .line 8
    const/4 p1, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    :goto_0
    if-nez p1, :cond_b

    .line 12
    .line 13
    const/4 v3, 0x4

    .line 14
    if-ne v2, v3, :cond_1

    .line 15
    .line 16
    goto :goto_5

    .line 17
    :cond_1
    const/4 p1, 0x3

    .line 18
    if-ne v2, p1, :cond_6

    .line 19
    .line 20
    if-ltz p2, :cond_2

    .line 21
    .line 22
    iget-object p1, p0, Lcom/auris/audioplayer/preference/TagListPreference;->о:[I

    .line 23
    .line 24
    array-length v0, p1

    .line 25
    if-ge p2, v0, :cond_2

    .line 26
    .line 27
    aget p1, p1, p2

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_2
    shl-int p1, v1, p2

    .line 31
    .line 32
    :goto_1
    if-nez p1, :cond_3

    .line 33
    .line 34
    goto :goto_6

    .line 35
    :cond_3
    iget p2, p0, Lcom/auris/audioplayer/preference/TagListPreference;->b:I

    .line 36
    .line 37
    if-eqz p3, :cond_4

    .line 38
    .line 39
    or-int/2addr p1, p2

    .line 40
    goto :goto_2

    .line 41
    :cond_4
    not-int p1, p1

    .line 42
    and-int/2addr p1, p2

    .line 43
    :goto_2
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    invoke-virtual {p0, p2}, Landroid/preference/Preference;->callChangeListener(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result p2

    .line 51
    if-eqz p2, :cond_5

    .line 52
    .line 53
    iput p1, p0, Lcom/auris/audioplayer/preference/TagListPreference;->b:I

    .line 54
    .line 55
    return-void

    .line 56
    :cond_5
    invoke-virtual {p0}, Lcom/auris/audioplayer/preference/TagListPreference;->notifyChanged()V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :cond_6
    if-eqz v2, :cond_8

    .line 61
    .line 62
    if-ne v2, v1, :cond_7

    .line 63
    .line 64
    goto :goto_3

    .line 65
    :cond_7
    new-instance p1, Ljava/lang/AssertionError;

    .line 66
    .line 67
    invoke-direct {p1, v2}, Ljava/lang/AssertionError;-><init>(I)V

    .line 68
    .line 69
    .line 70
    throw p1

    .line 71
    :cond_8
    :goto_3
    if-eqz p3, :cond_c

    .line 72
    .line 73
    iget-object p1, p0, Lcom/auris/audioplayer/preference/TagListPreference;->о:[I

    .line 74
    .line 75
    array-length p3, p1

    .line 76
    if-nez p3, :cond_9

    .line 77
    .line 78
    goto :goto_4

    .line 79
    :cond_9
    if-ltz p2, :cond_c

    .line 80
    .line 81
    array-length p3, p1

    .line 82
    if-ge p2, p3, :cond_c

    .line 83
    .line 84
    aget p2, p1, p2

    .line 85
    .line 86
    :goto_4
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    invoke-virtual {p0, p1}, Landroid/preference/Preference;->callChangeListener(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result p1

    .line 94
    if-eqz p1, :cond_a

    .line 95
    .line 96
    invoke-virtual {p0, p2}, Lcom/auris/audioplayer/preference/TagListPreference;->setIntValue(I)V

    .line 97
    .line 98
    .line 99
    return-void

    .line 100
    :cond_a
    invoke-virtual {p0}, Lcom/auris/audioplayer/preference/TagListPreference;->notifyChanged()V

    .line 101
    .line 102
    .line 103
    return-void

    .line 104
    :cond_b
    :goto_5
    invoke-virtual {p0, p2}, Lcom/auris/audioplayer/preference/TagListPreference;->А(I)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object p2

    .line 108
    if-nez p2, :cond_d

    .line 109
    .line 110
    :cond_c
    :goto_6
    return-void

    .line 111
    :cond_d
    iget-object v1, p0, Lcom/auris/audioplayer/preference/TagListPreference;->d:Ljava/util/LinkedHashSet;

    .line 112
    .line 113
    if-eqz p1, :cond_14

    .line 114
    .line 115
    if-eqz p3, :cond_e

    .line 116
    .line 117
    invoke-interface {v1, p2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    goto :goto_7

    .line 121
    :cond_e
    invoke-interface {v1, p2}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    :goto_7
    new-instance v2, Ljava/lang/StringBuilder;

    .line 125
    .line 126
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 127
    .line 128
    .line 129
    iget-object v3, p0, Lcom/auris/audioplayer/preference/TagListPreference;->o:[Ljava/lang/String;

    .line 130
    .line 131
    array-length v4, v3

    .line 132
    if-nez v4, :cond_f

    .line 133
    .line 134
    iget-object v3, p0, Lcom/auris/audioplayer/preference/TagListPreference;->р:[Ljava/lang/CharSequence;

    .line 135
    .line 136
    array-length v3, v3

    .line 137
    goto :goto_8

    .line 138
    :cond_f
    array-length v3, v3

    .line 139
    :goto_8
    if-ge v0, v3, :cond_13

    .line 140
    .line 141
    invoke-virtual {p0, v0}, Lcom/auris/audioplayer/preference/TagListPreference;->А(I)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v4

    .line 145
    if-nez v4, :cond_10

    .line 146
    .line 147
    goto :goto_9

    .line 148
    :cond_10
    invoke-interface {v1, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    move-result v5

    .line 152
    if-eqz v5, :cond_12

    .line 153
    .line 154
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->length()I

    .line 155
    .line 156
    .line 157
    move-result v5

    .line 158
    if-lez v5, :cond_11

    .line 159
    .line 160
    const-string v5, ", "

    .line 161
    .line 162
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 163
    .line 164
    .line 165
    :cond_11
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 166
    .line 167
    .line 168
    :cond_12
    :goto_9
    add-int/lit8 v0, v0, 0x1

    .line 169
    .line 170
    goto :goto_8

    .line 171
    :cond_13
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    goto :goto_a

    .line 176
    :cond_14
    move-object v0, p2

    .line 177
    :goto_a
    invoke-virtual {p0, v0}, Landroid/preference/Preference;->callChangeListener(Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    move-result v2

    .line 181
    if-eqz v2, :cond_15

    .line 182
    .line 183
    invoke-virtual {p0, v0}, Lcom/auris/audioplayer/preference/TagListPreference;->setStringValue(Ljava/lang/String;)V

    .line 184
    .line 185
    .line 186
    return-void

    .line 187
    :cond_15
    if-eqz p1, :cond_17

    .line 188
    .line 189
    if-nez p3, :cond_16

    .line 190
    .line 191
    invoke-interface {v1, p2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 192
    .line 193
    .line 194
    goto :goto_b

    .line 195
    :cond_16
    invoke-interface {v1, p2}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 196
    .line 197
    .line 198
    :cond_17
    :goto_b
    invoke-virtual {p0}, Lcom/auris/audioplayer/preference/TagListPreference;->notifyChanged()V

    .line 199
    .line 200
    .line 201
    return-void
.end method

.method public final setEntries(I)V
    .locals 1

    .line 4
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getTextArray(I)[Ljava/lang/CharSequence;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/auris/audioplayer/preference/TagListPreference;->setEntries([Ljava/lang/CharSequence;)V

    return-void
.end method

.method public final setEntries([Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/preference/TagListPreference;->р:[Ljava/lang/CharSequence;

    invoke-static {p1, v0}, Ljava/util/Arrays;->equals([Ljava/lang/Object;[Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    .line 2
    iput-object p1, p0, Lcom/auris/audioplayer/preference/TagListPreference;->р:[Ljava/lang/CharSequence;

    const/4 p1, 0x1

    .line 3
    iput-boolean p1, p0, Lcom/auris/audioplayer/preference/TagListPreference;->P:Z

    :cond_0
    return-void
.end method

.method public final setIcons([Landroid/graphics/drawable/Drawable;[I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auris/audioplayer/preference/TagListPreference;->p:[Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auris/audioplayer/preference/TagListPreference;->О:[I

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    iput-boolean p1, p0, Lcom/auris/audioplayer/preference/TagListPreference;->P:Z

    .line 7
    .line 8
    return-void
.end method

.method public final setIntValue(I)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auris/audioplayer/preference/TagListPreference;->isIntSelectType()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget v0, p0, Lcom/auris/audioplayer/preference/TagListPreference;->b:I

    .line 9
    .line 10
    if-ne v0, p1, :cond_2

    .line 11
    .line 12
    iget-boolean v0, p0, Lcom/auris/audioplayer/preference/TagListPreference;->с:Z

    .line 13
    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_1
    :goto_0
    return-void

    .line 18
    :cond_2
    :goto_1
    iget v0, p0, Lcom/auris/audioplayer/preference/TagListPreference;->a:I

    .line 19
    .line 20
    const/4 v1, 0x1

    .line 21
    if-ne v0, v1, :cond_4

    .line 22
    .line 23
    if-eqz p1, :cond_3

    .line 24
    .line 25
    const/4 v0, 0x1

    .line 26
    goto :goto_2

    .line 27
    :cond_3
    const/4 v0, 0x0

    .line 28
    :goto_2
    invoke-virtual {p0, v0}, Landroid/preference/Preference;->persistBoolean(Z)Z

    .line 29
    .line 30
    .line 31
    goto :goto_3

    .line 32
    :cond_4
    invoke-virtual {p0, p1}, Landroid/preference/Preference;->persistInt(I)Z

    .line 33
    .line 34
    .line 35
    :goto_3
    iput p1, p0, Lcom/auris/audioplayer/preference/TagListPreference;->b:I

    .line 36
    .line 37
    iput-boolean v1, p0, Lcom/auris/audioplayer/preference/TagListPreference;->с:Z

    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/auris/audioplayer/preference/TagListPreference;->X()V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0}, Lcom/auris/audioplayer/preference/TagListPreference;->shouldDisableDependents()Z

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    invoke-virtual {p0, p1}, Landroid/preference/Preference;->notifyDependencyChange(Z)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0}, Lcom/auris/audioplayer/preference/TagListPreference;->notifyChanged()V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public final setIntValueRaw(I)V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    iget v1, p0, Lcom/auris/audioplayer/preference/TagListPreference;->a:I

    .line 3
    .line 4
    if-eq v1, v0, :cond_1

    .line 5
    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    const/4 v0, 0x3

    .line 9
    if-ne v1, v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    return-void

    .line 13
    :cond_1
    :goto_0
    iput p1, p0, Lcom/auris/audioplayer/preference/TagListPreference;->b:I

    .line 14
    .line 15
    return-void
.end method

.method public setPrefForAnimHelper(Lcom/auris/audioplayer/preference/PrefBase;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/preference/TagListPreference;->H:Lׅ/i81;

    .line 2
    .line 3
    iput-object p1, v0, Lׅ/i81;->B:Lcom/auris/audioplayer/preference/PrefBase;

    .line 4
    .line 5
    return-void
.end method

.method public final setStringValue(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auris/audioplayer/preference/TagListPreference;->isStringSelectType()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/auris/audioplayer/preference/TagListPreference;->e:Ljava/lang/String;

    .line 9
    .line 10
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_2

    .line 15
    .line 16
    iget-boolean v0, p0, Lcom/auris/audioplayer/preference/TagListPreference;->с:Z

    .line 17
    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    :goto_0
    return-void

    .line 22
    :cond_2
    :goto_1
    invoke-virtual {p0, p1}, Landroid/preference/Preference;->persistString(Ljava/lang/String;)Z

    .line 23
    .line 24
    .line 25
    iput-object p1, p0, Lcom/auris/audioplayer/preference/TagListPreference;->e:Ljava/lang/String;

    .line 26
    .line 27
    iget v0, p0, Lcom/auris/audioplayer/preference/TagListPreference;->a:I

    .line 28
    .line 29
    const/4 v1, 0x2

    .line 30
    if-ne v0, v1, :cond_3

    .line 31
    .line 32
    iget-object v0, p0, Lcom/auris/audioplayer/preference/TagListPreference;->d:Ljava/util/LinkedHashSet;

    .line 33
    .line 34
    invoke-static {p1, v0}, Lcom/auris/audioplayer/preference/TagListPreference;->Х(Ljava/lang/String;Ljava/util/LinkedHashSet;)V

    .line 35
    .line 36
    .line 37
    :cond_3
    const/4 p1, 0x1

    .line 38
    iput-boolean p1, p0, Lcom/auris/audioplayer/preference/TagListPreference;->с:Z

    .line 39
    .line 40
    invoke-virtual {p0}, Lcom/auris/audioplayer/preference/TagListPreference;->X()V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0}, Lcom/auris/audioplayer/preference/TagListPreference;->shouldDisableDependents()Z

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    invoke-virtual {p0, p1}, Landroid/preference/Preference;->notifyDependencyChange(Z)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0}, Lcom/auris/audioplayer/preference/TagListPreference;->notifyChanged()V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public final setStringValueRaw(Ljava/lang/String;)V
    .locals 3

    .line 1
    const/4 v0, 0x2

    .line 2
    iget v1, p0, Lcom/auris/audioplayer/preference/TagListPreference;->a:I

    .line 3
    .line 4
    if-ne v1, v0, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    if-nez v0, :cond_1

    .line 10
    .line 11
    const/4 v2, 0x4

    .line 12
    if-ne v1, v2, :cond_2

    .line 13
    .line 14
    :cond_1
    iput-object p1, p0, Lcom/auris/audioplayer/preference/TagListPreference;->e:Ljava/lang/String;

    .line 15
    .line 16
    if-eqz v0, :cond_2

    .line 17
    .line 18
    iget-object v0, p0, Lcom/auris/audioplayer/preference/TagListPreference;->d:Ljava/util/LinkedHashSet;

    .line 19
    .line 20
    invoke-static {p1, v0}, Lcom/auris/audioplayer/preference/TagListPreference;->Х(Ljava/lang/String;Ljava/util/LinkedHashSet;)V

    .line 21
    .line 22
    .line 23
    :cond_2
    return-void
.end method

.method public final setStringValues([Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/preference/TagListPreference;->o:[Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {p1, v0}, Ljava/util/Arrays;->equals([Ljava/lang/Object;[Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iput-object p1, p0, Lcom/auris/audioplayer/preference/TagListPreference;->o:[Ljava/lang/String;

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    iput-boolean p1, p0, Lcom/auris/audioplayer/preference/TagListPreference;->P:Z

    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final setSummaries([Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/preference/TagListPreference;->C:[Ljava/lang/CharSequence;

    .line 2
    .line 3
    invoke-static {p1, v0}, Ljava/util/Arrays;->equals([Ljava/lang/Object;[Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iput-object p1, p0, Lcom/auris/audioplayer/preference/TagListPreference;->C:[Ljava/lang/CharSequence;

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    iput-boolean p1, p0, Lcom/auris/audioplayer/preference/TagListPreference;->P:Z

    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public setSummary(Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/preference/TagListPreference;->Р:Lׅ/r81;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lׅ/r81;->x(Ljava/lang/CharSequence;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-super {p0, p1}, Landroid/preference/Preference;->setSummary(Ljava/lang/CharSequence;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setSummary2(I)V
    .locals 2

    .line 2
    iget-object v0, p0, Lcom/auris/audioplayer/preference/TagListPreference;->Р:Lׅ/r81;

    if-eqz v0, :cond_0

    .line 3
    iget-object v1, v0, Lׅ/r81;->B:Landroid/preference/Preference;

    invoke-virtual {v1}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lׅ/r81;->y(Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public final setSummary2(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/preference/TagListPreference;->Р:Lׅ/r81;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lׅ/r81;->y(Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public final setValue(Ljava/lang/Object;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auris/audioplayer/preference/TagListPreference;->isIntSelectType()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string v0, "null cannot be cast to non-null type kotlin.Int"

    .line 8
    .line 9
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    check-cast p1, Ljava/lang/Integer;

    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    invoke-virtual {p0, p1}, Lcom/auris/audioplayer/preference/TagListPreference;->setIntValue(I)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    invoke-virtual {p0}, Lcom/auris/audioplayer/preference/TagListPreference;->isSingleSelectType()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    check-cast p1, Ljava/lang/String;

    .line 29
    .line 30
    iput-object p1, p0, Lcom/auris/audioplayer/preference/TagListPreference;->e:Ljava/lang/String;

    .line 31
    .line 32
    return-void

    .line 33
    :cond_1
    new-instance p1, Ljava/lang/AssertionError;

    .line 34
    .line 35
    iget v0, p0, Lcom/auris/audioplayer/preference/TagListPreference;->a:I

    .line 36
    .line 37
    invoke-direct {p1, v0}, Ljava/lang/AssertionError;-><init>(I)V

    .line 38
    .line 39
    .line 40
    throw p1
.end method

.method public final setValues([I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/preference/TagListPreference;->о:[I

    .line 2
    .line 3
    invoke-static {p1, v0}, Ljava/util/Arrays;->equals([I[I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iput-object p1, p0, Lcom/auris/audioplayer/preference/TagListPreference;->о:[I

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    iput-boolean p1, p0, Lcom/auris/audioplayer/preference/TagListPreference;->P:Z

    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public shouldDisableDependents()Z
    .locals 2

    .line 1
    iget v0, p0, Lcom/auris/audioplayer/preference/TagListPreference;->С:I

    .line 2
    .line 3
    iget v1, p0, Lcom/auris/audioplayer/preference/TagListPreference;->b:I

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-super {p0}, Landroid/preference/Preference;->shouldDisableDependents()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    :goto_0
    const/4 v0, 0x1

    .line 15
    return v0

    .line 16
    :cond_1
    const/4 v0, 0x0

    .line 17
    return v0
.end method

.method public final x(Ljava/lang/String;)I
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, -0x1

    .line 4
    return p1

    .line 5
    :cond_0
    iget-object v0, p0, Lcom/auris/audioplayer/preference/TagListPreference;->o:[Ljava/lang/String;

    .line 6
    .line 7
    array-length v1, v0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    iget-object v0, p0, Lcom/auris/audioplayer/preference/TagListPreference;->р:[Ljava/lang/CharSequence;

    .line 11
    .line 12
    invoke-static {v0, p1}, Lkotlin/collections/ArraysKt;->P([Ljava/lang/Object;Ljava/lang/Object;)I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    return p1

    .line 17
    :cond_1
    invoke-static {v0, p1}, Lkotlin/collections/ArraysKt;->P([Ljava/lang/Object;Ljava/lang/Object;)I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    return p1
.end method

.method public final А(I)Ljava/lang/String;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/preference/TagListPreference;->o:[Ljava/lang/String;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auris/audioplayer/preference/TagListPreference;->р:[Ljava/lang/CharSequence;

    .line 4
    .line 5
    array-length v2, v0

    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v4, 0x1

    .line 8
    if-nez v2, :cond_0

    .line 9
    .line 10
    const/4 v2, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v2, 0x0

    .line 13
    :goto_0
    if-nez v2, :cond_1

    .line 14
    .line 15
    invoke-static {p1, v0}, Lkotlin/collections/ArraysKt;->Р(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Ljava/lang/String;

    .line 20
    .line 21
    return-object p1

    .line 22
    :cond_1
    array-length v0, v1

    .line 23
    if-nez v0, :cond_2

    .line 24
    .line 25
    const/4 v3, 0x1

    .line 26
    :cond_2
    const/4 v0, 0x0

    .line 27
    if-nez v3, :cond_3

    .line 28
    .line 29
    invoke-static {p1, v1}, Lkotlin/collections/ArraysKt;->Р(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    check-cast p1, Ljava/lang/CharSequence;

    .line 34
    .line 35
    if-eqz p1, :cond_3

    .line 36
    .line 37
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    return-object p1

    .line 42
    :cond_3
    return-object v0
.end method

.method public final х(I)Z
    .locals 3

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x1

    .line 3
    iget v2, p0, Lcom/auris/audioplayer/preference/TagListPreference;->a:I

    .line 4
    .line 5
    if-ne v2, v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lcom/auris/audioplayer/preference/TagListPreference;->А(I)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    if-eqz p1, :cond_6

    .line 12
    .line 13
    iget-object v0, p0, Lcom/auris/audioplayer/preference/TagListPreference;->d:Ljava/util/LinkedHashSet;

    .line 14
    .line 15
    invoke-interface {v0, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_6

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_0
    const/4 v0, 0x4

    .line 23
    if-ne v2, v0, :cond_1

    .line 24
    .line 25
    invoke-virtual {p0, p1}, Lcom/auris/audioplayer/preference/TagListPreference;->А(I)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    if-eqz p1, :cond_6

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/auris/audioplayer/preference/TagListPreference;->getStringValue()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    if-eqz p1, :cond_6

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    const/4 v0, 0x3

    .line 43
    if-ne v2, v0, :cond_3

    .line 44
    .line 45
    if-ltz p1, :cond_2

    .line 46
    .line 47
    iget-object v0, p0, Lcom/auris/audioplayer/preference/TagListPreference;->о:[I

    .line 48
    .line 49
    array-length v2, v0

    .line 50
    if-ge p1, v2, :cond_2

    .line 51
    .line 52
    aget p1, v0, p1

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_2
    shl-int p1, v1, p1

    .line 56
    .line 57
    :goto_0
    iget v0, p0, Lcom/auris/audioplayer/preference/TagListPreference;->b:I

    .line 58
    .line 59
    and-int/2addr p1, v0

    .line 60
    if-eqz p1, :cond_6

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_3
    if-eqz v2, :cond_4

    .line 64
    .line 65
    if-ne v2, v1, :cond_6

    .line 66
    .line 67
    :cond_4
    iget-object v0, p0, Lcom/auris/audioplayer/preference/TagListPreference;->о:[I

    .line 68
    .line 69
    array-length v2, v0

    .line 70
    if-nez v2, :cond_5

    .line 71
    .line 72
    iget v0, p0, Lcom/auris/audioplayer/preference/TagListPreference;->b:I

    .line 73
    .line 74
    if-ne p1, v0, :cond_6

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_5
    if-ltz p1, :cond_6

    .line 78
    .line 79
    array-length v2, v0

    .line 80
    if-le v2, p1, :cond_6

    .line 81
    .line 82
    aget p1, v0, p1

    .line 83
    .line 84
    iget v0, p0, Lcom/auris/audioplayer/preference/TagListPreference;->b:I

    .line 85
    .line 86
    if-ne p1, v0, :cond_6

    .line 87
    .line 88
    :goto_1
    return v1

    .line 89
    :cond_6
    const/4 p1, 0x0

    .line 90
    return p1
.end method
