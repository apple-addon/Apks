.class public Lcom/maxmpz/audioplayer/preference/TagListPreference;
.super Lcom/maxmpz/audioplayer/preference/PrefBase;
.source "_"

# interfaces
.implements Lׅ/l71;
.implements Lׅ/pz1;
.implements Lׅ/h71;
.implements Lׅ/i71;


# instance fields
.field public C:[Ljava/lang/CharSequence;

.field public final synthetic H:Lׅ/d71;

.field public final O:I

.field public P:Z

.field public final a:I

.field public b:I

.field public c:Lcom/maxmpz/audioplayer/preference/Tags;

.field public final d:Ljava/util/LinkedHashSet;

.field public e:Ljava/lang/String;

.field public o:[Ljava/lang/String;

.field public p:[Landroid/graphics/drawable/Drawable;

.field public О:[I

.field public final Р:Lׅ/n71;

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
    invoke-direct/range {v0 .. v5}, Lcom/maxmpz/audioplayer/preference/PrefBase;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 8
    .line 9
    .line 10
    new-instance p1, Lׅ/d71;

    .line 11
    .line 12
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object p1, v0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->H:Lׅ/d71;

    .line 16
    .line 17
    const/4 p1, 0x1

    .line 18
    iput-boolean p1, v0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->P:Z

    .line 19
    .line 20
    const/4 p2, 0x0

    .line 21
    new-array v3, p2, [Ljava/lang/CharSequence;

    .line 22
    .line 23
    iput-object v3, v0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->р:[Ljava/lang/CharSequence;

    .line 24
    .line 25
    sget-object v3, Lׅ/kx1;->x:[I

    .line 26
    .line 27
    iput-object v3, v0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->о:[I

    .line 28
    .line 29
    sget-object v4, Lׅ/kx1;->y:[Ljava/lang/String;

    .line 30
    .line 31
    iput-object v4, v0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->o:[Ljava/lang/String;

    .line 32
    .line 33
    new-instance v5, Ljava/util/LinkedHashSet;

    .line 34
    .line 35
    invoke-direct {v5}, Ljava/util/LinkedHashSet;-><init>()V

    .line 36
    .line 37
    .line 38
    iput-object v5, v0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->d:Ljava/util/LinkedHashSet;

    .line 39
    .line 40
    invoke-virtual {p0, p0}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->setPrefForAnimHelper(Lcom/maxmpz/audioplayer/preference/PrefBase;)V

    .line 41
    .line 42
    .line 43
    sget-object v5, Lׅ/m91;->F0:[I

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
    invoke-virtual {p0, v6}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->setEntries([Ljava/lang/CharSequence;)V

    .line 58
    .line 59
    .line 60
    const/4 v6, 0x5

    .line 61
    iget v7, v0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->a:I

    .line 62
    .line 63
    invoke-virtual {v5, v6, v7}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 64
    .line 65
    .line 66
    move-result v6

    .line 67
    iput v6, v0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->a:I

    .line 68
    .line 69
    invoke-virtual {v5, p1, p2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 70
    .line 71
    .line 72
    move-result v7

    .line 73
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->isStringSelectType()Z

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
    invoke-virtual {p0, v4}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->setStringValues([Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {p0, v3}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->setValues([I)V

    .line 93
    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_2
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->isIntSelectType()Z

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
    invoke-virtual {p0, v3}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->setValues([I)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {p0, v4}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->setStringValues([Ljava/lang/String;)V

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
    invoke-virtual {p0, v3}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->setSummaries([Ljava/lang/CharSequence;)V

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
    iput v3, v0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->O:I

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
    iput p2, v0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->С:I

    .line 151
    .line 152
    invoke-virtual {v5}, Landroid/content/res/TypedArray;->recycle()V

    .line 153
    .line 154
    .line 155
    new-instance v6, Lׅ/n71;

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
    invoke-direct/range {v6 .. v11}, Lׅ/n71;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;Landroid/preference/Preference;Ljava/lang/CharSequence;Z)V

    .line 166
    .line 167
    .line 168
    iput-object v6, v0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->Р:Lׅ/n71;

    .line 169
    .line 170
    const p2, 0x7f040134

    .line 171
    .line 172
    .line 173
    invoke-virtual {p0, p2}, Landroid/preference/Preference;->setLayoutResource(I)V

    .line 174
    .line 175
    .line 176
    invoke-static {p0, p1}, Lׅ/qf0;->H(Landroid/preference/Preference;Z)V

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
    invoke-static {v0, p0}, Lcom/maxmpz/utils/ParseUtils;->X(ILjava/lang/String;)I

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
    invoke-static {v1, p0}, Lcom/maxmpz/utils/ParseUtils;->X(ILjava/lang/String;)I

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
    iget-object v1, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->C:[Ljava/lang/CharSequence;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v1, :cond_2

    .line 7
    .line 8
    invoke-static {p1, v1}, Lkotlin/collections/ArraysKt;->р(I[Ljava/lang/Object;)Ljava/lang/Object;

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
    invoke-static {v3}, Lcom/maxmpz/utils/TUtils;->x(Ljava/lang/CharSequence;)Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_1

    .line 21
    .line 22
    iget-object v2, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->р:[Ljava/lang/CharSequence;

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
    invoke-static {v2, p1}, Lcom/maxmpz/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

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
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->с:Z

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->C:[Ljava/lang/CharSequence;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_2

    .line 10
    :cond_0
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->a:I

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
    goto :goto_2

    .line 21
    :cond_1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->e:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->x(Ljava/lang/String;)I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->A(I)Ljava/lang/CharSequence;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    goto :goto_1

    .line 32
    :cond_2
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->b:I

    .line 33
    .line 34
    iget-object v1, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->о:[I

    .line 35
    .line 36
    array-length v2, v1

    .line 37
    if-nez v2, :cond_3

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_3
    invoke-static {v1, v0}, Lkotlin/collections/ArraysKt;->p([II)I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    :goto_0
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->A(I)Ljava/lang/CharSequence;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    :goto_1
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 49
    .line 50
    .line 51
    :cond_4
    :goto_2
    return-void
.end method

.method public animateAppearanceOnceOnBind()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->H:Lׅ/d71;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/d71;->animateAppearanceOnceOnBind()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public animateRemoval(Lkotlin/jvm/functions/Function0;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->H:Lׅ/d71;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1, v1, p1}, Lׅ/d71;->В(IZLkotlin/jvm/functions/Function0;)Z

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
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->H:Lׅ/d71;

    .line 2
    .line 3
    iget v1, v0, Lׅ/d71;->H:I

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
    invoke-virtual {v0, v1, v2, p1}, Lׅ/d71;->В(IZLkotlin/jvm/functions/Function0;)Z

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public animateSizeChangeOnBind()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->H:Lׅ/d71;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/d71;->animateSizeChangeOnBind()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public calcThrottleTimeDelayMs(I)J
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->H:Lׅ/d71;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/d71;->B(I)J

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
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->H:Lׅ/d71;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput v1, v0, Lׅ/d71;->A:I

    .line 5
    .line 6
    const/4 v2, 0x1

    .line 7
    iput-boolean v2, v0, Lׅ/d71;->P:Z

    .line 8
    .line 9
    iget-object v2, v0, Lׅ/d71;->X:Lׅ/e5;

    .line 10
    .line 11
    if-eqz v2, :cond_0

    .line 12
    .line 13
    invoke-virtual {v2}, Lׅ/e5;->H()Lׅ/e5;

    .line 14
    .line 15
    .line 16
    :cond_0
    iput v1, v0, Lׅ/d71;->x:I

    .line 17
    .line 18
    return-void
.end method

.method public cancelNextAnimateOnBind()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->H:Lׅ/d71;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput v1, v0, Lׅ/d71;->A:I

    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic getDp(I)I
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lׅ/hw1;->В(Lׅ/gv;I)I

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
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->р:[Ljava/lang/CharSequence;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getIntValue()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->b:I

    .line 2
    .line 3
    return v0
.end method

.method public getLastBoundValidView()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->H:Lׅ/d71;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/d71;->А()Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final getPreferenceHelper()Lׅ/n71;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->Р:Lׅ/n71;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getStringValue()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->e:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getStringValues()[Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->o:[Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getSummaries()[Ljava/lang/CharSequence;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->C:[Ljava/lang/CharSequence;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSummary()Ljava/lang/CharSequence;
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->Р:Lׅ/n71;

    .line 3
    .line 4
    if-eqz v1, :cond_3

    .line 5
    .line 6
    iget v2, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->a:I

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
    goto :goto_1

    .line 17
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->р:[Ljava/lang/CharSequence;

    .line 18
    .line 19
    iget-object v2, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->e:Ljava/lang/String;

    .line 20
    .line 21
    invoke-virtual {p0, v2}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->x(Ljava/lang/String;)I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    invoke-static {v2, v0}, Lkotlin/collections/ArraysKt;->р(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Ljava/lang/CharSequence;

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->р:[Ljava/lang/CharSequence;

    .line 33
    .line 34
    iget v2, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->b:I

    .line 35
    .line 36
    iget-object v3, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->о:[I

    .line 37
    .line 38
    array-length v4, v3

    .line 39
    if-nez v4, :cond_2

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    invoke-static {v3, v2}, Lkotlin/collections/ArraysKt;->p([II)I

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    :goto_0
    invoke-static {v2, v0}, Lkotlin/collections/ArraysKt;->р(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    check-cast v0, Ljava/lang/CharSequence;

    .line 51
    .line 52
    :goto_1
    invoke-virtual {v1, v0}, Lׅ/n71;->А(Ljava/lang/Object;)Ljava/lang/CharSequence;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    :cond_3
    return-object v0
.end method

.method public getTitle()Ljava/lang/CharSequence;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->Р:Lׅ/n71;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-super {p0}, Landroid/preference/Preference;->getTitle()Ljava/lang/CharSequence;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget v2, v0, Lׅ/n71;->C:I

    .line 10
    .line 11
    if-lez v2, :cond_0

    .line 12
    .line 13
    iget-object v0, v0, Lׅ/n71;->С:Ljava/lang/String;

    .line 14
    .line 15
    invoke-static {v0, v1}, Lׅ/s21;->O(Ljava/lang/String;Ljava/lang/CharSequence;)Lׅ/dw1;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    return-object v0

    .line 20
    :cond_0
    return-object v1

    .line 21
    :cond_1
    const/4 v0, 0x0

    .line 22
    return-object v0
.end method

.method public final getValue()Ljava/lang/Object;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->isIntSelectType()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->b:I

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
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->isSingleSelectType()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->e:Ljava/lang/String;

    .line 21
    .line 22
    return-object v0

    .line 23
    :cond_1
    new-instance v0, Ljava/lang/AssertionError;

    .line 24
    .line 25
    iget v1, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->a:I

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
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->о:[I

    .line 2
    .line 3
    return-object v0
.end method

.method public isAimatingRemoval()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->H:Lׅ/d71;

    .line 2
    .line 3
    iget-boolean v0, v0, Lׅ/d71;->р:Z

    .line 4
    .line 5
    return v0
.end method

.method public final isIntSelectType()Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    iget v1, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->a:I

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
    iget v1, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->a:I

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
    iget v1, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->a:I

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
    iget v1, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->a:I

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
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->Р:Lׅ/n71;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    iput-object v1, v0, Lׅ/n71;->O:Landroid/text/SpannableStringBuilder;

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
    iget-object v1, v0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->Р:Lׅ/n71;

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    const/4 v6, 0x0

    .line 11
    const/16 v7, 0x30

    .line 12
    .line 13
    const/4 v3, 0x0

    .line 14
    const/4 v4, 0x0

    .line 15
    const/4 v5, 0x1

    .line 16
    move-object/from16 v2, p1

    .line 17
    .line 18
    invoke-static/range {v1 .. v7}, Lׅ/n71;->A(Lׅ/n71;Landroid/view/View;Landroid/widget/TextView;Landroid/widget/TextView;ZZI)Lׅ/m71;

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move-object/from16 v2, p1

    .line 23
    .line 24
    :goto_0
    invoke-virtual/range {p0 .. p1}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->onBindViewAnimHelper(Landroid/view/View;)V

    .line 25
    .line 26
    .line 27
    const-string v1, "null cannot be cast to non-null type com.maxmpz.widget.base.FastLayout"

    .line 28
    .line 29
    invoke-static {v2, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    move-object v1, v2

    .line 33
    check-cast v1, Lcom/maxmpz/widget/base/FastLayout;

    .line 34
    .line 35
    const v3, 0x7f0d0741

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1, v3}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    check-cast v1, Lcom/maxmpz/audioplayer/preference/Tags;

    .line 43
    .line 44
    invoke-virtual {v2, v3}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v4

    .line 48
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 49
    .line 50
    .line 51
    move-result v5

    .line 52
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->isMultiSelectType()Z

    .line 53
    .line 54
    .line 55
    move-result v6

    .line 56
    iget-boolean v7, v0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->P:Z

    .line 57
    .line 58
    const/4 v8, 0x0

    .line 59
    const/4 v9, 0x1

    .line 60
    if-nez v7, :cond_b

    .line 61
    .line 62
    iget-object v7, v0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->c:Lcom/maxmpz/audioplayer/preference/Tags;

    .line 63
    .line 64
    if-ne v7, v1, :cond_b

    .line 65
    .line 66
    instance-of v7, v4, Ljava/lang/Integer;

    .line 67
    .line 68
    if-eqz v7, :cond_b

    .line 69
    .line 70
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 71
    .line 72
    .line 73
    move-result-object v7

    .line 74
    invoke-virtual {v4, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v4

    .line 78
    if-nez v4, :cond_1

    .line 79
    .line 80
    goto/16 :goto_5

    .line 81
    .line 82
    :cond_1
    if-eqz v6, :cond_3

    .line 83
    .line 84
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 85
    .line 86
    .line 87
    move-result v2

    .line 88
    const/4 v3, 0x0

    .line 89
    :goto_1
    if-ge v3, v2, :cond_9

    .line 90
    .line 91
    invoke-virtual {v1, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 92
    .line 93
    .line 94
    move-result-object v4

    .line 95
    invoke-virtual {v4}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v5

    .line 99
    instance-of v6, v5, Lׅ/qz1;

    .line 100
    .line 101
    if-eqz v6, :cond_2

    .line 102
    .line 103
    check-cast v5, Lׅ/qz1;

    .line 104
    .line 105
    check-cast v4, Lcom/maxmpz/widget/base/FastCheckBox;

    .line 106
    .line 107
    iget v5, v5, Lׅ/qz1;->B:I

    .line 108
    .line 109
    invoke-virtual {v0, v5}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->х(I)Z

    .line 110
    .line 111
    .line 112
    move-result v5

    .line 113
    invoke-virtual {v4, v5, v8}, Lcom/maxmpz/widget/base/FastCheckBox;->W(ZZ)V

    .line 114
    .line 115
    .line 116
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 117
    .line 118
    goto :goto_1

    .line 119
    :cond_3
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->isSingleSelectType()Z

    .line 120
    .line 121
    .line 122
    move-result v2

    .line 123
    iget v3, v0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->a:I

    .line 124
    .line 125
    if-eqz v2, :cond_a

    .line 126
    .line 127
    if-eqz v3, :cond_5

    .line 128
    .line 129
    if-eq v3, v9, :cond_5

    .line 130
    .line 131
    const/4 v2, 0x4

    .line 132
    if-eq v3, v2, :cond_4

    .line 133
    .line 134
    const/4 v2, -0x1

    .line 135
    goto :goto_2

    .line 136
    :cond_4
    iget-object v2, v0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->e:Ljava/lang/String;

    .line 137
    .line 138
    invoke-virtual {v0, v2}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->x(Ljava/lang/String;)I

    .line 139
    .line 140
    .line 141
    move-result v2

    .line 142
    goto :goto_2

    .line 143
    :cond_5
    iget v2, v0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->b:I

    .line 144
    .line 145
    iget-object v3, v0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->о:[I

    .line 146
    .line 147
    array-length v4, v3

    .line 148
    if-nez v4, :cond_6

    .line 149
    .line 150
    goto :goto_2

    .line 151
    :cond_6
    invoke-static {v3, v2}, Lkotlin/collections/ArraysKt;->p([II)I

    .line 152
    .line 153
    .line 154
    move-result v2

    .line 155
    :goto_2
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 156
    .line 157
    .line 158
    move-result v3

    .line 159
    const/4 v4, 0x0

    .line 160
    :goto_3
    if-ge v4, v3, :cond_9

    .line 161
    .line 162
    invoke-virtual {v1, v4}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 163
    .line 164
    .line 165
    move-result-object v5

    .line 166
    invoke-virtual {v5}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object v6

    .line 170
    instance-of v7, v6, Lׅ/qz1;

    .line 171
    .line 172
    if-eqz v7, :cond_8

    .line 173
    .line 174
    check-cast v6, Lׅ/qz1;

    .line 175
    .line 176
    iget-boolean v7, v6, Lׅ/qz1;->В:Z

    .line 177
    .line 178
    if-nez v7, :cond_8

    .line 179
    .line 180
    check-cast v5, Lcom/maxmpz/widget/base/FastCheckBox;

    .line 181
    .line 182
    iget v6, v6, Lׅ/qz1;->B:I

    .line 183
    .line 184
    if-ne v6, v2, :cond_7

    .line 185
    .line 186
    const/4 v6, 0x1

    .line 187
    goto :goto_4

    .line 188
    :cond_7
    const/4 v6, 0x0

    .line 189
    :goto_4
    invoke-virtual {v5, v6, v8}, Lcom/maxmpz/widget/base/FastCheckBox;->W(ZZ)V

    .line 190
    .line 191
    .line 192
    :cond_8
    add-int/lit8 v4, v4, 0x1

    .line 193
    .line 194
    goto :goto_3

    .line 195
    :cond_9
    return-void

    .line 196
    :cond_a
    new-instance v1, Ljava/lang/AssertionError;

    .line 197
    .line 198
    invoke-direct {v1, v3}, Ljava/lang/AssertionError;-><init>(I)V

    .line 199
    .line 200
    .line 201
    throw v1

    .line 202
    :cond_b
    :goto_5
    iput-object v1, v0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->c:Lcom/maxmpz/audioplayer/preference/Tags;

    .line 203
    .line 204
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 205
    .line 206
    .line 207
    move-result-object v4

    .line 208
    invoke-virtual {v2, v3, v4}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 212
    .line 213
    .line 214
    move-result v2

    .line 215
    new-instance v3, Ljava/util/ArrayList;

    .line 216
    .line 217
    invoke-direct {v3, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 218
    .line 219
    .line 220
    sub-int/2addr v2, v9

    .line 221
    :goto_6
    if-ltz v2, :cond_d

    .line 222
    .line 223
    invoke-virtual {v1, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 224
    .line 225
    .line 226
    move-result-object v4

    .line 227
    invoke-virtual {v4}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 228
    .line 229
    .line 230
    move-result-object v5

    .line 231
    instance-of v5, v5, Lׅ/qz1;

    .line 232
    .line 233
    if-eqz v5, :cond_c

    .line 234
    .line 235
    instance-of v5, v4, Lcom/maxmpz/widget/base/FastCheckBox;

    .line 236
    .line 237
    if-eqz v5, :cond_c

    .line 238
    .line 239
    invoke-virtual {v1, v2, v9}, Landroid/view/ViewGroup;->removeViewsInLayout(II)V

    .line 240
    .line 241
    .line 242
    check-cast v4, Lcom/maxmpz/widget/base/FastCheckBox;

    .line 243
    .line 244
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 245
    .line 246
    .line 247
    :cond_c
    add-int/lit8 v2, v2, -0x1

    .line 248
    .line 249
    goto :goto_6

    .line 250
    :cond_d
    invoke-virtual {v0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 251
    .line 252
    .line 253
    move-result-object v2

    .line 254
    iget-object v4, v0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->р:[Ljava/lang/CharSequence;

    .line 255
    .line 256
    array-length v5, v4

    .line 257
    const/4 v7, 0x0

    .line 258
    :goto_7
    if-ge v7, v5, :cond_1d

    .line 259
    .line 260
    iget-object v10, v0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->p:[Landroid/graphics/drawable/Drawable;

    .line 261
    .line 262
    const/4 v11, 0x0

    .line 263
    if-eqz v10, :cond_f

    .line 264
    .line 265
    array-length v12, v10

    .line 266
    if-ge v7, v12, :cond_f

    .line 267
    .line 268
    aget-object v10, v10, v7

    .line 269
    .line 270
    iget-object v12, v0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->О:[I

    .line 271
    .line 272
    if-eqz v12, :cond_e

    .line 273
    .line 274
    array-length v13, v12

    .line 275
    if-ge v7, v13, :cond_e

    .line 276
    .line 277
    aget v12, v12, v7

    .line 278
    .line 279
    move v13, v12

    .line 280
    move-object v12, v10

    .line 281
    const/4 v10, 0x0

    .line 282
    goto :goto_a

    .line 283
    :cond_e
    move-object v12, v10

    .line 284
    const/4 v10, 0x0

    .line 285
    :goto_8
    const/4 v13, 0x1

    .line 286
    goto :goto_a

    .line 287
    :cond_f
    iget v10, v0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->O:I

    .line 288
    .line 289
    if-eqz v10, :cond_10

    .line 290
    .line 291
    invoke-static {v2, v10, v7}, Lcom/maxmpz/utils/AUtils;->D(Landroid/content/Context;II)I

    .line 292
    .line 293
    .line 294
    move-result v10

    .line 295
    goto :goto_9

    .line 296
    :cond_10
    const/4 v10, 0x0

    .line 297
    :goto_9
    move-object v12, v11

    .line 298
    goto :goto_8

    .line 299
    :goto_a
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    .line 300
    .line 301
    .line 302
    move-result v14

    .line 303
    if-nez v14, :cond_11

    .line 304
    .line 305
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 306
    .line 307
    .line 308
    move-result v14

    .line 309
    sub-int/2addr v14, v9

    .line 310
    invoke-virtual {v3, v14}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 311
    .line 312
    .line 313
    move-result-object v14

    .line 314
    check-cast v14, Lcom/maxmpz/widget/base/FastCheckBox;

    .line 315
    .line 316
    goto :goto_b

    .line 317
    :cond_11
    move-object v14, v11

    .line 318
    :goto_b
    aget-object v15, v4, v7

    .line 319
    .line 320
    if-eqz v15, :cond_12

    .line 321
    .line 322
    invoke-virtual {v15}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 323
    .line 324
    .line 325
    move-result-object v15

    .line 326
    if-nez v15, :cond_13

    .line 327
    .line 328
    :cond_12
    const-string v15, ""

    .line 329
    .line 330
    :cond_13
    invoke-virtual {v0, v7}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->х(I)Z

    .line 331
    .line 332
    .line 333
    move-result v16

    .line 334
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 335
    .line 336
    .line 337
    move-result-object v9

    .line 338
    const v8, 0x7f0e0633

    .line 339
    .line 340
    .line 341
    if-eqz v14, :cond_14

    .line 342
    .line 343
    move-object/from16 p1, v2

    .line 344
    .line 345
    move-object/from16 v17, v3

    .line 346
    .line 347
    move-object v2, v14

    .line 348
    goto :goto_c

    .line 349
    :cond_14
    move-object/from16 p1, v2

    .line 350
    .line 351
    new-instance v2, Lcom/maxmpz/widget/base/FastCheckBox;

    .line 352
    .line 353
    move-object/from16 v17, v3

    .line 354
    .line 355
    const/4 v3, 0x0

    .line 356
    invoke-direct {v2, v9, v11, v3, v8}, Lcom/maxmpz/widget/base/FastCheckBox;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 357
    .line 358
    .line 359
    :goto_c
    invoke-virtual {v2, v15}, Lcom/maxmpz/widget/base/FastTextView;->L(Ljava/lang/String;)V

    .line 360
    .line 361
    .line 362
    iput-object v1, v2, Lcom/maxmpz/widget/base/FastCheckBox;->y0:Ljava/lang/Object;

    .line 363
    .line 364
    invoke-virtual {v2}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 365
    .line 366
    .line 367
    move-result-object v3

    .line 368
    instance-of v15, v3, Lׅ/qz1;

    .line 369
    .line 370
    if-eqz v15, :cond_15

    .line 371
    .line 372
    check-cast v3, Lׅ/qz1;

    .line 373
    .line 374
    goto :goto_d

    .line 375
    :cond_15
    new-instance v3, Lׅ/qz1;

    .line 376
    .line 377
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 378
    .line 379
    .line 380
    invoke-virtual {v2, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 381
    .line 382
    .line 383
    :goto_d
    iput v7, v3, Lׅ/qz1;->B:I

    .line 384
    .line 385
    iput-boolean v6, v3, Lׅ/qz1;->В:Z

    .line 386
    .line 387
    const/4 v3, 0x1

    .line 388
    if-eq v13, v3, :cond_17

    .line 389
    .line 390
    if-nez v13, :cond_16

    .line 391
    .line 392
    move-object v3, v11

    .line 393
    goto :goto_e

    .line 394
    :cond_16
    invoke-static {v13}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 395
    .line 396
    .line 397
    move-result-object v3

    .line 398
    :goto_e
    iput-object v3, v2, Lcom/maxmpz/widget/base/FastTextView;->C:Landroid/content/res/ColorStateList;

    .line 399
    .line 400
    :cond_17
    if-eqz v12, :cond_18

    .line 401
    .line 402
    const/4 v3, 0x0

    .line 403
    invoke-virtual {v2, v12, v3}, Lcom/maxmpz/widget/base/FastTextView;->w(Landroid/graphics/drawable/Drawable;I)V

    .line 404
    .line 405
    .line 406
    goto :goto_f

    .line 407
    :cond_18
    const/4 v3, 0x0

    .line 408
    if-eqz v10, :cond_19

    .line 409
    .line 410
    invoke-virtual {v2, v10}, Lcom/maxmpz/widget/base/FastTextView;->D(I)V

    .line 411
    .line 412
    .line 413
    goto :goto_f

    .line 414
    :cond_19
    if-eqz v14, :cond_1a

    .line 415
    .line 416
    invoke-virtual {v2, v11, v3}, Lcom/maxmpz/widget/base/FastTextView;->w(Landroid/graphics/drawable/Drawable;I)V

    .line 417
    .line 418
    .line 419
    :cond_1a
    :goto_f
    if-eqz v16, :cond_1b

    .line 420
    .line 421
    const/4 v10, 0x1

    .line 422
    invoke-virtual {v2, v10, v3}, Lcom/maxmpz/widget/base/FastCheckBox;->W(ZZ)V

    .line 423
    .line 424
    .line 425
    goto :goto_10

    .line 426
    :cond_1b
    const/4 v10, 0x1

    .line 427
    if-eqz v14, :cond_1c

    .line 428
    .line 429
    invoke-virtual {v2, v3, v3}, Lcom/maxmpz/widget/base/FastCheckBox;->W(ZZ)V

    .line 430
    .line 431
    .line 432
    :cond_1c
    :goto_10
    invoke-virtual {v1}, Landroid/view/View;->isEnabled()Z

    .line 433
    .line 434
    .line 435
    move-result v12

    .line 436
    invoke-virtual {v2, v12}, Lcom/maxmpz/widget/base/FastTextView;->setEnabled(Z)V

    .line 437
    .line 438
    .line 439
    new-instance v12, Lׅ/f30;

    .line 440
    .line 441
    invoke-direct {v12, v9, v11, v3, v8}, Lׅ/f30;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 442
    .line 443
    .line 444
    invoke-virtual {v1, v2, v12}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 445
    .line 446
    .line 447
    add-int/lit8 v7, v7, 0x1

    .line 448
    .line 449
    move-object/from16 v2, p1

    .line 450
    .line 451
    move-object/from16 v3, v17

    .line 452
    .line 453
    const/4 v8, 0x0

    .line 454
    const/4 v9, 0x1

    .line 455
    goto/16 :goto_7

    .line 456
    .line 457
    :cond_1d
    const/4 v3, 0x0

    .line 458
    iput-object v0, v1, Lcom/maxmpz/audioplayer/preference/Tags;->t:Lcom/maxmpz/audioplayer/preference/TagListPreference;

    .line 459
    .line 460
    iput-boolean v3, v0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->P:Z

    .line 461
    .line 462
    return-void
.end method

.method public onBindViewAnimHelper(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->H:Lׅ/d71;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/d71;->х(Landroid/view/View;)V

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
    iget v1, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->a:I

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
    iget v4, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->a:I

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
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->getStringValue()Ljava/lang/String;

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
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->setStringValue(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_2
    iget p1, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->b:I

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
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->setIntValue(I)V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_4
    iget p1, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->b:I

    .line 56
    .line 57
    invoke-virtual {p0, p1}, Landroid/preference/Preference;->getPersistedInt(I)I

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->setIntValue(I)V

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
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->setIntValue(I)V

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
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->setIntValue(I)V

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
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->setIntValue(I)V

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
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->setIntValue(I)V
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
    invoke-virtual {p0, p2}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->setStringValue(Ljava/lang/String;)V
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
    iget v2, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->a:I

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
    iget-object p1, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->о:[I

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
    iget p2, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->b:I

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
    iput p1, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->b:I

    .line 54
    .line 55
    return-void

    .line 56
    :cond_5
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->notifyChanged()V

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
    iget-object p1, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->о:[I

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
    invoke-virtual {p0, p2}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->setIntValue(I)V

    .line 97
    .line 98
    .line 99
    return-void

    .line 100
    :cond_a
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->notifyChanged()V

    .line 101
    .line 102
    .line 103
    return-void

    .line 104
    :cond_b
    :goto_5
    invoke-virtual {p0, p2}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->А(I)Ljava/lang/String;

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
    iget-object v1, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->d:Ljava/util/LinkedHashSet;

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
    iget-object v3, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->o:[Ljava/lang/String;

    .line 130
    .line 131
    array-length v4, v3

    .line 132
    if-nez v4, :cond_f

    .line 133
    .line 134
    iget-object v3, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->р:[Ljava/lang/CharSequence;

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
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->А(I)Ljava/lang/String;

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
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->setStringValue(Ljava/lang/String;)V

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
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->notifyChanged()V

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

    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->setEntries([Ljava/lang/CharSequence;)V

    return-void
.end method

.method public final setEntries([Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->р:[Ljava/lang/CharSequence;

    invoke-static {p1, v0}, Ljava/util/Arrays;->equals([Ljava/lang/Object;[Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    .line 2
    iput-object p1, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->р:[Ljava/lang/CharSequence;

    const/4 p1, 0x1

    .line 3
    iput-boolean p1, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->P:Z

    :cond_0
    return-void
.end method

.method public final setIcons([Landroid/graphics/drawable/Drawable;[I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->p:[Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->О:[I

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    iput-boolean p1, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->P:Z

    .line 7
    .line 8
    return-void
.end method

.method public final setIntValue(I)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->isIntSelectType()Z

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
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->b:I

    .line 9
    .line 10
    if-ne v0, p1, :cond_2

    .line 11
    .line 12
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->с:Z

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
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->a:I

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
    iput p1, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->b:I

    .line 36
    .line 37
    iput-boolean v1, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->с:Z

    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->X()V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->shouldDisableDependents()Z

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    invoke-virtual {p0, p1}, Landroid/preference/Preference;->notifyDependencyChange(Z)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->notifyChanged()V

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
    iget v1, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->a:I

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
    iput p1, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->b:I

    .line 14
    .line 15
    return-void
.end method

.method public setPrefForAnimHelper(Lcom/maxmpz/audioplayer/preference/PrefBase;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->H:Lׅ/d71;

    .line 2
    .line 3
    iput-object p1, v0, Lׅ/d71;->B:Lcom/maxmpz/audioplayer/preference/PrefBase;

    .line 4
    .line 5
    return-void
.end method

.method public final setStringValue(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->isStringSelectType()Z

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
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->e:Ljava/lang/String;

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
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->с:Z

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
    iput-object p1, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->e:Ljava/lang/String;

    .line 26
    .line 27
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->a:I

    .line 28
    .line 29
    const/4 v1, 0x2

    .line 30
    if-ne v0, v1, :cond_3

    .line 31
    .line 32
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->d:Ljava/util/LinkedHashSet;

    .line 33
    .line 34
    invoke-static {p1, v0}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->Х(Ljava/lang/String;Ljava/util/LinkedHashSet;)V

    .line 35
    .line 36
    .line 37
    :cond_3
    const/4 p1, 0x1

    .line 38
    iput-boolean p1, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->с:Z

    .line 39
    .line 40
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->X()V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->shouldDisableDependents()Z

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    invoke-virtual {p0, p1}, Landroid/preference/Preference;->notifyDependencyChange(Z)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->notifyChanged()V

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
    iget v1, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->a:I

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
    iput-object p1, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->e:Ljava/lang/String;

    .line 15
    .line 16
    if-eqz v0, :cond_2

    .line 17
    .line 18
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->d:Ljava/util/LinkedHashSet;

    .line 19
    .line 20
    invoke-static {p1, v0}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->Х(Ljava/lang/String;Ljava/util/LinkedHashSet;)V

    .line 21
    .line 22
    .line 23
    :cond_2
    return-void
.end method

.method public final setStringValues([Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->o:[Ljava/lang/String;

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
    iput-object p1, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->o:[Ljava/lang/String;

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    iput-boolean p1, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->P:Z

    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final setSummaries([Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->C:[Ljava/lang/CharSequence;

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
    iput-object p1, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->C:[Ljava/lang/CharSequence;

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    iput-boolean p1, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->P:Z

    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public setSummary(Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->Р:Lׅ/n71;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lׅ/n71;->Х(Ljava/lang/CharSequence;)V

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
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->Р:Lׅ/n71;

    if-eqz v0, :cond_0

    .line 3
    iget-object v1, v0, Lׅ/n71;->B:Landroid/preference/Preference;

    invoke-virtual {v1}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lׅ/n71;->X(Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public final setSummary2(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->Р:Lׅ/n71;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lׅ/n71;->X(Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public final setValue(Ljava/lang/Object;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->isIntSelectType()Z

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
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->setIntValue(I)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->isSingleSelectType()Z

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
    iput-object p1, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->e:Ljava/lang/String;

    .line 31
    .line 32
    return-void

    .line 33
    :cond_1
    new-instance p1, Ljava/lang/AssertionError;

    .line 34
    .line 35
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->a:I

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
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->о:[I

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
    iput-object p1, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->о:[I

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    iput-boolean p1, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->P:Z

    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public shouldDisableDependents()Z
    .locals 2

    .line 1
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->С:I

    .line 2
    .line 3
    iget v1, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->b:I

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
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->o:[Ljava/lang/String;

    .line 6
    .line 7
    array-length v1, v0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->р:[Ljava/lang/CharSequence;

    .line 11
    .line 12
    invoke-static {v0, p1}, Lkotlin/collections/ArraysKt;->О([Ljava/lang/Object;Ljava/lang/Object;)I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    return p1

    .line 17
    :cond_1
    invoke-static {v0, p1}, Lkotlin/collections/ArraysKt;->О([Ljava/lang/Object;Ljava/lang/Object;)I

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
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->o:[Ljava/lang/String;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->р:[Ljava/lang/CharSequence;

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
    invoke-static {p1, v0}, Lkotlin/collections/ArraysKt;->р(I[Ljava/lang/Object;)Ljava/lang/Object;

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
    invoke-static {p1, v1}, Lkotlin/collections/ArraysKt;->р(I[Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v2, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->a:I

    .line 4
    .line 5
    if-ne v2, v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->А(I)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    if-eqz p1, :cond_6

    .line 12
    .line 13
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->d:Ljava/util/LinkedHashSet;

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
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->А(I)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    if-eqz p1, :cond_6

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->getStringValue()Ljava/lang/String;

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
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->о:[I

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
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->b:I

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
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->о:[I

    .line 68
    .line 69
    array-length v2, v0

    .line 70
    if-nez v2, :cond_5

    .line 71
    .line 72
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->b:I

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
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/TagListPreference;->b:I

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
